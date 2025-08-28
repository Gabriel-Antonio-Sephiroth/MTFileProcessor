package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

// 交接班基本信息表
public class ShiftChangeInfo extends BaseDataModel {
    private String shiftNumber;
    private String shiftStartTime;
    private String shiftEndTime;

    public ShiftChangeInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, shiftNumber, shiftStartTime, shiftEndTime
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getShiftNumber() { return shiftNumber; }
    public void setShiftNumber(String shiftNumber) { this.shiftNumber = shiftNumber; }
    public String getShiftStartTime() { return shiftStartTime; }
    public void setShiftStartTime(String shiftStartTime) { this.shiftStartTime = shiftStartTime; }
    public String getShiftEndTime() { return shiftEndTime; }
    public void setShiftEndTime(String shiftEndTime) { this.shiftEndTime = shiftEndTime; }
}