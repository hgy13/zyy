package com.hpzyy.jx.modules.allocation.entity;

import com.hpzyy.jx.entity.AccountingDept;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "individual_performance_allocation")
public class IndividualPerformanceAllocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "allocation_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "accounting_dept_result_id", nullable = false)
    private AccountingDeptPerformanceResult accountingDeptResult;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "period_id", nullable = false)
    private AccountingPeriod period;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "assigned_accounting_dept_id", nullable = false)
    private AccountingDept assignedAccountingDept;

    @NotNull
    @Column(name = "dept_allocated_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal deptAllocatedAmount;

    @NotNull
    @Column(name = "actual_allocated_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal actualAllocatedAmount;

    @NotNull
    @Column(name = "allocation_weight", nullable = false, precision = 5, scale = 4)
    private BigDecimal allocationWeight;

    @Size(max = 50)
    @Column(name = "employee_name", length = 50)
    private String employeeName;

    @Size(max = 100)
    @Column(name = "accounting_dept_name", length = 100)
    private String accountingDeptName;

    @NotNull
    @Lob
    @Column(name = "allocator_role", nullable = false)
    private String allocatorRole;

    @NotNull
    @ColumnDefault("'员工二次分配'")
    @Lob
    @Column(name = "allocation_stage", nullable = false)
    private String allocationStage;

    @Lob
    @Column(name = "performance_component")
    private String performanceComponent;

    @Column(name = "calculation_basis", precision = 15, scale = 2)
    private BigDecimal calculationBasis;

    @Column(name = "calculation_ratio", precision = 5, scale = 4)
    private BigDecimal calculationRatio;

    @Size(max = 500)
    @Column(name = "allocation_description", length = 500)
    private String allocationDescription;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at")
    private Instant updatedAt;


}