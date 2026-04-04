package com.hpzyy.jx.modules.allocation.entity;

import com.hpzyy.jx.entity.User;
import com.hpzyy.jx.modules.config.entity.ApprovalProcessDefinition;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "performance_allocation_approval")
public class PerformanceAllocationApproval {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "approval_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "allocation_id", nullable = false)
    private IndividualPerformanceAllocation allocation;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "process_id", nullable = false)
    private ApprovalProcessDefinition process;

    @NotNull
    @Column(name = "current_level", nullable = false)
    private Integer currentLevel;

    @ColumnDefault("'待审核'")
    @Lob
    @Column(name = "approval_status")
    private String approvalStatus;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "submitter", nullable = false)
    private User submitter;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "submit_time")
    private Instant submitTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "final_approver")
    private User finalApprover;

    @Column(name = "final_approval_time")
    private Instant finalApprovalTime;

    @Lob
    @Column(name = "approval_comment")
    private String approvalComment;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at")
    private Instant updatedAt;


}