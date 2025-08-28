package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

// 井下人员实时信息表
public class UndergroundPersonRealTimeInfo extends BaseDataModel {
    private String cardCode;
    private String name;
    private String inOutMineFlag;
    private String enterMineTime;
    private String exitMineTime;
    private String areaCode;
    private String enterAreaTime;
    private String stationCode;
    private String enterStationTime;
    private String shiftNumber;
    private String shiftType;
    private String distanceToStation;
    private String workStatus;
    private String isShiftLeader;
    private String isSpecialOperator;
    private String isApprovedPerson;

    public UndergroundPersonRealTimeInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, cardCode, name, inOutMineFlag, enterMineTime, exitMineTime,
                areaCode, enterAreaTime, stationCode, enterStationTime, shiftNumber, shiftType,
                distanceToStation, workStatus, isShiftLeader, isSpecialOperator, isApprovedPerson
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getCardCode() { return cardCode; }
    public void setCardCode(String cardCode) { this.cardCode = cardCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getInOutMineFlag() { return inOutMineFlag; }
    public void setInOutMineFlag(String inOutMineFlag) { this.inOutMineFlag = inOutMineFlag; }
    public String getEnterMineTime() { return enterMineTime; }
    public void setEnterMineTime(String enterMineTime) { this.enterMineTime = enterMineTime; }
    public String getExitMineTime() { return exitMineTime; }
    public void setExitMineTime(String exitMineTime) { this.exitMineTime = exitMineTime; }
    public String getAreaCode() { return areaCode; }
    public void setAreaCode(String areaCode) { this.areaCode = areaCode; }
    public String getEnterAreaTime() { return enterAreaTime; }
    public void setEnterAreaTime(String enterAreaTime) { this.enterAreaTime = enterAreaTime; }
    public String getStationCode() { return stationCode; }
    public void setStationCode(String stationCode) { this.stationCode = stationCode; }
    public String getEnterStationTime() { return enterStationTime; }
    public void setEnterStationTime(String enterStationTime) { this.enterStationTime = enterStationTime; }
    public String getShiftNumber() { return shiftNumber; }
    public void setShiftNumber(String shiftNumber) { this.shiftNumber = shiftNumber; }
    public String getShiftType() { return shiftType; }
    public void setShiftType(String shiftType) { this.shiftType = shiftType; }
    public String getDistanceToStation() { return distanceToStation; }
    public void setDistanceToStation(String distanceToStation) { this.distanceToStation = distanceToStation; }
    public String getWorkStatus() { return workStatus; }
    public void setWorkStatus(String workStatus) { this.workStatus = workStatus; }
    public String getIsShiftLeader() { return isShiftLeader; }
    public void setIsShiftLeader(String isShiftLeader) { this.isShiftLeader = isShiftLeader; }
    public String getIsSpecialOperator() { return isSpecialOperator; }
    public void setIsSpecialOperator(String isSpecialOperator) { this.isSpecialOperator = isSpecialOperator; }
    public String getIsApprovedPerson() { return isApprovedPerson; }
    public void setIsApprovedPerson(String isApprovedPerson) { this.isApprovedPerson = isApprovedPerson; }
}