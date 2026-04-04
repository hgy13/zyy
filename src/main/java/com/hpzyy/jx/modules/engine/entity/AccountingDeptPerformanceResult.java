package com.hpzyy.jx.modules.engine.entity;

import com.hpzyy.jx.entity.AccountingDept;
import com.hpzyy.jx.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@Entity
@Table(name = "accounting_dept_performance_result")
public class AccountingDeptPerformanceResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "result_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "accounting_dept_id", nullable = false)
    private AccountingDept accountingDept;

    @NotNull
    @Column(name = "assessment_year", nullable = false)
    private Integer assessmentYear;

    @NotNull
    @Column(name = "assessment_month", nullable = false)
    private Integer assessmentMonth;

    @Column(name = "total_score", precision = 10, scale = 2)
    private BigDecimal totalScore;

    @Column(name = "total_performance_amount", precision = 15, scale = 2)
    private BigDecimal totalPerformanceAmount;

    @Column(name = "dept_total_income", precision = 15, scale = 2)
    private BigDecimal deptTotalIncome;

    @Column(name = "dept_total_expense", precision = 15, scale = 2)
    private BigDecimal deptTotalExpense;

    @Column(name = "dept_profit", precision = 15, scale = 2)
    private BigDecimal deptProfit;

    @Column(name = "amount_by_coefficient", precision = 15, scale = 2)
    private BigDecimal amountByCoefficient;

    @ColumnDefault("0.00")
    @Column(name = "deduction_amount", precision = 15, scale = 2)
    private BigDecimal deductionAmount;

    @ColumnDefault("0.00")
    @Column(name = "special_subsidy_amount", precision = 15, scale = 2)
    private BigDecimal specialSubsidyAmount;

    @Column(name = "doctor_group_pool_amount", precision = 15, scale = 2)
    private BigDecimal doctorGroupPoolAmount;

    @Column(name = "nurse_group_pool_amount", precision = 15, scale = 2)
    private BigDecimal nurseGroupPoolAmount;

    @ColumnDefault("0.00")
    @Column(name = "doctor_group_allocated_amount", precision = 15, scale = 2)
    private BigDecimal doctorGroupAllocatedAmount;

    @ColumnDefault("0.00")
    @Column(name = "nurse_group_allocated_amount", precision = 15, scale = 2)
    private BigDecimal nurseGroupAllocatedAmount;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "accounting_parameter_snapshot")
    private Map<String, Object> accountingParameterSnapshot;

    @ColumnDefault("'草稿'")
    @Lob
    @Column(name = "accounting_status")
    private String accountingStatus;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "accounting_user")
    private User accountingUser;

    @Column(name = "accounting_time")
    private Instant accountingTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "publisher")
    private User publisher;

    @Column(name = "publish_time")
    private Instant publishTime;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @Lob
    @Column(name = "remark")
    private String remark;


}