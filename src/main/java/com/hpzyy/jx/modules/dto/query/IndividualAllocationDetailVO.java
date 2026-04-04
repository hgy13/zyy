package com.hpzyy.jx.modules.dto.query;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 个人分配明细视图对象
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IndividualAllocationDetailVO {

    // 基础信息
    private Integer allocationId;
    private String allocationNo;
    private String allocationBatchNo;

    // 员工信息
    private Integer employeeId;
    private String employeeName;
    private String employeeNumber;
    private String jobTitle;
    private String employeeType;

    // 科室信息
    private Integer accountingDeptId;
    private String deptName;
    private String deptType;
    private String deptCode;

    // 周期信息
    private Integer periodYear;
    private Integer periodMonth;
    private String periodName;
    private LocalDate periodStart;
    private LocalDate periodEnd;

    // 金额信息
    private BigDecimal amount;                    // 分配金额
    private BigDecimal baseAmount;                // 基本金额
    private BigDecimal bonusAmount;               // 奖励金额
    private BigDecimal deductionAmount;           // 扣款金额
    private BigDecimal taxAmount;                 // 个税金额
    private BigDecimal netAmount;                 // 实发金额

    // 类型构成
    private String allocationType;                // 分配类型
    private String performanceComponent;          // 绩效构成
    private String itemCategory;                  // 项目类别
    private String dataSource;                    // 数据来源

    // 计算信息
    private String calculationFormula;            // 计算公式
    private String calculationParams;             // 计算参数
    private BigDecimal performanceScore;          // 绩效得分
    private BigDecimal kpiScore;                  // KPI得分
    private BigDecimal attendanceScore;           // 考勤得分
    private BigDecimal qualityScore;              // 质量得分
    private BigDecimal totalScore;                // 总得分

    // 状态信息
    private String approvalStatus;                // 审核状态
    private String allocationStatus;              // 分配状态
    private Boolean isEffective;                  // 是否生效
    private Boolean isPublished;                  // 是否已发布
    private Boolean isLocked;                     // 是否锁定

    // 时间信息
    private LocalDate allocationDate;             // 分配日期
    private LocalDateTime submitTime;             // 提交时间
    private LocalDateTime approvalTime;           // 审核时间
    private LocalDateTime publishTime;            // 发布时间

    // 操作信息
    private String submitterName;                 // 提交人
    private String approverName;                  // 审核人
    private String publisherName;                 // 发布人
    private String approvalComment;               // 审核意见

    // 关联信息
    private String relatedDocuments;              // 关联单据
    private String attachmentFiles;               // 附件文件
    private String remark;                        // 备注

    // 对比信息
    private BigDecimal vsLastPeriod;              // 与上期对比
    private BigDecimal vsPlan;                    // 与计划对比
    private BigDecimal vsAvg;                     // 与平均对比
    private String performanceTrend;              // 绩效趋势

    // 扩展字段
    private String customField1;
    private String customField2;
    private String customField3;
    private BigDecimal customAmount1;
    private BigDecimal customAmount2;
}