package com.hpzyy.jx.modules.config.entity;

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
@Table(name = "leader_performance_coefficient")
public class LeaderPerformanceCoefficient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "coefficient_id", nullable = false)
    private Integer id;

    @NotNull
    @Lob
    @Column(name = "role_type", nullable = false)
    private String roleType;

    @Size(max = 50)
    @Column(name = "specific_role", length = 50)
    private String specificRole;

    @Size(max = 100)
    @NotNull
    @Column(name = "reference_benchmark", nullable = false, length = 100)
    private String referenceBenchmark;

    @NotNull
    @Column(name = "uplift_ratio", nullable = false, precision = 5, scale = 4)
    private BigDecimal upliftRatio;

    @NotNull
    @Column(name = "effective_year", nullable = false)
    private Integer effectiveYear;

    @NotNull
    @Column(name = "effective_month", nullable = false)
    private Integer effectiveMonth;

    @Lob
    @Column(name = "remark")
    private String remark;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator")
    private User creator;


}