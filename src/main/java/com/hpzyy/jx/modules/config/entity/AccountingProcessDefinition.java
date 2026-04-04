package com.hpzyy.jx.modules.config.entity;

import com.hpzyy.jx.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "accounting_process_definition")
public class AccountingProcessDefinition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "process_def_id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "process_code", nullable = false, length = 50)
    private String processCode;

    @Size(max = 100)
    @NotNull
    @Column(name = "process_name", nullable = false, length = 100)
    private String processName;

    @ColumnDefault("'全部'")
    @Lob
    @Column(name = "applicable_dept_type")
    private String applicableDeptType;

    @ColumnDefault("'月'")
    @Lob
    @Column(name = "accounting_cycle_type")
    private String accountingCycleType;

    @Lob
    @Column(name = "description")
    private String description;

    @ColumnDefault("1")
    @Column(name = "is_enabled")
    private Boolean isEnabled;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator")
    private User creator;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;


}