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
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "inter_dept_allocation_rule")
public class InterDeptAllocationRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rule_id", nullable = false)
    private Integer id;

    @Size(max = 100)
    @NotNull
    @Column(name = "source_item_type", nullable = false, length = 100)
    private String sourceItemType;

    @Size(max = 50)
    @Column(name = "his_item_code", length = 50)
    private String hisItemCode;

    @Size(max = 100)
    @NotNull
    @Column(name = "executing_dept_role", nullable = false, length = 100)
    private String executingDeptRole;

    @Size(max = 100)
    @Column(name = "collaborating_dept_role", length = 100)
    private String collaboratingDeptRole;

    @NotNull
    @Column(name = "executing_dept_allocation_ratio", nullable = false, precision = 5, scale = 4)
    private BigDecimal executingDeptAllocationRatio;

    @NotNull
    @Column(name = "collaborating_dept_allocation_ratio", nullable = false, precision = 5, scale = 4)
    private BigDecimal collaboratingDeptAllocationRatio;

    @NotNull
    @Column(name = "effective_date", nullable = false)
    private LocalDate effectiveDate;

    @Column(name = "expiration_date")
    private LocalDate expirationDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator")
    private User creator;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @Lob
    @Column(name = "remark")
    private String remark;


}