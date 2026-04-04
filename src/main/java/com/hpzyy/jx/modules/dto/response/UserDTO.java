package com.hpzyy.jx.modules.dto.response;



import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户响应DTO
 */
@Data
public class UserDTO {
    private Integer userId;
    private String username;
    private String email;
    private String phone;
    private Integer employeeId;
    private String employeeName;
    private String employeeNumber;
    private Integer roleId;
    private String roleName;
    private Boolean isActive;
    private LocalDateTime lastLoginTime;
    private LocalDateTime createTime;
    private String createBy;
    private String remark;
}