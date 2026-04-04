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
@Table(name = "approval_level_definition")
public class ApprovalLevelDefinition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "level_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "process_id", nullable = false)
    private ApprovalProcessDefinition process;

    @NotNull
    @Column(name = "level_sequence", nullable = false)
    private Integer levelSequence;

    @Size(max = 50)
    @NotNull
    @Column(name = "level_name", nullable = false, length = 50)
    private String levelName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approval_role_id")
    private SystemRoleDict approvalRole;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "designated_approver")
    private User designatedApprover;

    @ColumnDefault("1")
    @Column(name = "is_mandatory")
    private Boolean isMandatory;

    @Column(name = "approval_time_limit")
    private Integer approvalTimeLimit;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;


}