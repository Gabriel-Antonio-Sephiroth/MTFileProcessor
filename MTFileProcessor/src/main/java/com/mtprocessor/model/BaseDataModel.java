package com.mtprocessor.model;

/**
 * 基础数据模型抽象类
 * 所有数据模型的基类，包含煤矿编码和数据时间等公共字段
 */
public abstract class BaseDataModel {
    protected String mineCode;
    protected String dataTime;

    public BaseDataModel(String mineCode, String dataTime) {
        this.mineCode = mineCode;
        this.dataTime = dataTime;
    }

    public abstract String toDataString();

    // Getters and Setters
    public String getMineCode() { return mineCode; }
    public void setMineCode(String mineCode) { this.mineCode = mineCode; }
    public String getDataTime() { return dataTime; }
    public void setDataTime(String dataTime) { this.dataTime = dataTime; }
}