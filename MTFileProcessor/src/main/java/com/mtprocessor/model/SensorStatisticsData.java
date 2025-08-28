package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

/**
 * 传感器统计数据模型
 * 对应安全监控系统的TJSJ文件（统计数据）
 * 包含模拟量测点5分钟内的最大值、最小值、平均值等统计信息
 */
public class SensorStatisticsData extends BaseDataModel {
    private String pointCode;
    private String sensorTypeName;
    private String installLocation;
    private String valueUnit;
    private String startTime;
    private String endTime;
    private String maxValue;
    private String maxValueTime;
    private String minValue;
    private String minValueTime;
    private String avgValue;
    private String measureTime;

    public SensorStatisticsData(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, pointCode, sensorTypeName, installLocation, valueUnit,
                startTime, endTime, maxValue, maxValueTime, minValue, minValueTime,
                avgValue, measureTime
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getPointCode() { return pointCode; }
    public void setPointCode(String pointCode) { this.pointCode = pointCode; }
    public String getSensorTypeName() { return sensorTypeName; }
    public void setSensorTypeName(String sensorTypeName) { this.sensorTypeName = sensorTypeName; }
    public String getInstallLocation() { return installLocation; }
    public void setInstallLocation(String installLocation) { this.installLocation = installLocation; }
    public String getValueUnit() { return valueUnit; }
    public void setValueUnit(String valueUnit) { this.valueUnit = valueUnit; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public String getMaxValue() { return maxValue; }
    public void setMaxValue(String maxValue) { this.maxValue = maxValue; }
    public String getMaxValueTime() { return maxValueTime; }
    public void setMaxValueTime(String maxValueTime) { this.maxValueTime = maxValueTime; }
    public String getMinValue() { return minValue; }
    public void setMinValue(String minValue) { this.minValue = minValue; }
    public String getMinValueTime() { return minValueTime; }
    public void setMinValueTime(String minValueTime) { this.minValueTime = minValueTime; }
    public String getAvgValue() { return avgValue; }
    public void setAvgValue(String avgValue) { this.avgValue = avgValue; }
    public String getMeasureTime() { return measureTime; }
    public void setMeasureTime(String measureTime) { this.measureTime = measureTime; }
}