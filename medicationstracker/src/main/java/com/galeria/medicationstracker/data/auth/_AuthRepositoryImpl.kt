package com.galeria.medicationstracker.data.auth

import com.galeria.medicationstracker.core.database.dao.UserDao
import com.galeria.medicationstracker.core.firebase.datasource.AuthDataSource
import com.galeria.medicationstracker.core.firebase.datasource.UserDataSource
import com.galeria.medicationstracker.core.firebase.model.UserDocument
import com.galeria.medicationstracker.data.medications.mapper.toDomain
import com.galeria.medicationstracker.data.toEntity
import com.galeria.medicationstracker.domain.auth.model.User
import com.galeria.medicationstracker.domain.auth.repository._AuthRepository
import com.google.firebase.Timestamp
import java.time.LocalDate
import javax.inject.Inject

class _AuthRepositoryImpl @Inject constructor(
    private val authRemote: AuthDataSource,
    private val userRemote: UserDataSource,
    private val userDao: UserDao
) : _AuthRepository {
    // Следим за состоянием сессии
    /*    override val authStateFlow: Flow<User?> = authRemote.authStateFlow
            .map { firebaseUser ->
                if (firebaseUser == null) {
                    null
                } else {
                    // Если пользователь авторизован, пытаемся взять его данные из локального кеша
                    userDao.getUserById(firebaseUser.uid)?.toDomain()
                }
            }*/
    override suspend fun signIn(email: String, pass: String): Result<User> = runCatching {
        // 1. Авторизуемся через Firebase Auth
        val firebaseUser = authRemote.signIn(email, pass)
        // 2. Фетчим профиль пользователя из Firestore
        val userDoc = userRemote.getUserData(firebaseUser.uid)
            ?: throw IllegalStateException("Профиль пользователя не найден в Firestore")
        // 3. Сохраняем полученные данные в локальную база данных Room
        val userEntity = userDoc.toEntity()
        userDao.upsert(userEntity)
        // 4. Возвращаем готовую Domain-модель
        userEntity.toDomain()
    }

    override suspend fun signUp(
        email: String,
        password: String,
        name: String,
        birthDate: LocalDate?
    ): Result<User> =
            runCatching {
                // 1. Регистрируем пользователя в Firebase Auth
                val firebaseUser = authRemote.signUp(email, password)
                // 2. Формируем DTO для Firestore
                val userDoc = UserDocument(
                    id = firebaseUser.uid,
                    email = email,
                    name = name,
                    dateOfBirth = if (birthDate == null) null else Timestamp(
                        birthDate.toEpochDay(),
                        0
                    )
                )
                // 3. Сохраняем профиль в Firestore
                userRemote.addUser(userDoc)
                // 4. Кешируем созданный профиль в локальную БД Room
                val userEntity = userDoc.toEntity()
                userDao.upsert(userEntity)
                // 5. Возвращаем Domain-модель
                userEntity.toDomain()
            }

    override suspend fun resetPassword(email: String) {
        authRemote.resetPassword(email)
    }
}