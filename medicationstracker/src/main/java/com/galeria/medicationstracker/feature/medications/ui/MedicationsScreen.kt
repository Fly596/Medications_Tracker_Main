package com.galeria.medicationstracker.feature.medications.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Vaccines
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Medication
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.galeria.medicationstracker.core.ui.theme.MedTrackerTheme
import com.galeria.medicationstracker.data.MedicationForm
import com.galeria.medicationstracker.domain.medications.model.Medication
import com.galeria.medicationstracker.feature.medications.presentation.MedicationsUiState
import com.galeria.medicationstracker.feature.medications.presentation.MedicationsViewModel
import com.galeria.medicationstracker.utils.getTodaysDate
import java.time.DayOfWeek
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

// Pre-allocated formatters for runtime performance
private val DATE_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern("EEEE, MMM d")
private val TIME_FORMATTER: DateTimeFormatter = DateTimeFormatter.ofPattern("hh:mm a")

@Composable
fun MedicationsScreen(
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit = {},
    onViewClick: (String) -> Unit = {},
    onEditClick: (String) -> Unit = {},
    medicationsViewModel: MedicationsViewModel = hiltViewModel(),
) {
    val uiState by medicationsViewModel.uiState.collectAsStateWithLifecycle()
    MedicationsScreenContent(
        state = uiState,
        modifier = modifier,
        onAddClick = onAddClick,
        onViewClick = onViewClick,
        onEditClick = onEditClick,
        onRemoveMedClick = medicationsViewModel::deleteMedication
    )
}

