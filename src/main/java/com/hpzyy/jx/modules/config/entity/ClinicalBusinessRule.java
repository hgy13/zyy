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
@Table(name = "clinical_business_rule")
public class ClinicalBusinessRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rule_id", nullable = false)
    private Integer id;

    @NotNull
    @Lob
    @Column(name = "applicable_role", nullable = false)
    private String applicableRole;

    @Size(max = 100)
    @Column(name = "specific_position", length = 100)
    private String specificPosition;

    @Size(max = 100)
    @Column(name = "related_item_category", length = 100)
    private String relatedItemCategory;

    @Size(max = 50)
    @Column(name = "his_item_code", length = 50)
    private String hisItemCode;

    @ColumnDefault("'固定成本率'")
    @Lob
    @Column(name = "cost_calculation_method")
    private String costCalculationMethod;

    @Column(name = "cost_rate", precision = 5, scale = 4)
    private BigDecimal costRate;

    @NotNull
    @Column(name = "commission_ratio", nullable = false, precision = 5, scale = 4)
    private BigDecimal commissionRatio;

    @ColumnDefault("'项目利润'")
    @Lob
    @Column(name = "calculation_basis")
    private String calculationBasis;

    @NotNull
    @Column(name = "effective_date", nullable = false)
    private LocalDate effectiveDate;

    @Column(name = "expiration_date")
    private LocalDate expirationDate;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "creator", nullable = false)
    private User creator;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @Lob
    @Column(name = "remark")
    private String remark;


}