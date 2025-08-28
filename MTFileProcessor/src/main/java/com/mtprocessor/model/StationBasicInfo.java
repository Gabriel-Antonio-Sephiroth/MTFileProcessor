package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

/**
 * 分站基础信息数据模型
 * 对应安全监控系统的FZDY文件（分站定义）
 * 包含分站的编码、安装位置、坐标等信息
 */
public class StationBasicInfo extends BaseDataModel {
    private String stationCode;
    private String installLocation;
    private String positionX;
    private String positionY;
    private String positionZ;

    public StationBasicInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, stationCode, installLocation, positionX, positionY, positionZ
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getStationCode() { return stationCode; }
    public void setStationCode(String stationCode) { this.stationCode = stationCode; }
    public String getInstallLocation() { return installLocation; }
    public void setInstallLocation(String installLocation) { this.installLocation = installLocation; }
    public String getPositionX() { return positionX; }
    public void setPositionX(String positionX) { this.positionX = positionX; }
    public String getPositionY() { return positionY; }
    public void setPositionY(String positionY) { this.positionY = positionY; }
    public String getPositionZ() { return positionZ; }
    public void setPositionZ(String positionZ) { this.positionZ = positionZ; }
}