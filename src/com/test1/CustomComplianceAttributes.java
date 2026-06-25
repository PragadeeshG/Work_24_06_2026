package com.test1;

public class CustomComplianceAttributes {
	private long attributeId;
	private String attributeCode;
	private String attributeName;
	private String attributeDescription;
	private String attributeCategory;
	private String attributeDataType;
	private long attributeLength;
	private String defaultValue;
	private String validationPattern;
	private String complianceFramework;
	private String createdBy;
	private String createdDate;

	public CustomComplianceAttributes() {

	}

	public CustomComplianceAttributes(long attributeId, String attributeCode, String attributeName,
			String attributeDescription, String attributeCategory, String attributeDataType, long attributeLength,
			String defaultValue, String validationPattern, String complianceFramework, String createdBy,
			String createdDate) {
		super();
		this.attributeId = attributeId;
		this.attributeCode = attributeCode;
		this.attributeName = attributeName;
		this.attributeDescription = attributeDescription;
		this.attributeCategory = attributeCategory;
		this.attributeDataType = attributeDataType;
		this.attributeLength = attributeLength;
		this.defaultValue = defaultValue;
		this.validationPattern = validationPattern;
		this.complianceFramework = complianceFramework;
		this.createdBy = createdBy;
		this.createdDate = createdDate;
	}

	public long getAttributeId() {
		return attributeId;
	}

	public void setAttributeId(long attributeId) {
		this.attributeId = attributeId;
	}

	public String getAttributeCode() {
		return attributeCode;
	}

	public void setAttributeCode(String attributeCode) {
		this.attributeCode = attributeCode;
	}

	public String getAttributeName() {
		return attributeName;
	}

	public void setAttributeName(String attributeName) {
		this.attributeName = attributeName;
	}

	public String getAttributeDescription() {
		return attributeDescription;
	}

	public void setAttributeDescription(String attributeDescription) {
		this.attributeDescription = attributeDescription;
	}

	public String getAttributeCategory() {
		return attributeCategory;
	}

	public void setAttributeCategory(String attributeCategory) {
		this.attributeCategory = attributeCategory;
	}

	public String getAttributeDataType() {
		return attributeDataType;
	}

	public void setAttributeDataType(String attributeDataType) {
		this.attributeDataType = attributeDataType;
	}

	public long getAttributeLength() {
		return attributeLength;
	}

	public void setAttributeLength(long attributeLength) {
		this.attributeLength = attributeLength;
	}

	public String getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(String defaultValue) {
		this.defaultValue = defaultValue;
	}

	public String getValidationPattern() {
		return validationPattern;
	}

	public void setValidationPattern(String validationPattern) {
		this.validationPattern = validationPattern;
	}

	public String getComplianceFramework() {
		return complianceFramework;
	}

	public void setComplianceFramework(String complianceFramework) {
		this.complianceFramework = complianceFramework;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}

}
