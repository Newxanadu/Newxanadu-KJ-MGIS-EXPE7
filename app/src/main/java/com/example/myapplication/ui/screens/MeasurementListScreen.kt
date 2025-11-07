package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.MeasurementEntity
import com.example.myapplication.ui.components.*
import com.example.myapplication.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

/**
 * 测量记录列表主界面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeasurementListScreen(
    measurements: List<MeasurementEntity>,
    onAddClick: () -> Unit,
    onItemClick: (MeasurementEntity) -> Unit,
    onStatisticsClick: () -> Unit,
    onExportClick: () -> Unit,
    onDeleteAll: () -> Unit,
    onLoadSampleData: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var showSampleDataDialog by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            IOSTopBar(
                title = "三角高程测量",
                actions = {
                    IconButton(onClick = { showMenu = true }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "更多",
                            tint = iOSBlue
                        )
                    }
                    
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("加载样例数据") },
                            onClick = {
                                showMenu = false
                                showSampleDataDialog = true
                            },
                            leadingIcon = {
                                Icon(Icons.Default.LibraryBooks, contentDescription = null, tint = iOSGreen)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("统计分析") },
                            onClick = {
                                showMenu = false
                                onStatisticsClick()
                            },
                            leadingIcon = {
                                Icon(Icons.Default.Assessment, contentDescription = null)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("导出数据") },
                            onClick = {
                                showMenu = false
                                onExportClick()
                            },
                            leadingIcon = {
                                Icon(Icons.Default.FileUpload, contentDescription = null)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("删除全部", color = iOSRed) },
                            onClick = {
                                showMenu = false
                                showDeleteDialog = true
                            },
                            leadingIcon = {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = null,
                                    tint = iOSRed
                                )
                            }
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = iOSBlue,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "添加记录"
                )
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(iOSBackground)
                .padding(paddingValues)
        ) {
            if (measurements.isEmpty()) {
                EmptyStateView(onLoadSampleData = onLoadSampleData)
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(measurements) { measurement ->
                        MeasurementCard(
                            measurement = measurement,
                            onClick = { onItemClick(measurement) }
                        )
                    }
                }
            }
        }
    }
    
    // 删除确认对话框
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("确认删除") },
            text = { Text("确定要删除所有测量记录吗？此操作不可恢复。") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                        onDeleteAll()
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
    
    // 样例数据说明对话框
    if (showSampleDataDialog) {
        AlertDialog(
            onDismissRequest = { showSampleDataDialog = false },
            title = { 
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        Icons.Default.LibraryBooks,
                        contentDescription = null,
                        tint = iOSGreen
                    )
                    Text("加载专业样例数据")
                }
            },
            text = { 
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "将加载10组专业的三角高程测量样例数据，包括：",
                        fontWeight = FontWeight.Medium
                    )
                    Text("• 基准控制点测量（A组）")
                    Text("• 支导线测量和闭合检测（B组）")
                    Text("• 山地和跨河复杂地形测量（C组）")
                    Text("• 平地和城市区域测量（D组）")
                    Text("• 高精度控制点测量（E组）")
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "这些样例数据可帮助您：",
                        fontWeight = FontWeight.Medium
                    )
                    Text("✓ 学习三角高程测量的基本流程")
                    Text("✓ 了解不同地形的测量特点")
                    Text("✓ 练习数据记录和管理操作")
                    Text("✓ 测试统计分析和导出功能")
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showSampleDataDialog = false
                        onLoadSampleData()
                    }
                ) {
                    Text("加载样例", color = iOSGreen, fontWeight = FontWeight.SemiBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSampleDataDialog = false }) {
                    Text("取消", color = iOSBlue)
                }
            }
        )
    }
}

/**
 * 测量记录卡片
 */
@Composable
fun MeasurementCard(
    measurement: MeasurementEntity,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = iOSBackgroundSecondary
        ),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // 标题行
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "测站: ${measurement.stationNumber}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = iOSTextPrimary
                )
                
                Surface(
                    color = iOSBlueLight.copy(alpha = 0.2f),
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = "${measurement.heightDifference}m",
                        fontSize = 14.sp,
                        color = iOSBlue,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            // 详细信息
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    InfoItem("后视", measurement.backSightPoint)
                    Spacer(modifier = Modifier.height(6.dp))
                    InfoItem("前视", measurement.foreSightPoint)
                }
                
                Column(modifier = Modifier.weight(1f)) {
                    InfoItem("仪器高", "${measurement.instrumentHeight}m")
                    Spacer(modifier = Modifier.height(6.dp))
                    InfoItem("竖直角", "${measurement.verticalAngle}°")
                }
            }
            
            Spacer(modifier = Modifier.height(10.dp))
            IOSDivider()
            Spacer(modifier = Modifier.height(10.dp))
            
            // 时间
            Text(
                text = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
                    .format(measurement.timestamp),
                fontSize = 13.sp,
                color = iOSTextSecondary
            )
        }
    }
}

/**
 * 信息项
 */
@Composable
fun InfoItem(label: String, value: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "$label: ",
            fontSize = 14.sp,
            color = iOSTextSecondary
        )
        Text(
            text = value,
            fontSize = 14.sp,
            color = iOSTextPrimary,
            fontWeight = FontWeight.Medium
        )
    }
}

/**
 * 空状态视图
 */
@Composable
fun EmptyStateView(onLoadSampleData: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Description,
                contentDescription = null,
                modifier = Modifier.size(80.dp),
                tint = iOSTextTertiary
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "暂无测量记录",
                fontSize = 18.sp,
                color = iOSTextSecondary,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "点击右下角 + 添加新记录",
                fontSize = 14.sp,
                color = iOSTextTertiary
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // 分隔线
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = iOSSeparatorLight
                )
                Text(
                    text = "  或  ",
                    fontSize = 14.sp,
                    color = iOSTextTertiary
                )
                HorizontalDivider(
                    modifier = Modifier.weight(1f),
                    color = iOSSeparatorLight
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // 加载样例数据按钮
            Card(
                onClick = onLoadSampleData,
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = iOSGreen.copy(alpha = 0.1f)
                ),
                shape = MaterialTheme.shapes.medium,
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        color = iOSGreen,
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            Icon(
                                imageVector = Icons.Default.LibraryBooks,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                    
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "加载专业样例数据",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = iOSGreen
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "10组真实测量数据，帮助学习",
                            fontSize = 13.sp,
                            color = iOSTextSecondary
                        )
                    }
                    
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = iOSGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "💡 样例包含基准测量、支导线、山地、跨河等场景",
                fontSize = 12.sp,
                color = iOSTextTertiary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

