package com.example.barcelonstore.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.livedata.observeAsState
import com.example.barcelonstore.presentation.viewmodel.MainViewModel

import android.app.Application
import androidx.compose.ui.platform.LocalContext
import com.example.barcelonstore.data.AppContainer
import com.example.barcelonstore.presentation.viewmodel.MainViewModelFactory

class ComposeDashboardActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DashboardScreen()
        }
    }
}

@Composable
fun DashboardScreen() {
    val context = LocalContext.current
    val viewModel: MainViewModel = viewModel(
        factory = MainViewModelFactory(
            context.applicationContext as Application,
            AppContainer.providePosRepository(context)
        )
    )
    var selectedTab by remember { mutableStateOf(0) }

    MaterialTheme {
        Scaffold(
            bottomBar = {
                BottomAppBar(
                    modifier = Modifier.padding(16.dp),
                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    tonalElevation = 8.dp
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(onClick = { selectedTab = 0 }) {
                            Icon(Icons.Filled.Home, contentDescription = "Home", tint = if (selectedTab == 0) MaterialTheme.colorScheme.primary else Color.Gray)
                        }
                        IconButton(onClick = { selectedTab = 1 }) {
                            Icon(Icons.Filled.List, contentDescription = "Activity", tint = if (selectedTab == 1) MaterialTheme.colorScheme.primary else Color.Gray)
                        }
                        Spacer(modifier = Modifier.width(48.dp)) // Space for FAB
                        IconButton(onClick = { selectedTab = 2 }) {
                            Icon(Icons.Filled.Menu, contentDescription = "Analytics", tint = if (selectedTab == 2) MaterialTheme.colorScheme.primary else Color.Gray)
                        }
                        IconButton(onClick = { /* Settings */ }) {
                            Icon(Icons.Filled.Settings, contentDescription = "Settings", tint = Color.Gray)
                        }
                    }
                }
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { /* Add Action */ },
                    shape = RoundedCornerShape(50),
                    containerColor = MaterialTheme.colorScheme.primary
                ) {
                    Icon(Icons.Filled.Add, contentDescription = "Add")
                }
            },
            floatingActionButtonPosition = FabPosition.Center
        ) { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
                when (selectedTab) {
                    0 -> HomePosScreen(viewModel)
                    1 -> ActivityChartScreen()
                    2 -> AnalyticsDonutScreen()
                }
            }
        }
    }
}

@Composable
fun HomePosScreen(viewModel: MainViewModel) {
    val inventoryItems by viewModel.inventory.observeAsState(emptyList())

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF6200EA), Color(0xFF1A237E))
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("POS Items", style = MaterialTheme.typography.headlineLarge, color = Color.White)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(inventoryItems.size) { index ->
                val item = inventoryItems[index]
                Card(
                    modifier = Modifier.fillMaxWidth().height(80.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize().padding(16.dp),       
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween        
                    ) {
                        Text(item.name ?: "Item ${index + 1}", style = MaterialTheme.typography.titleMedium)
                        Text("$${String.format("%.2f", item.unitPriceMinor / 100.0)}", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun ActivityChartScreen() {
    var animationPlayed by remember { mutableStateOf(false) }
    val animatedProgress by animateFloatAsState(
        targetValue = if (animationPlayed) 1f else 0f,
        animationSpec = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
        label = "ChartAnimation"
    )

    LaunchedEffect(Unit) {
        animationPlayed = true
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Activity Chart", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        Canvas(modifier = Modifier.fillMaxWidth().height(200.dp)) {
            val width = size.width
            val height = size.height
            val path = Path().apply {
                moveTo(0f, height * 0.8f)
                val points = listOf(
                    Offset(width * 0.2f, height * 0.5f),
                    Offset(width * 0.4f, height * 0.7f),
                    Offset(width * 0.6f, height * 0.3f),
                    Offset(width * 0.8f, height * 0.6f),
                    Offset(width, height * 0.2f)
                )
                
                var prevPoint = Offset(0f, height * 0.8f)
                points.forEach { point ->
                    quadraticBezierTo(
                        (prevPoint.x + point.x) / 2,
                        prevPoint.y,
                        point.x,
                        point.y
                    )
                    prevPoint = point
                }
            }

            drawPath(
                path = path,
                color = Color(0xFF6200EA),
                style = Stroke(width = 8f, cap = StrokeCap.Round),
                alpha = 1f
            )
            
            drawRect(
                color = Color.White,
                topLeft = Offset(width * animatedProgress, 0f),
                size = androidx.compose.ui.geometry.Size(width * (1f - animatedProgress), height)
            )
        }
    }
}

@Composable
fun AnalyticsDonutScreen() {
    var animationPlayed by remember { mutableStateOf(false) }
    val sweepAngle by animateFloatAsState(
        targetValue = if (animationPlayed) 360f else 0f,
        animationSpec = tween(durationMillis = 2000, easing = FastOutSlowInEasing),
        label = "DonutAnimation"
    )

    LaunchedEffect(Unit) {
        animationPlayed = true
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Sales Analytics", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))

        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(250.dp)) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawArc(
                    color = Color.LightGray,
                    startAngle = 0f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = 40f, cap = StrokeCap.Round)
                )

                drawArc(
                    brush = Brush.sweepGradient(
                        colors = listOf(Color(0xFF6200EA), Color(0xFF00B0FF), Color(0xFF6200EA))
                    ),
                    startAngle = -90f,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    style = Stroke(width = 40f, cap = StrokeCap.Round)
                )
            }
            Text("${(sweepAngle / 360 * 100).toInt()}%", style = MaterialTheme.typography.headlineLarge)
        }
    }
}
