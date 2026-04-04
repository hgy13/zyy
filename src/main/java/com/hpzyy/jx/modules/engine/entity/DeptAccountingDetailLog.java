package com.hpzyy.jx.modules.engine.entity;

import com.hpzyy.jx.entity.AccountingDept;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
@Table(name = "dept_accounting_detail_log")
public class DeptAccountingDetailLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private HospitalAccountingBatch batch;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "accounting_dept_id", nullable = false)
    private AccountingDept accountingDept;

    @Size(max = 50)
    @NotNull
    @Column(name = "calculation_step", nullable = false, length = 50)
    private String calculationStep;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "input_values")
    private Map<String, Object> inputValues;

    @Column(name = "calculated_value", precision = 15, scale = 2)
    private BigDecimal calculatedValue;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "output_values")
    private Map<String, Object> outputValues;

    @Column(name = "rule_id")
    private Integer ruleId;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "log_time")
    private Instant logTime;


}