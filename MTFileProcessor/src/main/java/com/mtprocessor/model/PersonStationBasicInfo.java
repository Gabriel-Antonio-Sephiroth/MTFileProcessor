package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

// 分站基本信息表
public class PersonStationBasicInfo extends BaseDataModel {
    private String stationCode;
    private String areaTypeCode;
    private String positionX;
    private String positionY;
    private String positionZ;
    private String stationLocationDesc;

    public PersonStationBasicInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, stationCode, areaTypeCode,
                positionX, positionY, positionZ, stationLocationDesc
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getStationCode() { return stationCode; }
    public void setStationCode(String stationCode) { this.stationCode = stationCode; }
    public String getAreaTypeCode() { return areaTypeCode; }
    public void setAreaTypeCode(String areaTypeCode) { this.areaTypeCode = areaTypeCode; }
    public String getPositionX() { return positionX; }
    public void setPositionX(String positionX) { this.positionX = positionX; }
    public String getPositionY() { return positionY; }
    public void setPositionY(String positionY) { this.positionY = positionY; }
    public String getPositionZ() { return positionZ; }
    public void setPositionZ(String positionZ) { this.positionZ = positionZ; }
    public String getStationLocationDesc() { return stationLocationDesc; }
    public void setStationLocationDesc(String stationLocationDesc) { this.stationLocationDesc = stationLocationDesc; }
}