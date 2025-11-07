package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.MeasurementEntity
import com.example.myapplication.ui.components.*
import com.example.myapplication.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

/**
 * 测量记录详情界面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeasurementDetailScreen(
    measurement: MeasurementEntity,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            IOSTopBar(
                title = "记录详情",
                showBackButton = true,
                onBackClick = onBack,
                actions = {
                    IconButton(onClick = onEdit) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "编辑",
                            tint = iOSBlue
                        )
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "删除",
                            tint = iOSRed
                        )
                    }
                }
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
            // 测站信息卡片
            DetailCard(title = "测站信息") {
                DetailRow(label = "测站点号", value = measurement.stationNumber)
                IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                DetailRow(
                    label = "仪器高",
                    value = "${measurement.instrumentHeight} m"
                )
                IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                DetailRow(
                    label = "记录时间",
                    value = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
                        .format(measurement.timestamp)
                )
            }
            
            // 后视点信息卡片
            DetailCard(title = "后视点信息") {
                DetailRow(label = "点号", value = measurement.backSightPoint)
                IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                DetailRow(
                    label = "高程",
                    value = "${measurement.backSightHeight} m"
                )
                IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                DetailRow(
                    label = "距离",
                    value = "${measurement.backSightDistance} m"
                )
            }
            
            // 前视点信息卡片
            DetailCard(title = "前视点信息") {
                DetailRow(label = "点号", value = measurement.foreSightPoint)
                IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                DetailRow(
                    label = "高程",
                    value = "${measurement.foreSightHeight} m"
                )
                IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                DetailRow(
                    label = "距离",
                    value = "${measurement.foreSightDistance} m"
                )
            }
            
            // 观测数据卡片
            DetailCard(title = "观测数据") {
                DetailRow(
                    label = "竖直角",
                    value = "${measurement.verticalAngle}°"
                )
                IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                DetailRow(
                    label = "高差",
                    value = "${measurement.heightDifference} m",
                    valueColor = iOSBlue,
                    valueBold = true
                )
            }
            
            // 测站检核信息卡片（新增）
            val checkResult = measurement.getCheckResult()
            if (checkResult.verticalAngleDiff != null || checkResult.distanceDiff != null) {
                DetailCard(title = "测站检核信息") {
                    // 盘左竖直角
                    if (measurement.verticalAngleLeft != null) {
                        DetailRow(
                            label = "盘左竖直角",
                            value = "${measurement.verticalAngleLeft}°"
                        )
                        IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                    }
                    
                    // 盘右竖直角
                    if (measurement.verticalAngleRight != null) {
                        DetailRow(
                            label = "盘右竖直角",
                            value = "${measurement.verticalAngleRight}°"
                        )
                        IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                    }
                    
                    // 竖直角检核结果
                    if (checkResult.verticalAngleDiff != null) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "竖直角差值",
                                    fontSize = 15.sp,
                                    color = iOSTextSecondary
                                )
                                Text(
                                    text = String.format("%.2f″", checkResult.verticalAngleDiff),
                                    fontSize = 15.sp,
                                    color = iOSTextPrimary,
                                    fontWeight = FontWeight.Normal
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(4.dp))
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "检核状态",
                                    fontSize = 15.sp,
                                    color = iOSTextSecondary
                                )
                                
                                Surface(
                                    color = if (checkResult.isVerticalAngleExceeded) 
                                        iOSRed.copy(alpha = 0.15f) 
                                    else 
                                        iOSGreen.copy(alpha = 0.15f),
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Text(
                                        text = checkResult.verticalAngleStatus,
                                        fontSize = 14.sp,
                                        color = if (checkResult.isVerticalAngleExceeded) iOSRed else iOSGreen,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                        
                        IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                    }
                    
                    // 第一次测距
                    if (measurement.distance1 != null) {
                        DetailRow(
                            label = "第一次测距",
                            value = "${measurement.distance1} m"
                        )
                        IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                    }
                    
                    // 第二次测距
                    if (measurement.distance2 != null) {
                        DetailRow(
                            label = "第二次测距",
                            value = "${measurement.distance2} m"
                        )
                        IOSDivider(modifier = Modifier.padding(vertical = 8.dp))
                    }
                    
                    // 测距检核结果
                    if (checkResult.distanceDiff != null) {
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "测距差值",
                                    fontSize = 15.sp,
                                    color = iOSTextSecondary
                                )
                                Text(
                                    text = String.format("%.3f m", checkResult.distanceDiff),
                                    fontSize = 15.sp,
                                    color = iOSTextPrimary,
                                    fontWeight = FontWeight.Normal
                                )
                            }
                            
                            Spacer(modifier = Modifier.height(4.dp))
                            
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "检核状态",
                                    fontSize = 15.sp,
                                    color = iOSTextSecondary
                                )
                                
                                Surface(
                                    color = if (checkResult.isDistanceExceeded) 
                                        iOSRed.copy(alpha = 0.15f) 
                                    else 
                                        iOSGreen.copy(alpha = 0.15f),
                                    shape = MaterialTheme.shapes.small
                                ) {
                                    Text(
                                        text = checkResult.distanceStatus,
                                        fontSize = 14.sp,
                                        color = if (checkResult.isDistanceExceeded) iOSRed else iOSGreen,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
            
            // 备注卡片
            if (measurement.remarks.isNotBlank()) {
                DetailCard(title = "备注") {
                    Text(
                        text = measurement.remarks,
                        fontSize = 15.sp,
                        color = iOSTextPrimary,
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
    
    // 删除确认对话框
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("确认删除") },
            text = { Text("确定要删除这条测量记录吗？") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onDelete()
                    }
                ) {
                    Text("删除", color = iOSRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("取消", color = iOSBlue)
                }
            }
        )
    }
}

/**
 * 详情卡片
 */
@Composable
fun DetailCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = iOSTextPrimary,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = iOSBackgroundSecondary
            ),
            shape = MaterialTheme.shapes.medium,
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                content()
            }
        }
    }
}

/**
 * 详情行
 */
@Composable
fun DetailRow(
    label: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color = iOSTextPrimary,
    valueBold: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 15.sp,
            color = iOSTextSecondary
        )
        Text(
            text = value,
            fontSize = 15.sp,
            color = valueColor,
            fontWeight = if (valueBold) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

