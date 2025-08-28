package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

// 超员报警信息表
public class OvercrowdingAlarmInfo extends BaseDataModel {
    private String alarmType;
    private String approvedNumber;
    private String currentTotalNumber;
    private String areaTypeCode;
    private String areaLocationDesc;
    private String alarmStartTime;
    private String alarmEndTime;
    private String areaPersonSet;

    public OvercrowdingAlarmInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, alarmType, approvedNumber, currentTotalNumber, areaTypeCode,
                areaLocationDesc, alarmStartTime, alarmEndTime, areaPersonSet
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getAlarmType() { return alarmType; }
    public void setAlarmType(String alarmType) { this.alarmType = alarmType; }
    public String getApprovedNumber() { return approvedNumber; }
    public void setApprovedNumber(String approvedNumber) { this.approvedNumber = approvedNumber; }
    public String getCurrentTotalNumber() { return currentTotalNumber; }
    public void setCurrentTotalNumber(String currentTotalNumber) { this.currentTotalNumber = currentTotalNumber; }
    public String getAreaTypeCode() { return areaTypeCode; }
    public void setAreaTypeCode(String areaTypeCode) { this.areaTypeCode = areaTypeCode; }
    public String getAreaLocationDesc() { return areaLocationDesc; }
    public void setAreaLocationDesc(String areaLocationDesc) { this.areaLocationDesc = areaLocationDesc; }
    public String getAlarmStartTime() { return alarmStartTime; }
    public void setAlarmStartTime(String alarmStartTime) { this.alarmStartTime = alarmStartTime; }
    public String getAlarmEndTime() { return alarmEndTime; }
    public void setAlarmEndTime(String alarmEndTime) { this.alarmEndTime = alarmEndTime; }
    public String getAreaPersonSet() { return areaPersonSet; }
    public void setAreaPersonSet(String areaPersonSet) { this.areaPersonSet = areaPersonSet; }
}