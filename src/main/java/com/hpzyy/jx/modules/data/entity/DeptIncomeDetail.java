package com.hpzyy.jx.modules.data.entity;

import com.hpzyy.jx.entity.DeptIncomeDatum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "dept_income_detail")
public class DeptIncomeDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detail_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "income_data_id", nullable = false)
    private DeptIncomeDatum incomeData;

    @Size(max = 50)
    @NotNull
    @Column(name = "his_item_code", nullable = false, length = 50)
    private String hisItemCode;

    @Size(max = 200)
    @Column(name = "item_name", length = 200)
    private String itemName;

    @Column(name = "quantity", precision = 10, scale = 2)
    private BigDecimal quantity;

    @Column(name = "unit_price", precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @NotNull
    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Size(max = 50)
    @Column(name = "executing_dept_code", length = 50)
    private String executingDeptCode;

    @Size(max = 50)
    @Column(name = "ordering_dept_code", length = 50)
    private String orderingDeptCode;

    @Lob
    @Column(name = "remark")
    private String remark;


}