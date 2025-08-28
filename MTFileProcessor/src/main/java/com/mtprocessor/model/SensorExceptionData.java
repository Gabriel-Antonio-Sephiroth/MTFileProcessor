package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

/**
 * 传感器异常数据模型
 * 对应安全监控系统的YCBJ文件（报警/异常记录）
 * 包含传感器监测的异常起始时间、极值、异常原因等信息
 */
public class SensorExceptionData extends BaseDataModel {
    private String pointCode;
    private String sensorTypeName;
    private String installLocation;
    private String valueUnit;
    private String exceptionType;
    private String exceptionStartTime;
    private String exceptionEndTime;
    private String maxValue;
    private String maxValueTime;
    private String minValue;
    private String minValueTime;
    private String avgValue;
    private String exceptionReason;
    private String handlingMeasures;
    private String inputTime;
    private String inputPerson;
    private String measureTime;

    public SensorExceptionData(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, pointCode, sensorTypeName, installLocation, valueUnit,
                exceptionType, exceptionStartTime, exceptionEndTime, maxValue, maxValueTime,
                minValue, minValueTime, avgValue, exceptionReason, handlingMeasures,
                inputTime, inputPerson, measureTime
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
    public String getExceptionType() { return exceptionType; }
    public void setExceptionType(String exceptionType) { this.exceptionType = exceptionType; }
    public String getExceptionStartTime() { return exceptionStartTime; }
    public void setExceptionStartTime(String exceptionStartTime) { this.exceptionStartTime = exceptionStartTime; }
    public String getExceptionEndTime() { return exceptionEndTime; }
    public void setExceptionEndTime(String exceptionEndTime) { this.exceptionEndTime = exceptionEndTime; }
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
    public String getExceptionReason() { return exceptionReason; }
    public void setExceptionReason(String exceptionReason) { this.exceptionReason = exceptionReason; }
    public String getHandlingMeasures() { return handlingMeasures; }
    public void setHandlingMeasures(String handlingMeasures) { this.handlingMeasures = handlingMeasures; }
    public String getInputTime() { return inputTime; }
    public void setInputTime(String inputTime) { this.inputTime = inputTime; }
    public String getInputPerson() { return inputPerson; }
    public void setInputPerson(String inputPerson) { this.inputPerson = inputPerson; }
    public String getMeasureTime() { return measureTime; }
    public void setMeasureTime(String measureTime) { this.measureTime = measureTime; }
}