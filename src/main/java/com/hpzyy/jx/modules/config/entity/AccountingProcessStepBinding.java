package com.hpzyy.jx.modules.config.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
@Table(name = "accounting_process_step_binding")
public class AccountingProcessStepBinding {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "binding_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "process_def_id", nullable = false)
    private AccountingProcessDefinition processDef;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "step_def_id", nullable = false)
    private AccountingStepDefinition stepDef;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "step_parameter_override")
    private Map<String, Object> stepParameterOverride;

    @Size(max = 500)
    @Column(name = "execution_condition", length = 500)
    private String executionCondition;

    @NotNull
    @Column(name = "binding_order", nullable = false)
    private Integer bindingOrder;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;


}