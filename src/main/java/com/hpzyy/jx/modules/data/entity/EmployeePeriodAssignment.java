package com.hpzyy.jx.modules.data.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "employee_period_assignment")
public class EmployeePeriodAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "record_id", nullable = false)
    private Integer id;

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
    @JoinColumn(name = "accounting_dept_id", nullable = false)
    private AccountingDept accountingDept;

    @NotNull
    @Column(name = "actual_assignment_days", nullable = false)
    private Integer actualAssignmentDays;

    @NotNull
    @Column(name = "allocation_weight", nullable = false, precision = 5, scale = 4)
    private BigDecimal allocationWeight;

    @ColumnDefault("1")
    @Column(name = "is_primary_dept")
    private Boolean isPrimaryDept;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "calculation_time")
    private Instant calculationTime;


}