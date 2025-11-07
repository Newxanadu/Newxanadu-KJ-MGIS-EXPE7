package com.example.myapplication.data

import kotlinx.coroutines.flow.Flow

/**
 * 测量记录仓库
 */
class MeasurementRepository(private val dao: MeasurementDao) {
    
    val allMeasurements: Flow<List<MeasurementEntity>> = dao.getAllMeasurements()
    
    val measurementCount: Flow<Int> = dao.getMeasurementCount()
    
    val averageHeightDifference: Flow<Double?> = dao.getAverageHeightDifference()
    
    suspend fun getMeasurementById(id: Long): MeasurementEntity? {
        return dao.getMeasurementById(id)
    }
    
    suspend fun insertMeasurement(measurement: MeasurementEntity): Long {
        return dao.insertMeasurement(measurement)
    }
    
    suspend fun updateMeasurement(measurement: MeasurementEntity) {
        dao.updateMeasurement(measurement)
    }
    
    suspend fun deleteMeasurement(measurement: MeasurementEntity) {
        dao.deleteMeasurement(measurement)
    }
    
    suspend fun deleteAllMeasurements() {
        dao.deleteAllMeasurements()
    }
}

