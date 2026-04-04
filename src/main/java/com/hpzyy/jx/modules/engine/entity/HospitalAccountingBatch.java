package com.hpzyy.jx.modules.engine.entity;

import com.hpzyy.jx.entity.User;
import com.hpzyy.jx.modules.config.entity.AccountingProcessDefinition;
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
@Table(name = "hospital_accounting_batch")
public class HospitalAccountingBatch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "batch_id", nullable = false)
    private Integer id;

    @NotNull
    @Column(name = "assessment_year", nullable = false)
    private Integer assessmentYear;

    @NotNull
    @Column(name = "assessment_month", nullable = false)
    private Integer assessmentMonth;

    @Size(max = 50)
    @NotNull
    @Column(name = "accounting_type", nullable = false, length = 50)
    private String accountingType;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "trigger_user", nullable = false)
    private User triggerUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "process_def_id")
    private AccountingProcessDefinition processDef;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ColumnDefault("'进行中'")
    @Lob
    @Column(name = "accounting_status")
    private String accountingStatus;

    @ColumnDefault("'等待中'")
    @Lob
    @Column(name = "task_status")
    private String taskStatus;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "used_data_version")
    private Map<String, Object> usedDataVersion;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "used_rule_snapshot")
    private Map<String, Object> usedRuleSnapshot;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "global_parameter_snapshot")
    private Map<String, Object> globalParameterSnapshot;

    @Lob
    @Column(name = "accounting_log")
    private String accountingLog;

    @Lob
    @Column(name = "task_log")
    private String taskLog;


}