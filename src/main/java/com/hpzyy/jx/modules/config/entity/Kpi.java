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
@Table(name = "kpi")
public class Kpi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "kpi_id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "kpi_code", nullable = false, length = 50)
    private String kpiCode;

    @Size(max = 200)
    @NotNull
    @Column(name = "kpi_name", nullable = false, length = 200)
    private String kpiName;

    @Lob
    @Column(name = "kpi_description")
    private String kpiDescription;

    @NotNull
    @Lob
    @Column(name = "calculation_method", nullable = false)
    private String calculationMethod;

    @Size(max = 255)
    @Column(name = "data_source")
    private String dataSource;

    @Lob
    @Column(name = "calculation_formula")
    private String calculationFormula;

    @Lob
    @Column(name = "kpi_type")
    private String kpiType;

    @ColumnDefault("'通用'")
    @Lob
    @Column(name = "business_affiliation")
    private String businessAffiliation;

    @ColumnDefault("'正向'")
    @Lob
    @Column(name = "direction")
    private String direction;

    @ColumnDefault("1")
    @Column(name = "is_enabled")
    private Boolean isEnabled;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator")
    private User creator;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at")
    private Instant updatedAt;


}