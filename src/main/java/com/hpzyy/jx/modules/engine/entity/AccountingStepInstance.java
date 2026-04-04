package com.hpzyy.jx.modules.engine.entity;

import com.hpzyy.jx.modules.config.entity.AccountingStepDefinition;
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
@Table(name = "accounting_step_instance")
public class AccountingStepInstance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "step_instance_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "batch_id", nullable = false)
    private HospitalAccountingBatch batch;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "step_def_id", nullable = false)
    private AccountingStepDefinition stepDef;

    @NotNull
    @Column(name = "binding_order", nullable = false)
    private Integer bindingOrder;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "step_input_parameters")
    private Map<String, Object> stepInputParameters;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "step_output_result")
    private Map<String, Object> stepOutputResult;

    @ColumnDefault("'未开始'")
    @Lob
    @Column(name = "step_status")
    private String stepStatus;

    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @Lob
    @Column(name = "error_message")
    private String errorMessage;

    @Lob
    @Column(name = "execution_log")
    private String executionLog;


}