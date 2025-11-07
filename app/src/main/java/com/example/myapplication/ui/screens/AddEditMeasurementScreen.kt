package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.data.MeasurementEntity
import com.example.myapplication.ui.components.*
import com.example.myapplication.ui.theme.*

/**
 * 添加/编辑测量记录界面
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditMeasurementScreen(
    measurement: MeasurementEntity? = null,
    onSave: (MeasurementEntity) -> Unit,
    onCancel: () -> Unit
) {
    val isEditMode = measurement != null
    
    // 表单状态
    var stationNumber by remember { mutableStateOf(measurement?.stationNumber ?: "") }
    var instrumentHeight by remember { mutableStateOf(measurement?.instrumentHeight?.toString() ?: "") }
    var backSightPoint by remember { mutableStateOf(measurement?.backSightPoint ?: "") }
    var backSightHeight by remember { mutableStateOf(measurement?.backSightHeight?.toString() ?: "") }
    var backSightDistance by remember { mutableStateOf(measurement?.backSightDistance?.toString() ?: "") }
    var foreSightPoint by remember { mutableStateOf(measurement?.foreSightPoint ?: "") }
    var foreSightHeight by remember { mutableStateOf(measurement?.foreSightHeight?.toString() ?: "") }
    var foreSightDistance by remember { mutableStateOf(measurement?.foreSightDistance?.toString() ?: "") }
    var verticalAngle by remember { mutableStateOf(measurement?.verticalAngle?.toString() ?: "") }
    var heightDifference by remember { mutableStateOf(measurement?.heightDifference?.toString() ?: "") }
    
    // 新增：盘左盘右竖直角
    var verticalAngleLeft by remember { mutableStateOf(measurement?.verticalAngleLeft?.toString() ?: "") }
    var verticalAngleRight by remember { mutableStateOf(measurement?.verticalAngleRight?.toString() ?: "") }
    
    // 新增：两次测距
    var distance1 by remember { mutableStateOf(measurement?.distance1?.toString() ?: "") }
    var distance2 by remember { mutableStateOf(measurement?.distance2?.toString() ?: "") }
    
    var remarks by remember { mutableStateOf(measurement?.remarks ?: "") }
    
    // 验证表单
    val isFormValid = remember(
        stationNumber, instrumentHeight, backSightPoint, backSightHeight,
        backSightDistance, foreSightPoint, foreSightHeight, foreSightDistance,
        verticalAngle, heightDifference
    ) {
        stationNumber.isNotBlank() &&
        instrumentHeight.toDoubleOrNull() != null &&
        backSightPoint.isNotBlank() &&
        backSightHeight.toDoubleOrNull() != null &&
        backSightDistance.toDoubleOrNull() != null &&
        foreSightPoint.isNotBlank() &&
        foreSightHeight.toDoubleOrNull() != null &&
        foreSightDistance.toDoubleOrNull() != null &&
        verticalAngle.toDoubleOrNull() != null &&
        heightDifference.toDoubleOrNull() != null
    }
    
    Scaffold(
        topBar = {
            IOSTopBar(
                title = if (isEditMode) "编辑记录" else "新建记录",
                showBackButton = true,
                onBackClick = onCancel,
                actions = {
                    TextButton(
                        onClick = {
                            val newMeasurement = MeasurementEntity(
                                id = measurement?.id ?: 0,
                                stationNumber = stationNumber,
                                instrumentHeight = instrumentHeight.toDouble(),
                                backSightPoint = backSightPoint,
                                backSightHeight = backSightHeight.toDouble(),
                                backSightDistance = backSightDistance.toDouble(),
                                foreSightPoint = foreSightPoint,
                                foreSightHeight = foreSightHeight.toDouble(),
                                foreSightDistance = foreSightDistance.toDouble(),
                                verticalAngle = verticalAngle.toDouble(),
                                heightDifference = heightDifference.toDouble(),
                                verticalAngleLeft = verticalAngleLeft.toDoubleOrNull(),
                                verticalAngleRight = verticalAngleRight.toDoubleOrNull(),
                                distance1 = distance1.toDoubleOrNull(),
                                distance2 = distance2.toDoubleOrNull(),
                                remarks = remarks,
                                timestamp = measurement?.timestamp ?: System.currentTimeMillis()
                            )
                            onSave(newMeasurement)
                        },
                        enabled = isFormValid
                    ) {
                        Text(
                            text = "保存",
                            color = if (isFormValid) iOSBlue else iOSTextTertiary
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
            // 测站信息
            SectionCard(title = "测站信息") {
                IOSTextField(
                    value = stationNumber,
                    onValueChange = { stationNumber = it },
                    label = "测站点号",
                    placeholder = "输入测站点号",
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                IOSTextField(
                    value = instrumentHeight,
                    onValueChange = { instrumentHeight = it },
                    label = "仪器高 (米)",
                    placeholder = "输入仪器高度",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            // 后视点信息
            SectionCard(title = "后视点信息") {
                IOSTextField(
                    value = backSightPoint,
                    onValueChange = { backSightPoint = it },
                    label = "后视点点号",
                    placeholder = "输入后视点点号",
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                IOSTextField(
                    value = backSightHeight,
                    onValueChange = { backSightHeight = it },
                    label = "后视点高程 (米)",
                    placeholder = "输入高程",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                IOSTextField(
                    value = backSightDistance,
                    onValueChange = { backSightDistance = it },
                    label = "后视点距离 (米)",
                    placeholder = "输入距离",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            // 前视点信息
            SectionCard(title = "前视点信息") {
                IOSTextField(
                    value = foreSightPoint,
                    onValueChange = { foreSightPoint = it },
                    label = "前视点点号",
                    placeholder = "输入前视点点号",
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                IOSTextField(
                    value = foreSightHeight,
                    onValueChange = { foreSightHeight = it },
                    label = "前视点高程 (米)",
                    placeholder = "输入高程",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                IOSTextField(
                    value = foreSightDistance,
                    onValueChange = { foreSightDistance = it },
                    label = "前视点距离 (米)",
                    placeholder = "输入距离",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            // 观测数据
            SectionCard(title = "观测数据") {
                IOSTextField(
                    value = verticalAngle,
                    onValueChange = { verticalAngle = it },
                    label = "竖直角 (度)",
                    placeholder = "输入竖直角",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                IOSTextField(
                    value = heightDifference,
                    onValueChange = { heightDifference = it },
                    label = "高差 (米)",
                    placeholder = "输入高差",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            // 测站检核数据（新增）
            SectionCard(title = "测站检核数据（可选）") {
                // 盘左竖直角
                IOSTextField(
                    value = verticalAngleLeft,
                    onValueChange = { verticalAngleLeft = it },
                    label = "盘左竖直角 (度)",
                    placeholder = "输入盘左竖直角",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // 盘右竖直角
                IOSTextField(
                    value = verticalAngleRight,
                    onValueChange = { verticalAngleRight = it },
                    label = "盘右竖直角 (度)",
                    placeholder = "输入盘右竖直角",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // 第一次测距
                IOSTextField(
                    value = distance1,
                    onValueChange = { distance1 = it },
                    label = "第一次测距 (米)",
                    placeholder = "输入第一次测距",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // 第二次测距
                IOSTextField(
                    value = distance2,
                    onValueChange = { distance2 = it },
                    label = "第二次测距 (米)",
                    placeholder = "输入第二次测距",
                    keyboardType = KeyboardType.Decimal,
                    modifier = Modifier.fillMaxWidth()
                )
                
                // 实时显示检核结果
                if (verticalAngleLeft.isNotBlank() && verticalAngleRight.isNotBlank()) {
                    val left = verticalAngleLeft.toDoubleOrNull()
                    val right = verticalAngleRight.toDoubleOrNull()
                    if (left != null && right != null) {
                        Spacer(modifier = Modifier.height(12.dp))
                        IOSDivider()
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        val diff = kotlin.math.abs(left + right - 360.0) * 3600
                        val isExceeded = diff > 18.0
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "竖直角差值",
                                fontSize = 14.sp,
                                color = iOSTextSecondary
                            )
                            Text(
                                text = "%.2f″ %s".format(diff, if (isExceeded) "（超限！）" else "（合格）"),
                                fontSize = 14.sp,
                                color = if (isExceeded) iOSRed else iOSGreen,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
                
                if (distance1.isNotBlank() && distance2.isNotBlank()) {
                    val d1 = distance1.toDoubleOrNull()
                    val d2 = distance2.toDoubleOrNull()
                    if (d1 != null && d2 != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        val diff = kotlin.math.abs(d1 - d2)
                        val isExceeded = diff > 0.010
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "测距差值",
                                fontSize = 14.sp,
                                color = iOSTextSecondary
                            )
                            Text(
                                text = "%.3f m %s".format(diff, if (isExceeded) "（超限！）" else "（合格）"),
                                fontSize = 14.sp,
                                color = if (isExceeded) iOSRed else iOSGreen,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }
            
            // 备注
            SectionCard(title = "备注") {
                IOSTextField(
                    value = remarks,
                    onValueChange = { remarks = it },
                    label = "备注信息",
                    placeholder = "输入备注（可选）",
                    singleLine = false,
                    modifier = Modifier.fillMaxWidth()
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

/**
 * 分组卡片
 */
@Composable
fun SectionCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = iOSTextPrimary,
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

