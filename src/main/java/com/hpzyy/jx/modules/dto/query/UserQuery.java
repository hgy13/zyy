package com.hpzyy.jx.modules.dto.query;

import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;
//import javax.validation.constraints.Pattern;
import java.time.LocalDate;

/**
 * 用户查询参数对象
 * 用于封装用户列表查询的各种筛选条件
 */
@Data
public class UserQuery {
    // 基础信息查询条件
    private Integer userId;
    private String username;
    private String email;
    private String phone;

    // 状态查询条件
    private Boolean isActive;
    private Boolean isLocked;
    private String lockReason;

    // 角色查询条件
    private Integer roleId;
    private String roleCode;
    private String roleName;

    // 员工关联查询条件
    private Integer employeeId;
    private String employeeName;
    private String employeeNumber;

    // 部门查询条件
    private Integer departmentId;
    private String departmentName;
    private String departmentType;

    // 时间范围查询条件
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTimeFrom;  // 账户生效时间起始

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startTimeTo;    // 账户生效时间截止

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTimeFrom;    // 账户失效时间起始

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endTimeTo;      // 账户失效时间截止

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate lastLoginTimeFrom;  // 最后登录时间起始

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate lastLoginTimeTo;    // 最后登录时间截止

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate createdTimeFrom;    // 创建时间起始

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate createdTimeTo;      // 创建时间截止

    // 高级搜索
    private String searchKeyword;  // 综合搜索关键词（匹配用户名、员工名、角色名等）

    // 排序字段
    private String sortField = "userId";

    // 排序方式：asc-升序, desc-降序
    @Pattern(regexp = "asc|desc", message = "排序方式必须是asc或desc")
    private String sortOrder = "desc";

    // 分页参数
    private Integer page = 1;
    private Integer size = 20;

    // 是否包含已删除/失效的用户
    private Boolean includeDeleted = false;

    // 自定义查询条件
    private String customCondition;

    /**
     * 获取分页偏移量
     */
    public Integer getOffset() {
        return (page - 1) * size;
    }
}