@Composable
fun MedicationsScreenContent(
    state: MedicationsUiState,
    modifier: Modifier = Modifier,
    onAddClick: () -> Unit = {},
    onViewClick: (String) -> Unit = {},
    onEditClick: (String) -> Unit = {},
    onRemoveMedClick: (String) -> Unit = {},
    onRetryClick: () -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedFormFilter by remember { mutableStateOf<MedicationForm?>(null) }
    var isSearchVisible by remember { mutableStateOf(false) }

    val medications = state.userMedications

    val filteredMedications = remember(medications, searchQuery, selectedFormFilter) {
        medications.filter { med ->
            val matchesSearch = searchQuery.isBlank() ||
                    med.name.contains(searchQuery, ignoreCase = true) ||
                    med.dosage.contains(searchQuery, ignoreCase = true) ||
                    med.form.name.contains(searchQuery, ignoreCase = true)

            val matchesForm = selectedFormFilter == null || med.form == selectedFormFilter
            matchesSearch && matchesForm
        }
    }

    Scaffold(
        containerColor = MedTrackerTheme.colors.secondaryBackground,
        topBar = {
            MedicationsTopAppBar(
                activeCount = medications.size,
                isSearchVisible = isSearchVisible,
                onToggleSearch = {
                    isSearchVisible = !isSearchVisible
                    if (!isSearchVisible) searchQuery = ""
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddClick,
                containerColor = MedTrackerTheme.colors.primary500,
                contentColor = Color.White,
                shape = RoundedCornerShape(20.dp),
                elevation = FloatingActionButtonDefaults.elevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 8.dp
                ),
                icon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                },
                text = {
                    Text(
                        text = "Add Medication",
                        style = MedTrackerTheme.typography.labelLargeEmphasized,
                        color = Color.White
                    )
                }
            )
        },
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Search Bar (Collapsible with smooth vertical expansion)
            AnimatedVisibility(
                visible = isSearchVisible,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                MedicationSearchBar(
                    query = searchQuery,
                    onQueryChange = { searchQuery = it },
                    onClearQuery = { searchQuery = "" }
                )
            }

            // Quick Category / Form Filter Chips
            if (medications.isNotEmpty() && !state.isLoading && state.error == null) {
                MedicationFormFilterBar(
                    selectedForm = selectedFormFilter,
                    onSelectForm = { selectedForm ->
                        selectedFormFilter = if (selectedFormFilter == selectedForm) null else selectedForm
                    }
                )
            }

            // Main State Handling
            when {
                state.isLoading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 40.dp),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        CircularProgressIndicator(
                            color = MedTrackerTheme.colors.primary500,
                            strokeWidth = 3.dp,
                            modifier = Modifier.size(44.dp)
                        )
                    }
                }

                state.error != null -> {
                    MedicationsErrorState(
                        errorMessage = state.error,
                        onRetryClick = onRetryClick
                    )
                }

                filteredMedications.isEmpty() -> {
                    MedicationsEmptyState(
                        hasFilterOrSearch = searchQuery.isNotBlank() || selectedFormFilter != null,
                        onAddClick = onAddClick,
                        onResetFilters = {
                            searchQuery = ""
                            selectedFormFilter = null
                        }
                    )
                }

                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(top = 4.dp, bottom = 88.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        // Summary Banner Header
                        item(key = "summary_header") {
                            MedicationsSummaryBanner(
                                totalCount = medications.size,
                                filteredCount = filteredMedications.size
                            )
                        }

                        // List of Medication Cards
                        items(
                            items = filteredMedications,
                            key = { it.id },
                            contentType = { "medication_card" }
                        ) { med ->
                            MedicationCardItem(
                                medication = med,
                                onViewMed = { onViewClick(med.id) },
                                onEditClick = { onEditClick(med.id) },
                                onRemoveMedClick = { onRemoveMedClick(med.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MedicationsTopAppBar(
    activeCount: Int,
    isSearchVisible: Boolean,
    onToggleSearch: () -> Unit
) {
    val formattedDate = remember {
        getTodaysDate().format(DATE_FORMATTER).uppercase(Locale.getDefault())
    }

    TopAppBar(
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = formattedDate,
                    style = MedTrackerTheme.typography.labelSmall.copy(
                        color = MedTrackerTheme.colors.secondaryLabel,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.5.sp
                    )
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "My Medications",
                        style = MedTrackerTheme.typography.headlineMediumEmphasized,
                        color = MedTrackerTheme.colors.primaryLabel
                    )
                    Surface(
                        color = MedTrackerTheme.colors.primaryTinted,
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "$activeCount active",
                            style = MedTrackerTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = MedTrackerTheme.colors.primary500,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }
        },
        actions = {
            IconButton(
                onClick = onToggleSearch,
                modifier = Modifier
                    .clip(CircleShape)
                    .size(40.dp)
                    .background(
                        if (isSearchVisible) MedTrackerTheme.colors.primaryTinted
                        else MedTrackerTheme.colors.primaryBackground
                    )
            ) {
                Icon(
                    imageVector = if (isSearchVisible) Icons.Default.Clear else Icons.Default.Search,
                    contentDescription = if (isSearchVisible) "Close search" else "Search Medications",
                    tint = MedTrackerTheme.colors.primary500,
                    modifier = Modifier.size(20.dp)
                )
            }
        },
        windowInsets = TopAppBarDefaults.windowInsets,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MedTrackerTheme.colors.secondaryBackground
        ),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun MedicationSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClearQuery: () -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = {
            Text(
                "Search by name, dosage, or form...",
                style = MedTrackerTheme.typography.bodyMedium,
                color = MedTrackerTheme.colors.tertiaryLabel
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = MedTrackerTheme.colors.secondaryLabel,
                modifier = Modifier.size(20.dp)
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = onClearQuery) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Clear search query",
                        tint = MedTrackerTheme.colors.secondaryLabel,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MedTrackerTheme.colors.primaryBackground,
            unfocusedContainerColor = MedTrackerTheme.colors.primaryBackground,
            focusedBorderColor = MedTrackerTheme.colors.primary500,
            unfocusedBorderColor = MedTrackerTheme.colors.separator.copy(alpha = 0.5f),
            focusedTextColor = MedTrackerTheme.colors.primaryLabel,
            unfocusedTextColor = MedTrackerTheme.colors.primaryLabel
        ),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(1.dp, RoundedCornerShape(16.dp))
    )
}

@Composable
private fun MedicationFormFilterBar(
    selectedForm: MedicationForm?,
    onSelectForm: (MedicationForm) -> Unit
) {
    val scrollState = rememberScrollState()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FilterChip(
            selected = selectedForm == null,
            onClick = { /* handled by selecting null */ },
            label = {
                Text(
                    text = "All",
                    style = MedTrackerTheme.typography.labelMedium
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.FilterList,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
            },
            shape = RoundedCornerShape(12.dp),
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = MedTrackerTheme.colors.primary500,
                selectedLabelColor = Color.White,
                selectedLeadingIconColor = Color.White,
                containerColor = MedTrackerTheme.colors.primaryBackground,
                labelColor = MedTrackerTheme.colors.primaryLabel,
                iconColor = MedTrackerTheme.colors.secondaryLabel
            ),
            border = BorderStroke(
                width = 1.dp,
                color = if (selectedForm == null) Color.Transparent else MedTrackerTheme.colors.separator
            )
        )

        MedicationForm.entries.filter { it != MedicationForm.UNKNOWN }.forEach { form ->
            val isSelected = selectedForm == form
            val config = getFormBadgeConfig(form)

            FilterChip(
                selected = isSelected,
                onClick = { onSelectForm(form) },
                label = {
                    Text(
                        text = config.label,
                        style = MedTrackerTheme.typography.labelMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = config.icon,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                },
                shape = RoundedCornerShape(12.dp),
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = config.iconColor,
                    selectedLabelColor = Color.White,
                    selectedLeadingIconColor = Color.White,
                    containerColor = MedTrackerTheme.colors.primaryBackground,
                    labelColor = MedTrackerTheme.colors.primaryLabel,
                    iconColor = config.iconColor
                ),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (isSelected) Color.Transparent else MedTrackerTheme.colors.separator
                )
            )
        }
    }
}

