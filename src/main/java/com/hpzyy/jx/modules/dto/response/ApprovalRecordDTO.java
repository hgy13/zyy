package com.hpzyy.jx.modules.dto.response;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 审核记录
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalRecordDTO {

    private Integer recordId;
    private Integer approvalId;

    // 审核信息
    private Integer approverId;
    private String approverName;
    private String approverRole;
    private String approvalResult;        // 通过/驳回/退回
    private String approvalComment;
    private LocalDateTime approvalTime;

    // 处理详情
    private String handlingMethod;        // 线上/线下
    private String deviceInfo;            // 设备信息
    private String ipAddress;             // IP地址
    private String location;              // 地理位置

    // 附件信息
    private String attachmentCount;
    private String attachmentNames;
    private Boolean hasSignature;         // 是否有签名

    // 下一步
    private String nextHandler;
    private String nextHandlerRole;
    private String nextAction;            // 下一动作

    // 关联信息
    private Integer allocationId;
    private String allocationNo;
    private String deptName;
    private BigDecimal allocationAmount;

    // 统计信息
    private Integer processingMinutes;    // 处理时长(分钟)
    private Boolean isOvertime;           // 是否超时处理
    private String efficiencyLevel;       // 处理效率等级
}