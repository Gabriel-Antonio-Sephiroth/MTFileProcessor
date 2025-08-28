package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

// 超时报警信息表
public class TimeoutAlarmInfo extends BaseDataModel {
    private String cardCode;
    private String name;
    private String enterMineTime;
    private String alarmStartTime;
    private String alarmEndTime;
    private String areaTypeCode;
    private String enterAreaTime;
    private String stationCode;
    private String enterStationTime;

    public TimeoutAlarmInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, cardCode, name, enterMineTime, alarmStartTime, alarmEndTime,
                areaTypeCode, enterAreaTime, stationCode, enterStationTime
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getCardCode() { return cardCode; }
    public void setCardCode(String cardCode) { this.cardCode = cardCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEnterMineTime() { return enterMineTime; }
    public void setEnterMineTime(String enterMineTime) { this.enterMineTime = enterMineTime; }
    public String getAlarmStartTime() { return alarmStartTime; }
    public void setAlarmStartTime(String alarmStartTime) { this.alarmStartTime = alarmStartTime; }
    public String getAlarmEndTime() { return alarmEndTime; }
    public void setAlarmEndTime(String alarmEndTime) { this.alarmEndTime = alarmEndTime; }
    public String getAreaTypeCode() { return areaTypeCode; }
    public void setAreaTypeCode(String areaTypeCode) { this.areaTypeCode = areaTypeCode; }
    public String getEnterAreaTime() { return enterAreaTime; }
    public void setEnterAreaTime(String enterAreaTime) { this.enterAreaTime = enterAreaTime; }
    public String getStationCode() { return stationCode; }
    public void setStationCode(String stationCode) { this.stationCode = stationCode; }
    public String getEnterStationTime() { return enterStationTime; }
    public void setEnterStationTime(String enterStationTime) { this.enterStationTime = enterStationTime; }
}