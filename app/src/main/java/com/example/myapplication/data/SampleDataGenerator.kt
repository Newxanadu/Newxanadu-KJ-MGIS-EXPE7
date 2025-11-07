package com.example.myapplication.data

/**
 * 专业样例数据生成器
 * 提供真实的三角高程测量样例数据供学习使用
 */
object SampleDataGenerator {
    
    /**
     * 生成专业的三角高程测量样例数据
     */
    fun generateSampleMeasurements(): List<MeasurementEntity> {
        return listOf(
            // 样例1：基准控制点测量 - 带检核（合格）
            MeasurementEntity(
                stationNumber = "A01",
                instrumentHeight = 1.523,
                backSightPoint = "BM-1",
                backSightHeight = 125.680,
                backSightDistance = 85.5,
                foreSightPoint = "TP-1",
                foreSightHeight = 128.345,
                foreSightDistance = 92.3,
                verticalAngle = 1.75,
                heightDifference = 2.665,
                verticalAngleLeft = 91.75,      // 盘左竖直角
                verticalAngleRight = 268.24,    // 盘右竖直角（差值15"，合格）
                distance1 = 85.498,             // 第一次测距
                distance2 = 85.503,             // 第二次测距（差值5mm，合格）
                remarks = "晴天，能见度良好，测量条件优秀，检核合格",
                timestamp = System.currentTimeMillis() - 86400000 * 5 // 5天前
            ),
            
            // 样例2：中继点测量
            MeasurementEntity(
                stationNumber = "A02",
                instrumentHeight = 1.515,
                backSightPoint = "TP-1",
                backSightHeight = 128.345,
                backSightDistance = 78.2,
                foreSightPoint = "TP-2",
                foreSightHeight = 131.120,
                foreSightDistance = 88.7,
                verticalAngle = 2.03,
                heightDifference = 2.775,
                remarks = "多云，测量精度A级",
                timestamp = System.currentTimeMillis() - 86400000 * 4 // 4天前
            ),
            
            // 样例3：高程控制点测量 - 带检核（竖直角超限）
            MeasurementEntity(
                stationNumber = "A03",
                instrumentHeight = 1.530,
                backSightPoint = "TP-2",
                backSightHeight = 131.120,
                backSightDistance = 95.8,
                foreSightPoint = "CP-1",
                foreSightHeight = 129.458,
                foreSightDistance = 102.5,
                verticalAngle = -0.93,
                heightDifference = -1.662,
                verticalAngleLeft = 89.07,      // 盘左竖直角
                verticalAngleRight = 270.95,    // 盘右竖直角（差值24"，超限！）
                distance1 = 95.795,             // 第一次测距
                distance2 = 95.802,             // 第二次测距（差值7mm，合格）
                remarks = "下坡段测量，已进行气象改正，竖直角超限需重测",
                timestamp = System.currentTimeMillis() - 86400000 * 3 // 3天前
            ),
            
            // 样例4：支导线测量
            MeasurementEntity(
                stationNumber = "B01",
                instrumentHeight = 1.520,
                backSightPoint = "CP-1",
                backSightHeight = 129.458,
                backSightDistance = 68.3,
                foreSightPoint = "SP-1",
                foreSightHeight = 132.890,
                foreSightDistance = 73.9,
                verticalAngle = 2.85,
                heightDifference = 3.432,
                remarks = "分支测量点，坡度较大",
                timestamp = System.currentTimeMillis() - 86400000 * 2 // 2天前
            ),
            
            // 样例5：闭合检测
            MeasurementEntity(
                stationNumber = "B02",
                instrumentHeight = 1.518,
                backSightPoint = "SP-1",
                backSightHeight = 132.890,
                backSightDistance = 81.6,
                foreSightPoint = "BM-2",
                foreSightHeight = 135.223,
                foreSightDistance = 76.4,
                verticalAngle = 1.68,
                heightDifference = 2.333,
                remarks = "闭合检测点，闭合差±2mm，符合规范要求",
                timestamp = System.currentTimeMillis() - 86400000 * 1 // 1天前
            ),
            
            // 样例6：山地测量 - 带检核（测距超限）
            MeasurementEntity(
                stationNumber = "C01",
                instrumentHeight = 1.505,
                backSightPoint = "BM-2",
                backSightHeight = 135.223,
                backSightDistance = 112.5,
                foreSightPoint = "MP-1",
                foreSightHeight = 142.685,
                foreSightDistance = 105.8,
                verticalAngle = 3.82,
                heightDifference = 7.462,
                verticalAngleLeft = 93.82,      // 盘左竖直角
                verticalAngleRight = 266.17,    // 盘右竖直角（差值10"，合格）
                distance1 = 112.485,            // 第一次测距
                distance2 = 112.498,            // 第二次测距（差值13mm，超限！）
                remarks = "山地测量，坡度大，已进行斜距改正，测距超限需重测",
                timestamp = System.currentTimeMillis() - 3600000 * 18 // 18小时前
            ),
            
            // 样例7：跨河测量
            MeasurementEntity(
                stationNumber = "C02",
                instrumentHeight = 1.528,
                backSightPoint = "MP-1",
                backSightHeight = 142.685,
                backSightDistance = 156.3,
                foreSightPoint = "RP-1",
                foreSightHeight = 141.320,
                foreSightDistance = 148.7,
                verticalAngle = -0.51,
                heightDifference = -1.365,
                remarks = "跨河段测量，距离较长，已考虑大气折光和地球曲率影响",
                timestamp = System.currentTimeMillis() - 3600000 * 12 // 12小时前
            ),
            
            // 样例8：平地测量 - 带检核（两项都超限）
            MeasurementEntity(
                stationNumber = "D01",
                instrumentHeight = 1.512,
                backSightPoint = "RP-1",
                backSightHeight = 141.320,
                backSightDistance = 65.2,
                foreSightPoint = "FP-1",
                foreSightHeight = 141.580,
                foreSightDistance = 71.8,
                verticalAngle = 0.22,
                heightDifference = 0.260,
                verticalAngleLeft = 90.22,      // 盘左竖直角
                verticalAngleRight = 269.76,    // 盘右竖直角（差值22"，超限！）
                distance1 = 65.185,             // 第一次测距
                distance2 = 65.198,             // 第二次测距（差值13mm，超限！）
                remarks = "平地测量，高差较小，精度要求高，两项检核都超限需重测",
                timestamp = System.currentTimeMillis() - 3600000 * 6 // 6小时前
            ),
            
            // 样例9：城市测量
            MeasurementEntity(
                stationNumber = "D02",
                instrumentHeight = 1.525,
                backSightPoint = "FP-1",
                backSightHeight = 141.580,
                backSightDistance = 58.9,
                foreSightPoint = "UP-1",
                foreSightHeight = 143.125,
                foreSightDistance = 62.3,
                verticalAngle = 1.52,
                heightDifference = 1.545,
                remarks = "城市建筑区测量，注意避开障碍物",
                timestamp = System.currentTimeMillis() - 3600000 * 3 // 3小时前
            ),
            
            // 样例10：精密测量 - 带检核（全部合格）
            MeasurementEntity(
                stationNumber = "E01",
                instrumentHeight = 1.520,
                backSightPoint = "UP-1",
                backSightHeight = 143.125,
                backSightDistance = 45.6,
                foreSightPoint = "EP-1",
                foreSightHeight = 144.872,
                foreSightDistance = 48.2,
                verticalAngle = 2.18,
                heightDifference = 1.747,
                verticalAngleLeft = 92.18,      // 盘左竖直角
                verticalAngleRight = 267.82,    // 盘右竖直角（差值8"，合格）
                distance1 = 45.598,             // 第一次测距
                distance2 = 45.602,             // 第二次测距（差值4mm，合格）
                remarks = "精密控制点测量，三次观测取平均值，中误差±0.5mm，检核全部合格",
                timestamp = System.currentTimeMillis() - 3600000 * 1 // 1小时前
            )
        )
    }
    
