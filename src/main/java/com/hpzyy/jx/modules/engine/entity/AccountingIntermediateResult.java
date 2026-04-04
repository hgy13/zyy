package com.hpzyy.jx.modules.engine.entity;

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
@Table(name = "accounting_intermediate_result")
public class AccountingIntermediateResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "intermediate_result_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private HospitalAccountingBatch batch;

    @Size(max = 50)
    @NotNull
    @Column(name = "step_code", nullable = false, length = 50)
    private String stepCode;

    @Column(name = "accounting_dept_id")
    private Integer accountingDeptId;

    @Size(max = 50)
    @Column(name = "result_type", length = 50)
    private String resultType;

    @Column(name = "result_value", precision = 15, scale = 2)
    private BigDecimal resultValue;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "result_detail")
    private Map<String, Object> resultDetail;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "generation_time")
    private Instant generationTime;


}