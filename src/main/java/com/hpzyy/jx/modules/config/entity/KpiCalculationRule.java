package com.hpzyy.jx.modules.config.entity;

import com.hpzyy.jx.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@Entity
@Table(name = "kpi_calculation_rule")
public class KpiCalculationRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rule_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "kpi_id", nullable = false)
    private Kpi kpi;

    @NotNull
    @Lob
    @Column(name = "rule_type", nullable = false)
    private String ruleType;

    @NotNull
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "rule_parameters", nullable = false)
    private Map<String, Object> ruleParameters;

    @ColumnDefault("1")
    @Column(name = "version")
    private Integer version;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "effective_start_time")
    private Instant effectiveStartTime;

    @Column(name = "effective_end_time")
    private Instant effectiveEndTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator")
    private User creator;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;


}