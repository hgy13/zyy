package com.hpzyy.jx.modules.admin.entity;

import com.hpzyy.jx.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@Entity
@Table(name = "operation_log")
public class OperationLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Size(max = 100)
    @NotNull
    @Column(name = "operation_module", nullable = false, length = 100)
    private String operationModule;

    @Size(max = 50)
    @NotNull
    @Column(name = "operation_type", nullable = false, length = 50)
    private String operationType;

    @Lob
    @Column(name = "operation_description")
    private String operationDescription;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "operation_data")
    private Map<String, Object> operationData;

    @Size(max = 50)
    @Column(name = "ip_address", length = 50)
    private String ipAddress;

    @ColumnDefault("CURRENT_TIMESTAMP")
    @Column(name = "operation_time")
    private Instant operationTime;

    @ColumnDefault("'成功'")
    @Lob
    @Column(name = "operation_result")
    private String operationResult;

    @Lob
    @Column(name = "error_message")
    private String errorMessage;


}