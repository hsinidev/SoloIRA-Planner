package com.example.soloiraplanner.presentation.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.soloiraplanner.presentation.viewmodel.AppViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(viewModel: AppViewModel = hiltViewModel()) {
    val totalContributed by viewModel.totalContributed.collectAsState()
    val growthProjections by viewModel.growthProjections.collectAsState()
    val contributions by viewModel.contributions.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        TopAppBar(
            title = { Text("SoloIRA Retirement Planner", fontWeight = FontWeight.Bold) },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background,
                titleContentColor = MaterialTheme.colorScheme.primary
            )
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Total Principal Saved", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                Text(String.format("$%,.2f", totalContributed), fontSize = 24.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text("SoloIRA annual limit (2026): $69,000", fontSize = 12.sp)
            }
        }

        Text("20-Year Capital Compound Growth (8% rate Canvas)", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .background(MaterialTheme.colorScheme.surface, shape = MaterialTheme.shapes.medium)
                .padding(12.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val width = size.width
                val height = size.height
                
                if (growthProjections.isNotEmpty()) {
                    val maxProj = growthProjections.last().coerceAtLeast(1.0)
                    val points = growthProjections.mapIndexed { index, balance ->
                        val x = index * (width / 19f)
                        val norm = (balance / maxProj).coerceIn(0.0, 1.0)
                        val y = height - (norm.toFloat() * height)
                        Offset(x, y)
                    }

                    val path = Path()
                    path.moveTo(points[0].x, points[0].y)
                    for (i in 1 until points.size) {
                        path.lineTo(points[i].x, points[i].y)
                    }

                    drawPath(
                        path = path,
                        color = Color(0xFF4F46E5),
                        style = Stroke(width = 4f)
                    )

                    points.takeLast(1).forEach { pt ->
                        drawCircle(color = Color(0xFF059669), radius = 8f, center = pt)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("Contribution History Logs", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(contributions) { log ->
                Row(
                    modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface).padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Tax Year ${log.taxYear}", fontWeight = FontWeight.Medium)
                    Text(String.format("$%,.2f", log.amount), color = Color(0xFF059669), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
