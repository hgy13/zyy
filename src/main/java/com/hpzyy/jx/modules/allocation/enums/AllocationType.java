package com.hpzyy.jx.modules.allocation.enums;



import lombok.Getter;

/**
 * 分配类型枚举
 */
@Getter
public enum AllocationType {

    // 基本绩效
    BASIC_PERFORMANCE("BASIC_PERFORMANCE", "基本绩效", "员工基本绩效工资"),
    POSITION_ALLOWANCE("POSITION_ALLOWANCE", "岗位津贴", "岗位特殊津贴"),
    TITLE_ALLOWANCE("TITLE_ALLOWANCE", "职称津贴", "职称特殊津贴"),
    SENIORITY_ALLOWANCE("SENIORITY_ALLOWANCE", "工龄津贴", "工龄补贴"),

    // 奖励绩效
    BONUS_PERFORMANCE("BONUS_PERFORMANCE", "奖励绩效", "超额完成奖励"),
    EXTRA_BONUS("EXTRA_BONUS", "额外奖励", "特殊贡献奖励"),
    QUARTERLY_BONUS("QUARTERLY_BONUS", "季度奖", "季度绩效奖金"),
    ANNUAL_BONUS("ANNUAL_BONUS", "年终奖", "年度绩效奖金"),
    SPECIAL_BONUS("SPECIAL_BONUS", "专项奖", "专项工作奖励"),

    // 临床业务
    OUTPATIENT_PERFORMANCE("OUTPATIENT_PERFORMANCE", "门诊绩效", "门诊业务绩效"),
    INPATIENT_PERFORMANCE("INPATIENT_PERFORMANCE", "住院绩效", "住院业务绩效"),
    SURGERY_PERFORMANCE("SURGERY_PERFORMANCE", "手术绩效", "手术治疗绩效"),
    EXAMINATION_PERFORMANCE("EXAMINATION_PERFORMANCE", "检查绩效", "检查检验绩效"),
    TREATMENT_PERFORMANCE("TREATMENT_PERFORMANCE", "治疗绩效", "治疗操作绩效"),

    // 管理绩效
    MANAGEMENT_PERFORMANCE("MANAGEMENT_PERFORMANCE", "管理绩效", "管理岗位绩效"),
    QUALITY_PERFORMANCE("QUALITY_PERFORMANCE", "质量绩效", "质量管理绩效"),
    TEACHING_PERFORMANCE("TEACHING_PERFORMANCE", "教学绩效", "教学带教绩效"),
    RESEARCH_PERFORMANCE("RESEARCH_PERFORMANCE", "科研绩效", "科研工作绩效"),

    // 扣款
    ATTENDANCE_DEDUCTION("ATTENDANCE_DEDUCTION", "考勤扣款", "考勤异常扣款"),
    QUALITY_DEDUCTION("QUALITY_DEDUCTION", "质量扣款", "质量缺陷扣款"),
    DISCIPLINE_DEDUCTION("DISCIPLINE_DEDUCTION", "纪律扣款", "违反纪律扣款"),
    MISTAKE_DEDUCTION("MISTAKE_DEDUCTION", "差错扣款", "工作差错扣款"),

    // 其他
    TEMPORARY_ALLOCATION("TEMPORARY_ALLOCATION", "临时分配", "临时性分配"),
    ADJUSTMENT_ALLOCATION("ADJUSTMENT_ALLOCATION", "调整分配", "后期调整分配"),
    CORRECTION_ALLOCATION("CORRECTION_ALLOCATION", "补发分配", "补发漏发分配"),
    SPECIAL_ALLOCATION("SPECIAL_ALLOCATION", "特殊分配", "特殊情况分配");

    private final String code;
    private final String name;
    private final String description;

    AllocationType(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }

    /**
     * 根据code获取枚举
     */
    public static AllocationType fromCode(String code) {
        for (AllocationType type : values()) {
            if (type.getCode().equals(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("无效的分配类型代码: " + code);
    }

    /**
     * 是否为奖励类型
     */
    public boolean isBonus() {
        return this.name().contains("BONUS") || this.name().contains("奖励");
    }

    /**
     * 是否为扣款类型
     */
    public boolean isDeduction() {
        return this.name().contains("DEDUCTION") || this.name().contains("扣款");
    }

    /**
     * 是否为临床业务类型
     */
    public boolean isClinical() {
        return this.name().contains("PERFORMANCE") &&
                (this.name().contains("OUTPATIENT") ||
                        this.name().contains("INPATIENT") ||
                        this.name().contains("SURGERY") ||
                        this.name().contains("EXAMINATION") ||
                        this.name().contains("TREATMENT"));
    }
}