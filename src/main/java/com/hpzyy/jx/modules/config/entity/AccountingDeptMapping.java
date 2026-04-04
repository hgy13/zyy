package com.hpzyy.jx.modules.config.entity;

import com.hpzyy.jx.entity.User;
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
@Table(name = "accounting_dept_mapping")
public class AccountingDeptMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mapping_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "executing_accounting_dept_id", nullable = false)
    private AccountingDept executingAccountingDept;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ordering_accounting_dept_id", nullable = false)
    private AccountingDept orderingAccountingDept;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "target_accounting_dept_id", nullable = false)
    private AccountingDept targetAccountingDept;

    @Size(max = 100)
    @Column(name = "item_type", length = 100)
    private String itemType;

    @ColumnDefault("1.0000")
    @Column(name = "executing_dept_allocation_ratio", precision = 5, scale = 4)
    private BigDecimal executingDeptAllocationRatio;

    @ColumnDefault("0.0000")
    @Column(name = "ordering_dept_allocation_ratio", precision = 5, scale = 4)
    private BigDecimal orderingDeptAllocationRatio;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator")
    private User creator;

    @Lob
    @Column(name = "remark")
    private String remark;


}