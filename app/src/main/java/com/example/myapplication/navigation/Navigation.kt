package com.example.myapplication.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.data.MeasurementEntity
import com.example.myapplication.ui.screens.*
import com.example.myapplication.viewmodel.MeasurementViewModel
import kotlinx.coroutines.launch
import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.File

/**
 * 导航路由
 */
sealed class Screen(val route: String) {
    object MeasurementList : Screen("measurement_list")
    object AddMeasurement : Screen("add_measurement")
    object EditMeasurement : Screen("edit_measurement/{id}") {
        fun createRoute(id: Long) = "edit_measurement/$id"
    }
    object MeasurementDetail : Screen("measurement_detail/{id}") {
        fun createRoute(id: Long) = "measurement_detail/$id"
    }
    object Statistics : Screen("statistics")
}

/**
 * 应用导航
 */
@Composable
fun AppNavigation(
    viewModel: MeasurementViewModel,
    context: Context
) {
    val navController = rememberNavController()
    val measurements by viewModel.allMeasurements.collectAsState()
    val scope = rememberCoroutineScope()
    
    // 用于编辑和详情的测量记录
    var selectedMeasurement by remember { mutableStateOf<MeasurementEntity?>(null) }
    
    NavHost(
        navController = navController,
        startDestination = Screen.MeasurementList.route
    ) {
        // 列表页面
        composable(Screen.MeasurementList.route) {
            MeasurementListScreen(
                measurements = measurements,
                onAddClick = {
                    navController.navigate(Screen.AddMeasurement.route)
                },
                onItemClick = { measurement ->
                    selectedMeasurement = measurement
                    navController.navigate(Screen.MeasurementDetail.createRoute(measurement.id))
                },
                onStatisticsClick = {
                    navController.navigate(Screen.Statistics.route)
                },
                onExportClick = {
                    exportData(context, viewModel, measurements)
                },
                onDeleteAll = {
                    viewModel.deleteAllMeasurements()
                },
                onLoadSampleData = {
                    viewModel.loadSampleData()
                }
            )
        }
        
        // 添加页面
        composable(Screen.AddMeasurement.route) {
            AddEditMeasurementScreen(
                measurement = null,
                onSave = { measurement ->
                    viewModel.insertMeasurement(measurement)
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
        
        // 编辑页面
        composable(Screen.EditMeasurement.route) {
            selectedMeasurement?.let { measurement ->
                AddEditMeasurementScreen(
                    measurement = measurement,
                    onSave = { updatedMeasurement ->
                        viewModel.updateMeasurement(updatedMeasurement)
                        navController.popBackStack()
                    },
                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }
        }
        
        // 详情页面
        composable(Screen.MeasurementDetail.route) {
            selectedMeasurement?.let { measurement ->
                MeasurementDetailScreen(
                    measurement = measurement,
                    onBack = {
                        navController.popBackStack()
                    },
                    onEdit = {
                        navController.navigate(Screen.EditMeasurement.createRoute(measurement.id))
                    },
                    onDelete = {
                        viewModel.deleteMeasurement(measurement)
                        navController.popBackStack()
                    }
                )
            }
        }
        
        // 统计页面
        composable(Screen.Statistics.route) {
            StatisticsScreen(
                measurements = measurements,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

/**
 * 导出数据为CSV
 */
private fun exportData(
    context: Context,
    viewModel: MeasurementViewModel,
    measurements: List<MeasurementEntity>
) {
    try {
        val csvData = viewModel.generateCSVData(measurements)
        val fileName = "measurements_${System.currentTimeMillis()}.csv"
        val file = File(context.cacheDir, fileName)
        file.writeText(csvData)
        
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "三角高程测量数据")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        
        context.startActivity(Intent.createChooser(shareIntent, "导出数据"))
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

