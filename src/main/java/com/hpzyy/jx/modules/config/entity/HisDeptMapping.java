package com.hpzyy.jx.modules.config.entity;

import com.hpzyy.jx.entity.AccountingDept;
import com.hpzyy.jx.entity.User;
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
@Table(name = "his_dept_mapping")
public class HisDeptMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mapping_id", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Column(name = "his_system_code", nullable = false, length = 50)
    private String hisSystemCode;

    @Size(max = 200)
    @NotNull
    @Column(name = "his_dept_name", nullable = false, length = 200)
    private String hisDeptName;

    @NotNull
    @Lob
    @Column(name = "mapping_type", nullable = false)
    private String mappingType;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "accounting_dept_id", nullable = false)
    private AccountingDept accountingDept;

    @NotNull
    @Column(name = "effective_date", nullable = false)
    private LocalDate effectiveDate;

    @Column(name = "expiration_date")
    private LocalDate expirationDate;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "creator", nullable = false)
    private User creator;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "created_at")
    private Instant createdAt;

    @Lob
    @Column(name = "remark")
    private String remark;


}