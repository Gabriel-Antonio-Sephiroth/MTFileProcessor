package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

/**
 * 传感器实时数据模型
 * 对应安全监控系统的CDSS文件（测点实时数据）
 * 包含传感器实时监测数据值、状态及时间等信息
 */
public class SensorRealTimeData extends BaseDataModel {
    private String pointCode;
    private String sensorTypeName;
    private String installLocation;
    private String pointValue;
    private String valueUnit;
    private String pointStatus;
    private String measureTime;

    public SensorRealTimeData(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, pointCode, sensorTypeName, installLocation,
                pointValue, valueUnit, pointStatus, measureTime
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getPointCode() { return pointCode; }
    public void setPointCode(String pointCode) { this.pointCode = pointCode; }
    public String getSensorTypeName() { return sensorTypeName; }
    public void setSensorTypeName(String sensorTypeName) { this.sensorTypeName = sensorTypeName; }
    public String getInstallLocation() { return installLocation; }
    public void setInstallLocation(String installLocation) { this.installLocation = installLocation; }
    public String getPointValue() { return pointValue; }
    public void setPointValue(String pointValue) { this.pointValue = pointValue; }
    public String getValueUnit() { return valueUnit; }
    public void setValueUnit(String valueUnit) { this.valueUnit = valueUnit; }
    public String getPointStatus() { return pointStatus; }
    public void setPointStatus(String pointStatus) { this.pointStatus = pointStatus; }
    public String getMeasureTime() { return measureTime; }
    public void setMeasureTime(String measureTime) { this.measureTime = measureTime; }
}