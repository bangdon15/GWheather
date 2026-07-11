package com.example.gweather.ui.dashboard

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.automirrored.filled.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.gweather.data.model.HistoryRecord

@Composable
fun DashboardScreen(
    viewModel: DashboardViewModel,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    DashboardContent(
        uiState = uiState,
        onTabSelected = viewModel::onTabSelected,
        onLogout = onLogout,
        modifier = modifier
    )
}

@Composable
fun DashboardContent(
    uiState: DashboardUiState,
    onTabSelected: (Int) -> Unit,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tabs = listOf("Current Weather", "History")
    val dashboardGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF47B2EE),
            Color(0xFF75DADC),
            Color(0xFF75DADC)
        )
    )

    var isMenuExpanded by remember { mutableStateOf(false) }
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showDetailsDialog by remember { mutableStateOf(false) }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Logout") },
            text = { Text("Are you sure you want to log out?") },
            confirmButton = {
                TextButton(onClick = {
                    showLogoutDialog = false
                    onLogout()
                }) {
                    Text("Logout", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { showLogoutDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showDetailsDialog) {
        AlertDialog(
            onDismissRequest = { showDetailsDialog = false },
            title = { Text("App Details") },
            text = {
                Column {
                    Text(
                        text = "GWeather v1.0",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "DEVELOPED BY",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.Gray,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = "Brandon Jake A. Torres",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFFFDCE71),
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(thickness = 0.5.dp, color = Color.LightGray)
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Build,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Jetpack Compose",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Place,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "OpenWeather API",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showDetailsDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFDCE71))
                ) {
                    Text("Close")
                }
            }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Color.White,
        floatingActionButton = {
            Column(horizontalAlignment = Alignment.End) {
                if (isMenuExpanded) {
                    ExtendedFloatingActionButton(
                        onClick = {
                            isMenuExpanded = false
                            showDetailsDialog = true
                        },
                        icon = { Icon(Icons.Default.Info,
                            contentDescription = null) },
                        text = { Text("Details") },
                        containerColor = Color.White,
                        contentColor = Color(0xFFFDCE71),
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    ExtendedFloatingActionButton(
                        onClick = {
                            isMenuExpanded = false
                            showLogoutDialog = true
                        },
                        icon = { Icon(Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = null) },
                        text = { Text("Logout") },
                        containerColor = Color.White,
                        contentColor = Color.Red,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
                FloatingActionButton(
                    onClick = { isMenuExpanded = !isMenuExpanded },
                    containerColor = Color(0xFFFDCE71),
                    contentColor = Color.White,
                    shape = CircleShape
                ) {
                    Icon(
                        imageVector = if (isMenuExpanded) Icons.Default.Close else
                            Icons.Default.Menu,
                        contentDescription = "Menu"
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            DashboardTabs(
                tabs = tabs,
                selectedTabIndex = uiState.selectedTabIndex,
                onTabSelected = onTabSelected
            )

            when (uiState.selectedTabIndex) {
                0 -> CurrentWeatherContent(
                    uiState = uiState,
                    gradient = dashboardGradient
                )
                1 -> HistoryContent(
                    historyItems = uiState.historyItems,
                    gradient = dashboardGradient
                )
            }
        }
    }
}

@Composable
fun DashboardTabs(
    tabs: List<String>,
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit
) {
    TabRow(
        selectedTabIndex = selectedTabIndex,
        containerColor = Color.White,
        contentColor = Color(0xFFFDCE71),
        indicator = {},
        divider = {
            HorizontalDivider(
                modifier = Modifier.fillMaxWidth(),
                thickness = 2.dp,
                color = Color(0xFFFDCE71)
            )
        }
    ) {
        tabs.forEachIndexed { index, title ->
            val selected = selectedTabIndex == index
            Tab(
                selected = selected,
                onClick = { onTabSelected(index) },
                modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                    .background(
                        if (selected) Color(0xFFFDCE71)
                        else Color.Transparent
                    ),
                text = {
                    Text(
                        text = title,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                        color = if (selected) Color.White else Color.Gray
                    )
                }
            )
        }
    }
}

@Composable
fun CurrentWeatherContent(
    uiState: DashboardUiState,
    gradient: Brush
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(bottom = 2.dp)
        )

        Text(
            text = "${uiState.userName}!",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(bottom = 16.dp)
        )

        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color.White)
            }
        }

        if (uiState.error != null) {
            Text(text = uiState.error, color = Color.Red,
                modifier = Modifier.padding(bottom = 8.dp))
        }

        val locationText = if (uiState.country.isNotEmpty()) {
            "${uiState.currentCity}, ${uiState.country}"
        } else {
            uiState.currentCity
        }

        val weatherIcon = when {
            uiState.isNight -> Icons.Default.NightsStay // Moon icon for night
            uiState.weatherMain.contains("Rain", ignoreCase = true) ->
                Icons.Default.Umbrella
            else -> Icons.Default.WbSunny
        }

        WeatherInfoCard(
            title = "Current Weather",
            content = "$locationText: ${uiState.temperature}",
            description = uiState.weatherDescription,
            icon = weatherIcon
        )

        WeatherInfoCard(
            title = "Day Cycle",
            content = "Sunrise: ${uiState.sunrise}\nSunset: ${uiState.sunset}",
            icon = Icons.Default.WbTwilight
        )
    }
}

@Composable
fun HistoryContent(
    historyItems: List<HistoryRecord>,
    gradient: Brush
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(historyItems) { record ->
                HistoryItemCard(record = record)
            }
        }
    }
}

@Composable
fun WeatherInfoCard(
    title: String?,
    content: String,
    description: String = "",
    icon: ImageVector? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE0E0E0))
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                if (title != null) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Gray
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = content,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                if (description.isNotEmpty()) {
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.Gray
                    )
                }
            }
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = Color(0xFFFDCE71)
                )
            }
        }
    }
}

@Composable
fun HistoryItemCard(record: HistoryRecord) {
    val weatherIcon = when {
        record.isNight -> Icons.Default.NightsStay
        record.weatherMain.contains("Rain", ignoreCase = true) -> Icons.Default.Umbrella
        else -> Icons.Default.WbSunny
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color(0xFFE0E0E0))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = weatherIcon,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = Color(0xFFFDCE71)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = "${record.cityName}, ${record.country} - ${record.temperature}",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${record.weatherDescription} (${record.timeLabel})",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }
    }
}
