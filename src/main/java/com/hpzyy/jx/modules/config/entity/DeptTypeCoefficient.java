package com.hpzyy.jx.modules.config.entity;

import com.hpzyy.jx.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "dept_type_coefficient")
public class DeptTypeCoefficient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "type_coefficient_id", nullable = false)
    private Integer id;

    @NotNull
    @Lob
    @Column(name = "dept_type", nullable = false)
    private String deptType;

    @NotNull
    @Column(name = "effective_year", nullable = false)
    private Integer effectiveYear;

    @NotNull
    @Column(name = "effective_month", nullable = false)
    private Integer effectiveMonth;

    @NotNull
    @Column(name = "dept_coefficient", nullable = false, precision = 5, scale = 4)
    private BigDecimal deptCoefficient;

    @NotNull
    @ColumnDefault("'收支结余'")
    @Lob
    @Column(name = "calculation_formula_type", nullable = false)
    private String calculationFormulaType;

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