@Composable
private fun MedicationsSummaryBanner(
    totalCount: Int,
    filteredCount: Int
) {
    Surface(
        color = MedTrackerTheme.colors.primaryBackground,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MedTrackerTheme.colors.separator.copy(alpha = 0.4f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(MedTrackerTheme.colors.primaryTinted),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Medication,
                        contentDescription = null,
                        tint = MedTrackerTheme.colors.primary500,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column {
                    Text(
                        text = "Daily Schedule",
                        style = MedTrackerTheme.typography.labelLargeEmphasized,
                        color = MedTrackerTheme.colors.primaryLabel
                    )
                    Text(
                        text = if (filteredCount == totalCount) "$totalCount active prescriptions" else "Showing $filteredCount of $totalCount medications",
                        style = MedTrackerTheme.typography.bodySmall,
                        color = MedTrackerTheme.colors.secondaryLabel
                    )
                }
            }
        }
    }
}

@Composable
fun MedicationCardItem(
    medication: Medication,
    onViewMed: () -> Unit,
    onEditClick: () -> Unit,
    onRemoveMedClick: () -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(20.dp)
) {
    val badgeConfig = getFormBadgeConfig(medication.form)

    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .clickable(onClick = onViewMed)
            .animateContentSize(),
        shape = shape,
        elevation = CardDefaults.elevatedCardElevation(
            defaultElevation = 1.5.dp,
            pressedElevation = 6.dp
        ),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MedTrackerTheme.colors.primaryBackground,
            contentColor = MedTrackerTheme.colors.primaryLabel
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header Section: Icon Badge + Name, Form & Dosage + Navigation Arrow
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                // Form Icon Badge
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(badgeConfig.bgColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = badgeConfig.icon,
                        contentDescription = badgeConfig.label,
                        tint = badgeConfig.iconColor,
                        modifier = Modifier.size(26.dp)
                    )
                }

                // Name & Dosage/Form Chips
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = medication.name,
                        style = MedTrackerTheme.typography.title1Emphasized.copy(
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold
                        ),
                        color = MedTrackerTheme.colors.primaryLabel,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (medication.dosage.isNotBlank()) {
                            PillTag(
                                text = medication.dosage,
                                containerColor = MedTrackerTheme.colors.primaryLight,
                                contentColor = MedTrackerTheme.colors.primary500
                            )
                        }
                        PillTag(
                            text = badgeConfig.label,
                            containerColor = badgeConfig.bgColor,
                            contentColor = badgeConfig.iconColor
                        )
                    }
                }

                // View Details Icon
                IconButton(
                    onClick = onViewMed,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(MedTrackerTheme.colors.secondaryBackground)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ChevronRight,
                        contentDescription = "View medication details for ${medication.name}",
                        tint = MedTrackerTheme.colors.secondaryLabel,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Schedule Pills (Time & Frequency)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                SchedulePill(
                    icon = Icons.Outlined.AccessTime,
                    label = formatIntakeTime(medication.intakeTime),
                    modifier = Modifier.weight(1f)
                )
                SchedulePill(
                    icon = Icons.Outlined.CalendarToday,
                    label = formatDaysOfWeek(medication.daysOfWeek),
                    modifier = Modifier.weight(1.2f)
                )
            }

            // Actions Footer (Edit & Delete Buttons)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Edit Button
                Surface(
                    onClick = onEditClick,
                    shape = RoundedCornerShape(10.dp),
                    color = MedTrackerTheme.colors.secondaryBackground,
                    contentColor = MedTrackerTheme.colors.primary500,
                    modifier = Modifier.height(34.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Edit medication ${medication.name}",
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "Edit",
                            style = MedTrackerTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                // Delete Button
                Surface(
                    onClick = onRemoveMedClick,
                    shape = RoundedCornerShape(10.dp),
                    color = MedTrackerTheme.colors.sysError.copy(alpha = 0.08f),
                    contentColor = MedTrackerTheme.colors.sysError,
                    modifier = Modifier.height(34.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Delete,
                            contentDescription = "Delete medication ${medication.name}",
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "Delete",
                            style = MedTrackerTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PillTag(
    text: String,
    containerColor: Color,
    contentColor: Color
) {
    Surface(
        color = containerColor,
        contentColor = contentColor,
        shape = RoundedCornerShape(50)
    ) {
        Text(
            text = text,
            style = MedTrackerTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
        )
    }
}

@Composable
private fun SchedulePill(
    icon: ImageVector,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MedTrackerTheme.colors.secondaryBackground,
        shape = RoundedCornerShape(10.dp),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MedTrackerTheme.colors.secondaryLabel,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                style = MedTrackerTheme.typography.bodySmall.copy(
                    color = MedTrackerTheme.colors.primaryLabel,
                    fontWeight = FontWeight.Medium
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun MedicationsEmptyState(
    hasFilterOrSearch: Boolean,
    onAddClick: () -> Unit,
    onResetFilters: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            MedTrackerTheme.colors.primaryTinted,
                            MedTrackerTheme.colors.primaryLight
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Medication,
                contentDescription = null,
                tint = MedTrackerTheme.colors.primary500,
                modifier = Modifier.size(40.dp)
            )
        }

        Text(
            text = if (hasFilterOrSearch) "No Matching Medications" else "No Medications Added",
            style = MedTrackerTheme.typography.title1Emphasized.copy(fontSize = 20.sp),
            color = MedTrackerTheme.colors.primaryLabel
        )

        Text(
            text = if (hasFilterOrSearch)
                "Try clearing your search query or selecting a different medication form filter."
            else
                "Keep track of your daily prescriptions and health routines. Tap below to add your first medication.",
            style = MedTrackerTheme.typography.bodyMedium,
            color = MedTrackerTheme.colors.secondaryLabel,
            modifier = Modifier.padding(horizontal = 16.dp),
            textAlign = TextAlign.Center
        )

        if (hasFilterOrSearch) {
            OutlinedButton(
                onClick = onResetFilters,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MedTrackerTheme.colors.primary500)
            ) {
                Text(
                    text = "Clear Search & Filters",
                    style = MedTrackerTheme.typography.labelLargeEmphasized,
                    color = MedTrackerTheme.colors.primary500
                )
            }
        } else {
            Surface(
                onClick = onAddClick,
                shape = RoundedCornerShape(12.dp),
                color = MedTrackerTheme.colors.primary500,
                contentColor = Color.White
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Add First Medication",
                        style = MedTrackerTheme.typography.labelLargeEmphasized,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun MedicationsErrorState(
    errorMessage: String,
    modifier: Modifier = Modifier,
    onRetryClick: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 48.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .clip(CircleShape)
                .background(MedTrackerTheme.colors.sysError.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.ErrorOutline,
                contentDescription = null,
                tint = MedTrackerTheme.colors.sysError,
                modifier = Modifier.size(36.dp)
            )
        }

        Text(
            text = "Unable to load medications",
            style = MedTrackerTheme.typography.title1Emphasized.copy(fontSize = 18.sp),
            color = MedTrackerTheme.colors.primaryLabel
        )
        Text(
            text = errorMessage,
            style = MedTrackerTheme.typography.bodyMedium,
            color = MedTrackerTheme.colors.secondaryLabel,
            textAlign = TextAlign.Center
        )

        Surface(
            onClick = onRetryClick,
            shape = RoundedCornerShape(12.dp),
            color = MedTrackerTheme.colors.primaryTinted,
            contentColor = MedTrackerTheme.colors.primary500
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Try Again",
                    style = MedTrackerTheme.typography.labelLargeEmphasized,
                    color = MedTrackerTheme.colors.primary500
                )
            }
        }
    }
}

private data class FormBadgeConfig(
    val icon: ImageVector,
    val bgColor: Color,
    val iconColor: Color,
    val label: String
)

private fun getFormBadgeConfig(form: MedicationForm?): FormBadgeConfig {
    return when (form) {
        MedicationForm.TABLET -> FormBadgeConfig(
            icon = Icons.Default.Medication,
            bgColor = Color(0xFFE0F2FE),
            iconColor = Color(0xFF0284C7),
            label = "Tablet"
        )

        MedicationForm.CAPSULE -> FormBadgeConfig(
            icon = Icons.Default.Medication,
            bgColor = Color(0xFFF3E8FF),
            iconColor = Color(0xFF9333EA),
            label = "Capsule"
        )

        MedicationForm.LIQUID -> FormBadgeConfig(
            icon = Icons.Default.WaterDrop,
            bgColor = Color(0xFFE0E7FF),
            iconColor = Color(0xFF4F46E5),
            label = "Liquid"
        )

        MedicationForm.INJECTION -> FormBadgeConfig(
            icon = Icons.Default.Vaccines,
            bgColor = Color(0xFFDCFCE7),
            iconColor = Color(0xFF16A34A),
            label = "Injection"
        )

        MedicationForm.POWDER -> FormBadgeConfig(
            icon = Icons.Default.Science,
            bgColor = Color(0xFFFEF3C7),
            iconColor = Color(0xFFD97706),
            label = "Powder"
        )

        else -> FormBadgeConfig(
            icon = Icons.Outlined.Medication,
            bgColor = Color(0xFFF3F4F6),
            iconColor = Color(0xFF4B5563),
            label = "Medicine"
        )
    }
}

private fun formatIntakeTime(time: LocalTime?): String {
    if (time == null) return "Time not set"
    return try {
        time.format(TIME_FORMATTER.withLocale(Locale.getDefault()))
    } catch (_: Exception) {
        time.toString()
    }
}

private fun formatDaysOfWeek(days: List<DayOfWeek>?): String {
    if (days.isNullOrEmpty()) return "As needed"
    if (days.size >= 7) return "Every day"
    val locale = Locale.getDefault()
    return days.joinToString(", ") { day ->
        day.getDisplayName(TextStyle.SHORT, locale)
    }
}

@Preview(backgroundColor = 0xFFF7F8FA, showBackground = true)
@Composable
fun MedicationCardItemPreview() {
    MedTrackerTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            MedicationCardItem(
                medication = Medication(
                    id = "1",
                    name = "Amoxicillin",
                    dosage = "500 mg",
                    form = MedicationForm.CAPSULE,
                    startDate = null,
                    endDate = null,
                    daysOfWeek = listOf(DayOfWeek.MONDAY, DayOfWeek.WEDNESDAY, DayOfWeek.FRIDAY),
                    intakeTime = LocalTime.of(9, 0)
                ),
                onViewMed = {},
                onEditClick = {},
                onRemoveMedClick = {}
            )

            MedicationCardItem(
                medication = Medication(
                    id = "2",
                    name = "Vitamin D3",
                    dosage = "2000 IU",
                    form = MedicationForm.TABLET,
                    startDate = null,
                    endDate = null,
                    daysOfWeek = DayOfWeek.entries,
                    intakeTime = LocalTime.of(14, 30)
                ),
                onViewMed = {},
                onEditClick = {},
                onRemoveMedClick = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MedicationsScreenPreview() {
    MedTrackerTheme {
        MedicationsScreenContent(
            state = MedicationsUiState(
                userMedications = listOf(
                    Medication(
                        id = "1",
                        name = "Amoxicillin",
                        dosage = "500 mg",
                        form = MedicationForm.CAPSULE,
                        startDate = null,
                        endDate = null,
                        daysOfWeek = listOf(
                            DayOfWeek.MONDAY,
                            DayOfWeek.WEDNESDAY,
                            DayOfWeek.FRIDAY
                        ),
                        intakeTime = LocalTime.of(9, 0)
                    ),
                    Medication(
                        id = "2",
                        name = "Vitamin D3",
                        dosage = "2000 IU",
                        form = MedicationForm.TABLET,
                        startDate = null,
                        endDate = null,
                        daysOfWeek = DayOfWeek.entries,
                        intakeTime = LocalTime.of(14, 30)
                    ),
                    Medication(
                        id = "3",
                        name = "Cough Syrup",
                        dosage = "10 ml",
                        form = MedicationForm.LIQUID,
                        startDate = null,
                        endDate = null,
                        daysOfWeek = listOf(DayOfWeek.TUESDAY, DayOfWeek.THURSDAY),
                        intakeTime = LocalTime.of(21, 0)
                    )
                )
            )
        )
    }
}
