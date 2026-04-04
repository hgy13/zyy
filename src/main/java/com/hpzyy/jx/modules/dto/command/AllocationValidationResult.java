package com.hpzyy.jx.modules.dto.command;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * 分配验证结果
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocationValidationResult {

    private boolean isValid;
    private String validationCode;
    private String validationMessage;

    // 详细验证结果
    private List<ValidationDetail> details;

    // 金额验证
    private AmountValidation amountValidation;

    // 规则验证
    private RuleValidation ruleValidation;

    // 数据验证
    private DataValidation dataValidation;

    // 建议
    private List<String> suggestions;
    private List<String> warnings;
    private List<String> errors;

    /**
     * 验证详情
     */
    @Data
    @Builder
    public static class ValidationDetail {
        private String fieldName;
        private String fieldLabel;
        private Object fieldValue;
        private String validationRule;
        private boolean passed;
        private String message;
        private String severity; // INFO/WARNING/ERROR
    }

    /**
     * 金额验证
     */
    @Data
    @Builder
    public static class AmountValidation {
        private boolean totalAmountValid;
        private boolean poolAmountValid;
        private boolean perPersonAmountValid;
        private boolean leaderQuotaValid;

        private Double totalAllocationAmount;
        private Double poolAvailableAmount;
        private Double leaderQuotaAmount;
        private Double perPersonMinAmount;
        private Double perPersonMaxAmount;

        private String amountValidationMessage;
    }

    /**
     * 规则验证
     */
    @Data
    @Builder
    public static class RuleValidation {
        private boolean allocationRuleValid;
        private boolean approvalRuleValid;
        private boolean calculationRuleValid;
        private boolean distributionRuleValid;

        private String ruleName;
        private String ruleDescription;
        private String ruleVersion;
        private String ruleEffectiveDate;

        private List<RuleViolation> ruleViolations;
    }

    /**
     * 数据验证
     */
    @Data
    @Builder
    public static class DataValidation {
        private boolean employeeDataValid;
        private boolean deptDataValid;
        private boolean periodDataValid;
        private boolean performanceDataValid;

        private List<DataIssue> dataIssues;
        private Integer invalidRecordCount;
        private Integer missingDataCount;
        private Integer inconsistentDataCount;
    }

    /**
     * 规则违反详情
     */
    @Data
    @Builder
    public static class RuleViolation {
        private String ruleCode;
        private String ruleName;
        private String violationType;
        private String violationDescription;
        private String violationField;
        private Object violationValue;
        private Object expectedValue;
        private String suggestion;
    }

    /**
     * 数据问题
     */
    @Data
    @Builder
    public static class DataIssue {
        private String issueType;
        private String issueDescription;
        private String affectedField;
        private String affectedRecord;
        private String severity;
        private String solution;
    }
}