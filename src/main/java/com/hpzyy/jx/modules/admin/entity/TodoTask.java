package com.hpzyy.jx.modules.admin.entity;

import com.hpzyy.jx.modules.config.entity.ApprovalLevelDefinition;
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
@Table(name = "todo_task")
public class TodoTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "todo_id", nullable = false)
    private Integer id;

    @NotNull
    @Lob
    @Column(name = "business_type", nullable = false)
    private String businessType;

    @NotNull
    @Column(name = "business_id", nullable = false)
    private Integer businessId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "level_id", nullable = false)
    private ApprovalLevelDefinition level;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "handler", nullable = false)
    private User handler;

    @Size(max = 200)
    @NotNull
    @Column(name = "task_title", nullable = false, length = 200)
    private String taskTitle;

    @Lob
    @Column(name = "task_content")
    private String taskContent;

    @ColumnDefault("'普通'")
    @Lob
    @Column(name = "urgency_level")
    private String urgencyLevel;

    @ColumnDefault("'未处理'")
    @Lob
    @Column(name = "processing_status")
    private String processingStatus;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "processing_time")
    private Instant processingTime;

    @Column(name = "due_time")
    private Instant dueTime;

    @ColumnDefault("0")
    @Column(name = "reminder_count")
    private Integer reminderCount;

    @Lob
    @Column(name = "remark")
    private String remark;


}