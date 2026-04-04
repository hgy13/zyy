package com.hpzyy.jx.modules.admin.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id", nullable = false)
    private Integer id;

    @Size(max = 20)
    @NotNull
    @Column(name = "employee_number", nullable = false, length = 20)
    private String employeeNumber;

    @Size(max = 50)
    @NotNull
    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Lob
    @Column(name = "gender")
    private String gender;

    @Size(max = 50)
    @Column(name = "title", length = 50)
    private String title;

    @Lob
    @Column(name = "position_category")
    private String positionCategory;

    @Column(name = "hire_date")
    private LocalDate hireDate;

    @Column(name = "termination_time")
    private Instant terminationTime;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "updated_at")
    private Instant updatedAt;

    @Lob
    @Column(name = "remark")
    private String remark;

    @ColumnDefault("(case when (`termination_time` is null) then true else false end)")
    @Column(name = "is_active")
    private Boolean isActive;


}