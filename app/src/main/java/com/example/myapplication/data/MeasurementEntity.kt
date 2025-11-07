package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import java.util.Date
import kotlin.math.abs

/**
 * 三角高程测量记录实体类
 */
@Entity(tableName = "measurements")
data class MeasurementEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    // 测站信息
    val stationNumber: String,           // 测站点号
    val instrumentHeight: Double,        // 仪器高（米）
    
    // 后视点信息
    val backSightPoint: String,          // 后视点点号
    val backSightHeight: Double,         // 后视点高程（米）
    val backSightDistance: Double,       // 后视点距离（米）
    
    // 前视点信息
    val foreSightPoint: String,          // 前视点点号
    val foreSightHeight: Double,         // 前视点高程（米）
    val foreSightDistance: Double,       // 前视点距离（米）
    
    // 观测数据
    val verticalAngle: Double,           // 竖直角（度）- 兼容旧数据
    val heightDifference: Double,        // 高差（米）
    
    // 盘左盘右观测数据（新增）
    val verticalAngleLeft: Double? = null,   // 盘左竖直角（度）
    val verticalAngleRight: Double? = null,  // 盘右竖直角（度）
    
    // 两次测距数据（新增）
    val distance1: Double? = null,        // 第一次测距（米）
    val distance2: Double? = null,        // 第二次测距（米）
    
    // 备注和时间
    val remarks: String = "",            // 备注
    val timestamp: Long = System.currentTimeMillis()  // 记录时间
) {
    /**
     * 计算测站检核结果
     */
    @Ignore
    fun getCheckResult(): CheckResult {
        return CheckResult(
            verticalAngleLeft = verticalAngleLeft,
            verticalAngleRight = verticalAngleRight,
            distance1 = distance1,
            distance2 = distance2
        )
    }
}

/**
 * 测站检核结果
 * @param verticalAngleLimit 竖直角限差（秒），默认18"
 * @param distanceLimit 测距限差（毫米），默认10mm
 */
data class CheckResult(
    val verticalAngleLeft: Double? = null,
    val verticalAngleRight: Double? = null,
    val distance1: Double? = null,
    val distance2: Double? = null,
    val verticalAngleLimit: Double = 18.0,  // 竖直角限差（秒）
    val distanceLimit: Double = 0.010       // 测距限差（米）= 10mm
) {
    /**
     * 盘左盘右竖直角差值（秒）
     * 竖直角差值公式：|盘左 + 盘右 - 360°| 转换为秒
     */
    val verticalAngleDiff: Double? = if (verticalAngleLeft != null && verticalAngleRight != null) {
        abs(verticalAngleLeft + verticalAngleRight - 360.0) * 3600  // 转换为秒
    } else null
    
    /**
     * 两次测距差值（米）
     */
    val distanceDiff: Double? = if (distance1 != null && distance2 != null) {
        abs(distance1 - distance2)
    } else null
    
    /**
     * 竖直角是否超限
     */
    val isVerticalAngleExceeded: Boolean = 
        verticalAngleDiff?.let { it > verticalAngleLimit } ?: false
    
    /**
     * 测距是否超限
     */
    val isDistanceExceeded: Boolean = 
        distanceDiff?.let { it > distanceLimit } ?: false
    
    /**
     * 是否有任何超限
     */
    val hasAnyExceeded: Boolean = isVerticalAngleExceeded || isDistanceExceeded
    
    /**
     * 竖直角检核状态描述
     */
    val verticalAngleStatus: String = when {
        verticalAngleDiff == null -> "未检核"
        isVerticalAngleExceeded -> "超限"
        else -> "合格"
    }
    
    /**
     * 测距检核状态描述
     */
    val distanceStatus: String = when {
        distanceDiff == null -> "未检核"
        isDistanceExceeded -> "超限"
        else -> "合格"
    }
}

