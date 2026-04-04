package com.hpzyy.jx.modules.allocation.entity;

import com.hpzyy.jx.entity.PerformanceAllocationApproval;
import com.hpzyy.jx.entity.User;
import com.hpzyy.jx.modules.config.entity.ApprovalLevelDefinition;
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
@Table(name = "approval_record")
public class ApprovalRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "record_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "approval_id", nullable = false)
    private PerformanceAllocationApproval approval;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "level_id", nullable = false)
    private ApprovalLevelDefinition level;

    @NotNull
    @Column(name = "level_sequence", nullable = false)
    private Integer levelSequence;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "approver", nullable = false)
    private User approver;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "approver_role_id", nullable = false)
    private SystemRoleDict approverRole;

    @NotNull
    @Lob
    @Column(name = "approval_result", nullable = false)
    private String approvalResult;

    @Lob
    @Column(name = "approval_comment")
    private String approvalComment;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "approval_time")
    private Instant approvalTime;

    @Column(name = "processing_duration")
    private Integer processingDuration;

    @Size(max = 50)
    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    @Lob
    @Column(name = "remark")
    private String remark;


}