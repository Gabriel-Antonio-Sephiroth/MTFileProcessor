package com.mtprocessor.model;

import com.mtprocessor.util.Constants;

// 人员基本信息表
public class PersonBasicInfo extends BaseDataModel {
    private String cardCode;
    private String name;
    private String idNumber;
    private String jobTypeCode;
    private String positionCode;
    private String department;
    private String birthDate;
    private String education;
    private String isShiftLeader;
    private String isSpecialOperator;
    private String phoneNumber;
    private String qualificationCertNo;
    private String qualificationType;
    private String jobCategory;
    private String operationItem;
    private String certStartDate;
    private String certEndDate;

    public PersonBasicInfo(String mineCode, String dataTime) {
        super(mineCode, dataTime);
    }

    @Override
    public String toDataString() {
        return String.join(Constants.FIELD_SEPARATOR,
                mineCode, dataTime, cardCode, name, idNumber, jobTypeCode, positionCode,
                department, birthDate, education, isShiftLeader, isSpecialOperator, phoneNumber,
                qualificationCertNo, qualificationType, jobCategory, operationItem,
                certStartDate, certEndDate
        ) + Constants.LINE_END_MARKER;
    }

    // Getters and Setters
    public String getCardCode() { return cardCode; }
    public void setCardCode(String cardCode) { this.cardCode = cardCode; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }
    public String getJobTypeCode() { return jobTypeCode; }
    public void setJobTypeCode(String jobTypeCode) { this.jobTypeCode = jobTypeCode; }
    public String getPositionCode() { return positionCode; }
    public void setPositionCode(String positionCode) { this.positionCode = positionCode; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
    public String getIsShiftLeader() { return isShiftLeader; }
    public void setIsShiftLeader(String isShiftLeader) { this.isShiftLeader = isShiftLeader; }
    public String getIsSpecialOperator() { return isSpecialOperator; }
    public void setIsSpecialOperator(String isSpecialOperator) { this.isSpecialOperator = isSpecialOperator; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getQualificationCertNo() { return qualificationCertNo; }
    public void setQualificationCertNo(String qualificationCertNo) { this.qualificationCertNo = qualificationCertNo; }
    public String getQualificationType() { return qualificationType; }
    public void setQualificationType(String qualificationType) { this.qualificationType = qualificationType; }
    public String getJobCategory() { return jobCategory; }
    public void setJobCategory(String jobCategory) { this.jobCategory = jobCategory; }
    public String getOperationItem() { return operationItem; }
    public void setOperationItem(String operationItem) { this.operationItem = operationItem; }
    public String getCertStartDate() { return certStartDate; }
    public void setCertStartDate(String certStartDate) { this.certStartDate = certStartDate; }
    public String getCertEndDate() { return certEndDate; }
    public void setCertEndDate(String certEndDate) { this.certEndDate = certEndDate; }
}