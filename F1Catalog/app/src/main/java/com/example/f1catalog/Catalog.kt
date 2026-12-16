package com.example.f1catalog

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.*

@Composable
fun CatalogApp(width: WindowWidthSizeClass, model: LapViewModel = viewModel()) {
    val nav = rememberNavController()
    var selected by rememberSaveable { mutableIntStateOf(grid.first().driver.number) }
    val current = grid.first { it.driver.number == selected }
    val wide = when (width) {
        WindowWidthSizeClass.Compact -> false
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> true
        else -> false
    }
    Surface(Modifier.fillMaxSize()) {
        NavHost(nav, startDestination = "Home", modifier = Modifier.safeDrawingPadding()) {
            composable("Home") {
                Row(Modifier.fillMaxSize()) {
                    Column(Modifier.weight(1f)) {
                        LapPanel(model)
                        DriverList(if (wide) selected else null) { entry ->
                            selected = entry.driver.number
                            if (!wide) nav.navigate("Details") { launchSingleTop = true }
                        }
                    }
                    if (wide) {
                        VerticalDivider()
                        Box(Modifier.weight(1f)) { Details(current) }
                    }
                }
            }
            composable("Details") {
                if (wide) {
                    LaunchedEffect(Unit) { nav.popBackStack() }
                } else {
                    Details(current) { nav.popBackStack() }
                }
            }
        }
    }
}

@Composable
private fun LapPanel(model: LapViewModel) {
    Column(Modifier.fillMaxWidth().padding(16.dp, 10.dp)) {
        Text("Формула-1  /  2026", style = MaterialTheme.typography.headlineMedium)
        Row(verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth().padding(top = 6.dp)) {
            Text("Круги: ${model.laps}", Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium)
            TextButton(onClick = model::reset, enabled = model.laps > 0) { Text("Сброс") }
            Button(onClick = model::addLap, shape = MaterialTheme.shapes.medium) {
                Text("+ Круг")
            }
        }
    }
}

@Composable
private fun DriverList(selected: Int?, open: (Entry) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(14.dp, 4.dp, 14.dp, 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items(grid, key = { it.driver.number }) { entry ->
            val active = entry.driver.number == selected
            val colors = MaterialTheme.colorScheme
            Card(onClick = { open(entry) },
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = if (active) colors.primaryContainer
                        else colors.surfaceContainerLowest,
                    contentColor = colors.onSurface
                )) {
                Row(Modifier.fillMaxWidth().padding(12.dp, 16.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1.25f)) {
                        Text("№${entry.driver.number}  ${entry.title}",
                            style = MaterialTheme.typography.titleMedium)
                        Text(entry.description, color = colors.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium)
                    }
                    Image(painterResource(entry.image), entry.team.chassis,
                        Modifier.weight(1f).aspectRatio(4.4f))
                }
            }
        }
    }
}

@Composable
private fun Details(entry: Entry, back: (() -> Unit)? = null) {
    val team = entry.team
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)) {
        if (back != null) TextButton(onClick = back) { Text("Назад") }
        Text("${team.name}  /  ${team.chassis}", color = MaterialTheme.colorScheme.primary,
            style = MaterialTheme.typography.titleMedium)
        Text(entry.title, style = MaterialTheme.typography.headlineLarge)
        Surface(shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surfaceContainerLowest) {
            Image(painterResource(entry.image), team.chassis,
                Modifier.fillMaxWidth().padding(12.dp, 30.dp).aspectRatio(4.4f))
        }
        listOf("Номер" to "№${entry.driver.number}", "Страна" to entry.driver.country,
            "Команда" to team.name, "Шасси" to team.chassis,
            "Двигатель" to team.engine).forEach { (label, value) ->
            Row(Modifier.fillMaxWidth()) {
                Text(label, Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(value, style = MaterialTheme.typography.titleMedium)
            }
            HorizontalDivider()
        }
    }
}
