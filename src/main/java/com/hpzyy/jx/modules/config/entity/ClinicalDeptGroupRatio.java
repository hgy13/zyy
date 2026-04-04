package com.hpzyy.jx.modules.config.entity;

import com.hpzyy.jx.entity.AccountingDept;
import com.hpzyy.jx.entity.User;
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
@Table(name = "clinical_dept_group_ratio")
public class ClinicalDeptGroupRatio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ratio_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "accounting_dept_id", nullable = false)
    private AccountingDept accountingDept;

    @NotNull
    @Column(name = "effective_year", nullable = false)
    private Integer effectiveYear;

    @NotNull
    @Column(name = "effective_month", nullable = false)
    private Integer effectiveMonth;

    @NotNull
    @ColumnDefault("0.5000")
    @Column(name = "doctor_group_ratio", nullable = false, precision = 5, scale = 4)
    private BigDecimal doctorGroupRatio;

    @NotNull
    @ColumnDefault("0.5000")
    @Column(name = "nurse_group_ratio", nullable = false, precision = 5, scale = 4)
    private BigDecimal nurseGroupRatio;

    @Lob
    @Column(name = "remark")
    private String remark;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator")
    private User creator;


}