    /**
     * 获取样例数据的说明信息
     */
    fun getSampleDataDescription(): String {
        return """
            样例数据说明：
            
            本应用提供了10组专业的三角高程测量样例数据，涵盖了实际测量工作中的各种典型场景：
            
            1. A01-A03：基准控制点到高程控制点的连续测量
            2. B01-B02：支导线测量和闭合检测
            3. C01-C02：山地和跨河等复杂地形测量
            4. D01-D02：平地和城市区域测量
            5. E01：高精度控制点测量
            
            数据特点：
            - 测站点号按测量路线编排（A、B、C、D、E组）
            - 高程数据连续，符合实际测量逻辑
            - 高差与竖直角相匹配
            - 包含各种地形条件的备注说明
            - 时间跨度从5天前到1小时前，模拟真实工作流程
            - 部分测站包含完整的检核数据（盘左盘右竖直角、两次测距）
            
            测站检核说明：
            - A01：检核数据合格（竖直角差15"，测距差5mm）
            - A03：竖直角超限（差值24"，超过18"限差）
            - C01：测距超限（差值13mm，超过10mm限差）
            - D01：两项都超限（竖直角22"，测距13mm）
            - E01：精密测量，检核全部合格（竖直角8"，测距4mm）
            
            适用场景：
            - 学习三角高程测量的基本流程
            - 了解不同地形条件下的测量特点
            - 练习数据记录和管理操作
            - 测试统计分析功能
            - 演示数据导出功能
            - 学习测站检核的方法和标准
        """.trimIndent()
    }
}

