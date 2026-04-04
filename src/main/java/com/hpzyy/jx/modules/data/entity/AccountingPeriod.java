package com.hpzyy.jx.modules.data.entity;

import com.hpzyy.jx.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;

@Getter
@Setter
@Entity
@Table(name = "accounting_period")
public class AccountingPeriod {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "period_id", nullable = false)
    private Integer id;

    @NotNull
    @Column(name = "assessment_year", nullable = false)
    private Integer assessmentYear;

    @NotNull
    @Column(name = "assessment_month", nullable = false)
    private Integer assessmentMonth;

    @NotNull
    @Column(name = "period_start_date", nullable = false)
    private LocalDate periodStartDate;

    @NotNull
    @Column(name = "period_end_date", nullable = false)
    private LocalDate periodEndDate;

    @ColumnDefault("'未开始'")
    @Lob
    @Column(name = "period_status")
    private String periodStatus;

    @ColumnDefault("0")
    @Column(name = "lock_data_version")
    private Boolean lockDataVersion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lock_user")
    private User lockUser;

    @Column(name = "lock_time")
    private Instant lockTime;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "income_data_version_snapshot")
    private Map<String, Object> incomeDataVersionSnapshot;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "expense_data_version_snapshot")
    private Map<String, Object> expenseDataVersionSnapshot;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @Lob
    @Column(name = "remark")
    private String remark;


}