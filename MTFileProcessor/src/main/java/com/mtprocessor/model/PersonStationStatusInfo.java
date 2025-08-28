package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

// 分站运行状态信息表
public class PersonStationStatusInfo extends BaseDataModel {
    private String stationCode;
    private String runStatus;
    private String powerStatus;
    private String measureTime;

    public PersonStationStatusInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, stationCode, runStatus, powerStatus, measureTime
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getStationCode() { return stationCode; }
    public void setStationCode(String stationCode) { this.stationCode = stationCode; }
    public String getRunStatus() { return runStatus; }
    public void setRunStatus(String runStatus) { this.runStatus = runStatus; }
    public String getPowerStatus() { return powerStatus; }
    public void setPowerStatus(String powerStatus) { this.powerStatus = powerStatus; }
    public String getMeasureTime() { return measureTime; }
    public void setMeasureTime(String measureTime) { this.measureTime = measureTime; }
}