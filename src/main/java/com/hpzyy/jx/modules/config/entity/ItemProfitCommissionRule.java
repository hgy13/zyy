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
@Table(name = "item_profit_commission_rule")
public class ItemProfitCommissionRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "commission_rule_id", nullable = false)
    private Integer id;

    @Size(max = 100)
    @NotNull
    @Column(name = "item_category", nullable = false, length = 100)
    private String itemCategory;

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