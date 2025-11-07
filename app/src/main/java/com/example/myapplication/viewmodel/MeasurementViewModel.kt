package com.example.myapplication.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.MeasurementDatabase
import com.example.myapplication.data.MeasurementEntity
import com.example.myapplication.data.MeasurementRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * 测量记录ViewModel
 */
class MeasurementViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: MeasurementRepository
    
    val allMeasurements: StateFlow<List<MeasurementEntity>>
    val measurementCount: StateFlow<Int>
    val averageHeightDifference: StateFlow<Double?>
    
    init {
        val database = MeasurementDatabase.getDatabase(application)
        repository = MeasurementRepository(database.measurementDao())
        
        allMeasurements = repository.allMeasurements
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
        
        measurementCount = repository.measurementCount
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = 0
            )
        
        averageHeightDifference = repository.averageHeightDifference
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = null
            )
    }
    
    fun insertMeasurement(measurement: MeasurementEntity) {
        viewModelScope.launch {
            repository.insertMeasurement(measurement)
        }
    }
    
    fun updateMeasurement(measurement: MeasurementEntity) {
        viewModelScope.launch {
            repository.updateMeasurement(measurement)
        }
    }
    
    fun deleteMeasurement(measurement: MeasurementEntity) {
        viewModelScope.launch {
            repository.deleteMeasurement(measurement)
        }
    }
    
    suspend fun getMeasurementById(id: Long): MeasurementEntity? {
        return repository.getMeasurementById(id)
    }
    
    fun deleteAllMeasurements() {
        viewModelScope.launch {
            repository.deleteAllMeasurements()
        }
    }
    
    // 加载样例数据
    fun loadSampleData() {
        viewModelScope.launch {
            val sampleData = com.example.myapplication.data.SampleDataGenerator.generateSampleMeasurements()
            sampleData.forEach { measurement ->
                repository.insertMeasurement(measurement)
            }
        }
    }
    
    // 生成CSV格式的数据
    fun generateCSVData(measurements: List<MeasurementEntity>): String {
        val header = "测站点号,仪器高(m),后视点,后视高程(m),后视距离(m),前视点,前视高程(m),前视距离(m),竖直角(°),高差(m),备注,记录时间\n"
        val rows = measurements.joinToString("\n") { measurement ->
            "${measurement.stationNumber}," +
            "${measurement.instrumentHeight}," +
            "${measurement.backSightPoint}," +
            "${measurement.backSightHeight}," +
            "${measurement.backSightDistance}," +
            "${measurement.foreSightPoint}," +
            "${measurement.foreSightHeight}," +
            "${measurement.foreSightDistance}," +
            "${measurement.verticalAngle}," +
            "${measurement.heightDifference}," +
            "${measurement.remarks}," +
            "${java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(measurement.timestamp)}"
        }
        return header + rows
    }
}

