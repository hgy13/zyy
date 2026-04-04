package com.hpzyy.jx.modules.data.entity;

import com.hpzyy.jx.entity.AccountingDept;
import com.hpzyy.jx.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "dept_income_data")
public class DeptIncomeDatum {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_data_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "accounting_dept_id", nullable = false)
    private AccountingDept accountingDept;

    @NotNull
    @Column(name = "data_year", nullable = false)
    private Integer dataYear;

    @NotNull
    @Column(name = "data_month", nullable = false)
    private Integer dataMonth;

    @Size(max = 50)
    @NotNull
    @Column(name = "income_type", nullable = false, length = 50)
    private String incomeType;

    @NotNull
    @Column(name = "total_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal totalAmount;

    @Size(max = 50)
    @NotNull
    @Column(name = "data_version", nullable = false, length = 50)
    private String dataVersion;

    @ColumnDefault("0")
    @Column(name = "is_effective_version")
    private Boolean isEffectiveVersion;

    @Column(name = "version_effective_time")
    private Instant versionEffectiveTime;

    @Column(name = "version_expiration_time")
    private Instant versionExpirationTime;

    @NotNull
    @Lob
    @Column(name = "data_source", nullable = false)
    private String dataSource;

    @Size(max = 100)
    @Column(name = "import_batch_number", length = 100)
    private String importBatchNumber;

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
    @Column(name = "remark")
    private String remark;


}