package com.test1;

public class CustomComplianceRuleDefinition {
	private long ruleId;
	private String ruleCode;
	private String ruleName;
	private String ruleDescription;
	private String ruleCategory;
	private String complianceFramework;
	private String applicableEntityType;
	private String ruleExpression;
	private String severityLevel;
	private String riskRating;
	private String notificationRequired;
	private String effectiveFromDate;
	private String effectiveToDate;
	private String createdBy;
	private String createdDate;
	private String status;

	public CustomComplianceRuleDefinition() {

	}

	public CustomComplianceRuleDefinition(long ruleId, String ruleCode, String ruleName, String ruleDescription,
			String ruleCategory, String complianceFramework, String applicableEntityType, String ruleExpression,
			String severityLevel, String riskRating, String notificationRequired, String effectiveFromDate,
			String effectiveToDate, String createdBy, String createdDate, String status) {
		super();
		this.ruleId = ruleId;
		this.ruleCode = ruleCode;
		this.ruleName = ruleName;
		this.ruleDescription = ruleDescription;
		this.ruleCategory = ruleCategory;
		this.complianceFramework = complianceFramework;
		this.applicableEntityType = applicableEntityType;
		this.ruleExpression = ruleExpression;
		this.severityLevel = severityLevel;
		this.riskRating = riskRating;
		this.notificationRequired = notificationRequired;
		this.effectiveFromDate = effectiveFromDate;
		this.effectiveToDate = effectiveToDate;
		this.createdBy = createdBy;
		this.createdDate = createdDate;
		this.status = status;
	}

	public long getRuleId() {
		return ruleId;
	}

	public void setRuleId(long ruleId) {
		this.ruleId = ruleId;
	}

	public String getRuleCode() {
		return ruleCode;
	}

	public void setRuleCode(String ruleCode) {
		this.ruleCode = ruleCode;
	}

	public String getRuleName() {
		return ruleName;
	}

	public void setRuleName(String ruleName) {
		this.ruleName = ruleName;
	}

	public String getRuleDescription() {
		return ruleDescription;
	}

	public void setRuleDescription(String ruleDescription) {
		this.ruleDescription = ruleDescription;
	}

	public String getRuleCategory() {
		return ruleCategory;
	}

	public void setRuleCategory(String ruleCategory) {
		this.ruleCategory = ruleCategory;
	}

	public String getComplianceFramework() {
		return complianceFramework;
	}

	public void setComplianceFramework(String complianceFramework) {
		this.complianceFramework = complianceFramework;
	}

	public String getApplicableEntityType() {
		return applicableEntityType;
	}

	public void setApplicableEntityType(String applicableEntityType) {
		this.applicableEntityType = applicableEntityType;
	}

	public String getRuleExpression() {
		return ruleExpression;
	}

	public void setRuleExpression(String ruleExpression) {
		this.ruleExpression = ruleExpression;
	}

	public String getSeverityLevel() {
		return severityLevel;
	}

	public void setSeverityLevel(String severityLevel) {
		this.severityLevel = severityLevel;
	}

	public String getRiskRating() {
		return riskRating;
	}

	public void setRiskRating(String riskRating) {
		this.riskRating = riskRating;
	}

	public String getNotificationRequired() {
		return notificationRequired;
	}

	public void setNotificationRequired(String notificationRequired) {
		this.notificationRequired = notificationRequired;
	}

	public String getEffectiveFromDate() {
		return effectiveFromDate;
	}

	public void setEffectiveFromDate(String effectiveFromDate) {
		this.effectiveFromDate = effectiveFromDate;
	}

	public String getEffectiveToDate() {
		return effectiveToDate;
	}

	public void setEffectiveToDate(String effectiveToDate) {
		this.effectiveToDate = effectiveToDate;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
