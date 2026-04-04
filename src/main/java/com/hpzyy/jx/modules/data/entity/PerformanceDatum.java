package com.hpzyy.jx.modules.data.entity;

import com.hpzyy.jx.entity.AccountingDept;
import com.hpzyy.jx.entity.User;
import com.hpzyy.jx.modules.config.entity.Kpi;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "performance_data")
public class PerformanceDatum {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "data_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "accounting_dept_id", nullable = false)
    private AccountingDept accountingDept;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "kpi_id", nullable = false)
    private Kpi kpi;

    @Column(name = "actual_value", precision = 15, scale = 2)
    private BigDecimal actualValue;

    @NotNull
    @Column(name = "data_date", nullable = false)
    private LocalDate dataDate;

    @ColumnDefault("'月'")
    @Lob
    @Column(name = "data_cycle_type")
    private String dataCycleType;

    @Size(max = 100)
    @Column(name = "import_batch_number", length = 100)
    private String importBatchNumber;

    @ColumnDefault("'系统自动采集'")
    @Lob
    @Column(name = "data_source")
    private String dataSource;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator")
    private User creator;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @ColumnDefault("'待审核'")
    @Lob
    @Column(name = "approval_status")
    private String approvalStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "approver")
    private User approver;

    @Column(name = "approval_time")
    private Instant approvalTime;

    @Lob
    @Column(name = "approval_comment")
    private String approvalComment;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @Lob
    @Column(name = "remark")
    private String remark;


}