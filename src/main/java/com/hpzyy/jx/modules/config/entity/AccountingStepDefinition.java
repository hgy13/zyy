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
@Table(name = "accounting_step_definition")
public class AccountingStepDefinition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "step_def_id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "step_code", nullable = false, length = 50)
    private String stepCode;

    @Size(max = 100)
    @NotNull
    @Column(name = "step_name", nullable = false, length = 100)
    private String stepName;

    @NotNull
    @Lob
    @Column(name = "step_type", nullable = false)
    private String stepType;

    @NotNull
    @Column(name = "execution_order", nullable = false)
    private Integer executionOrder;

    @Size(max = 200)
    @NotNull
    @Column(name = "related_stored_procedure", nullable = false, length = 200)
    private String relatedStoredProcedure;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "input_parameter_definition")
    private Map<String, Object> inputParameterDefinition;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "output_result_definition")
    private Map<String, Object> outputResultDefinition;

    @ColumnDefault("1")
    @Column(name = "is_enabled")
    private Boolean isEnabled;

    @Lob
    @Column(name = "step_description")
    private String stepDescription;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;


}