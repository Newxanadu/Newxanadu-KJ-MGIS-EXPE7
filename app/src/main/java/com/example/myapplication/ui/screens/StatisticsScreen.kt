package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.MeasurementEntity
import com.example.myapplication.ui.components.IOSTopBar
import com.example.myapplication.ui.theme.*

/**
 * 统计分析界面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    measurements: List<MeasurementEntity>,
    onBack: () -> Unit
) {
    val totalCount = measurements.size
    val averageHeightDiff = if (measurements.isNotEmpty()) {
        measurements.map { it.heightDifference }.average()
    } else 0.0
    
    val maxHeightDiff = measurements.maxOfOrNull { it.heightDifference } ?: 0.0
    val minHeightDiff = measurements.minOfOrNull { it.heightDifference } ?: 0.0
    
    val averageInstrumentHeight = if (measurements.isNotEmpty()) {
        measurements.map { it.instrumentHeight }.average()
    } else 0.0
    
    val averageVerticalAngle = if (measurements.isNotEmpty()) {
        measurements.map { it.verticalAngle }.average()
    } else 0.0
    
    Scaffold(
        topBar = {
            IOSTopBar(
                title = "统计分析",
                showBackButton = true,
                onBackClick = onBack
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(iOSBackground)
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 总览卡片
            StatisticCard(
                icon = Icons.Default.Assessment,
                title = "总记录数",
                value = "$totalCount",
                unit = "条",
                color = iOSBlue
            )
            
            // 高差统计
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "高差统计",
                    style = MaterialTheme.typography.titleMedium,
                    color = iOSTextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                
                StatisticCard(
                    icon = Icons.Default.TrendingUp,
                    title = "平均高差",
                    value = String.format("%.3f", averageHeightDiff),
                    unit = "米",
                    color = iOSGreen
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        StatisticCard(
                            icon = Icons.Default.ArrowUpward,
                            title = "最大高差",
                            value = String.format("%.3f", maxHeightDiff),
                            unit = "米",
                            color = iOSRed,
                            compact = true
                        )
                    }
                    
                    Box(modifier = Modifier.weight(1f)) {
                        StatisticCard(
                            icon = Icons.Default.ArrowDownward,
                            title = "最小高差",
                            value = String.format("%.3f", minHeightDiff),
                            unit = "米",
                            color = iOSBlue,
                            compact = true
                        )
                    }
                }
            }
            
            // 其他统计
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "其他统计",
                    style = MaterialTheme.typography.titleMedium,
                    color = iOSTextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                
                StatisticCard(
                    icon = Icons.Default.Height,
                    title = "平均仪器高",
                    value = String.format("%.3f", averageInstrumentHeight),
                    unit = "米",
                    color = iOSOrange
                )
                
                StatisticCard(
                    icon = Icons.Default.Rotate90DegreesCcw,
                    title = "平均竖直角",
                    value = String.format("%.2f", averageVerticalAngle),
                    unit = "度",
                    color = iOSYellow
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

/**
 * 统计卡片
 */
@Composable
fun StatisticCard(
    icon: ImageVector,
    title: String,
    value: String,
    unit: String,
    color: androidx.compose.ui.graphics.Color,
    compact: Boolean = false
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = iOSBackgroundSecondary
        ),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (compact) 12.dp else 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    color = color.copy(alpha = 0.15f),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.size(if (compact) 40.dp else 48.dp)
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = color,
                            modifier = Modifier.size(if (compact) 20.dp else 24.dp)
                        )
                    }
                }
                
                if (!compact) {
                    Text(
                        text = title,
                        fontSize = 15.sp,
                        color = iOSTextSecondary
                    )
                }
            }
            
            Column(
                horizontalAlignment = Alignment.End
            ) {
                if (compact) {
                    Text(
                        text = title,
                        fontSize = 12.sp,
                        color = iOSTextSecondary
                    )
                }
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = value,
                        fontSize = if (compact) 18.sp else 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = color
                    )
                    Text(
                        text = unit,
                        fontSize = if (compact) 12.sp else 14.sp,
                        color = iOSTextSecondary,
                        modifier = Modifier.padding(bottom = if (compact) 2.dp else 4.dp)
                    )
                }
            }
        }
    }
}

