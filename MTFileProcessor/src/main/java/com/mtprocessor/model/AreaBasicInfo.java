package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

// 区域基本信息表
public class AreaBasicInfo extends BaseDataModel {
    private String areaTypeCode;
    private String areaCode;
    private String productionPeriodCapacity;
    private String maintenancePeriodCapacity;
    private String areaLocationDesc;

    public AreaBasicInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, areaTypeCode, areaCode,
                productionPeriodCapacity, maintenancePeriodCapacity, areaLocationDesc
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getAreaTypeCode() { return areaTypeCode; }
    public void setAreaTypeCode(String areaTypeCode) { this.areaTypeCode = areaTypeCode; }
    public String getAreaCode() { return areaCode; }
    public void setAreaCode(String areaCode) { this.areaCode = areaCode; }
    public String getProductionPeriodCapacity() { return productionPeriodCapacity; }
    public void setProductionPeriodCapacity(String productionPeriodCapacity) { this.productionPeriodCapacity = productionPeriodCapacity; }
    public String getMaintenancePeriodCapacity() { return maintenancePeriodCapacity; }
    public void setMaintenancePeriodCapacity(String maintenancePeriodCapacity) { this.maintenancePeriodCapacity = maintenancePeriodCapacity; }
    public String getAreaLocationDesc() { return areaLocationDesc; }
    public void setAreaLocationDesc(String areaLocationDesc) { this.areaLocationDesc = areaLocationDesc; }
}