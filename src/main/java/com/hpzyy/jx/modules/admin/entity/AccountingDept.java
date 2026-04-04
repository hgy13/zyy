package com.hpzyy.jx.modules.admin.entity;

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
@Table(name = "accounting_dept")
public class AccountingDept {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "accounting_dept_id", nullable = false)
    private Integer id;

    @Size(max = 20)
    @NotNull
    @Column(name = "accounting_dept_code", nullable = false, length = 20)
    private String accountingDeptCode;

    @Size(max = 100)
    @NotNull
    @Column(name = "accounting_dept_name", nullable = false, length = 100)
    private String accountingDeptName;

    @NotNull
    @Lob
    @Column(name = "accounting_dept_type", nullable = false)
    private String accountingDeptType;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "start_time")
    private Instant startTime;

    @Column(name = "end_time")
    private Instant endTime;

    @Lob
    @Column(name = "remark")
    private String remark;


}