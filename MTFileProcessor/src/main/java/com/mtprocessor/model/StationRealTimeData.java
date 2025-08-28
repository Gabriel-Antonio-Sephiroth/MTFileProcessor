package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

/**
 * 分站实时数据模型
 * 对应安全监控系统的FZSS文件（分站实时数据）
 * 包含分站的运行状态、供电状态等信息
 */
public class StationRealTimeData extends BaseDataModel {
    private String stationCode;
    private String runStatus;
    private String powerStatus;
    private String measureTime;

    public StationRealTimeData(String mineCode, String dataTime) {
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