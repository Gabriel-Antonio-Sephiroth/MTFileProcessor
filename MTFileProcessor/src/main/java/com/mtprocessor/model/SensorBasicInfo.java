package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

/**
 * 传感器基础信息数据模型
 * 对应安全监控系统的CDDY文件（测点定义）
 * 包含传感器的编码、位置、量程、报警阈值等属性信息
 */
public class SensorBasicInfo extends BaseDataModel {
    private String pointCode;
    private String systemCode;
    private String stationCode;
    private String sensorType;
    private String valueType;
    private String valueUnit;
    private String highRange;
    private String lowRange;
    private String upperAlarmThreshold;
    private String upperAlarmResetThreshold;
    private String lowerAlarmThreshold;
    private String lowerAlarmResetThreshold;
    private String upperPowerOffThreshold;
    private String upperPowerOnThreshold;
    private String lowerPowerOffThreshold;
    private String lowerPowerOnThreshold;
    private String onDescription;
    private String offDescription;
    private String installLocation;
    private String positionX;
    private String positionY;
    private String positionZ;
    private String sensorRelation;
    private String defineTime;

    public SensorBasicInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, pointCode, systemCode, stationCode, sensorType, valueType,
                valueUnit, highRange, lowRange, upperAlarmThreshold, upperAlarmResetThreshold,
                lowerAlarmThreshold, lowerAlarmResetThreshold, upperPowerOffThreshold,
                upperPowerOnThreshold, lowerPowerOffThreshold, lowerPowerOnThreshold,
                onDescription, offDescription, installLocation, positionX, positionY,
                positionZ, sensorRelation, defineTime
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getPointCode() { return pointCode; }
    public void setPointCode(String pointCode) { this.pointCode = pointCode; }
    public String getSystemCode() { return systemCode; }
    public void setSystemCode(String systemCode) { this.systemCode = systemCode; }
    public String getStationCode() { return stationCode; }
    public void setStationCode(String stationCode) { this.stationCode = stationCode; }
    public String getSensorType() { return sensorType; }
    public void setSensorType(String sensorType) { this.sensorType = sensorType; }
    public String getValueType() { return valueType; }
    public void setValueType(String valueType) { this.valueType = valueType; }
    public String getValueUnit() { return valueUnit; }
    public void setValueUnit(String valueUnit) { this.valueUnit = valueUnit; }
    public String getHighRange() { return highRange; }
    public void setHighRange(String highRange) { this.highRange = highRange; }
    public String getLowRange() { return lowRange; }
    public void setLowRange(String lowRange) { this.lowRange = lowRange; }
    public String getUpperAlarmThreshold() { return upperAlarmThreshold; }
    public void setUpperAlarmThreshold(String upperAlarmThreshold) { this.upperAlarmThreshold = upperAlarmThreshold; }
    public String getUpperAlarmResetThreshold() { return upperAlarmResetThreshold; }
    public void setUpperAlarmResetThreshold(String upperAlarmResetThreshold) { this.upperAlarmResetThreshold = upperAlarmResetThreshold; }
    public String getLowerAlarmThreshold() { return lowerAlarmThreshold; }
    public void setLowerAlarmThreshold(String lowerAlarmThreshold) { this.lowerAlarmThreshold = lowerAlarmThreshold; }
    public String getLowerAlarmResetThreshold() { return lowerAlarmResetThreshold; }
    public void setLowerAlarmResetThreshold(String lowerAlarmResetThreshold) { this.lowerAlarmResetThreshold = lowerAlarmResetThreshold; }
    public String getUpperPowerOffThreshold() { return upperPowerOffThreshold; }
    public void setUpperPowerOffThreshold(String upperPowerOffThreshold) { this.upperPowerOffThreshold = upperPowerOffThreshold; }
    public String getUpperPowerOnThreshold() { return upperPowerOnThreshold; }
    public void setUpperPowerOnThreshold(String upperPowerOnThreshold) { this.upperPowerOnThreshold = upperPowerOnThreshold; }
    public String getLowerPowerOffThreshold() { return lowerPowerOffThreshold; }
    public void setLowerPowerOffThreshold(String lowerPowerOffThreshold) { this.lowerPowerOffThreshold = lowerPowerOffThreshold; }
    public String getLowerPowerOnThreshold() { return lowerPowerOnThreshold; }
    public void setLowerPowerOnThreshold(String lowerPowerOnThreshold) { this.lowerPowerOnThreshold = lowerPowerOnThreshold; }
    public String getOnDescription() { return onDescription; }
    public void setOnDescription(String onDescription) { this.onDescription = onDescription; }
    public String getOffDescription() { return offDescription; }
    public void setOffDescription(String offDescription) { this.offDescription = offDescription; }
    public String getInstallLocation() { return installLocation; }
    public void setInstallLocation(String installLocation) { this.installLocation = installLocation; }
    public String getPositionX() { return positionX; }
    public void setPositionX(String positionX) { this.positionX = positionX; }
    public String getPositionY() { return positionY; }
    public void setPositionY(String positionY) { this.positionY = positionY; }
    public String getPositionZ() { return positionZ; }
    public void setPositionZ(String positionZ) { this.positionZ = positionZ; }
    public String getSensorRelation() { return sensorRelation; }
    public void setSensorRelation(String sensorRelation) { this.sensorRelation = sensorRelation; }
    public String getDefineTime() { return defineTime; }
    public void setDefineTime(String defineTime) { this.defineTime = defineTime; }
}