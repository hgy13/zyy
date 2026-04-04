package com.hpzyy.jx.common.constant;
// BusinessConstants.java - 业务常量
/**
 * 业务常量
 */
public interface BusinessConstants {

    /**
     * 核算状态
     */
    interface AccountingStatus {
        String DRAFT = "草稿";           // 草稿
        String CALCULATED = "已核算";    // 已核算
        String ALLOCATING = "分配中";    // 分配中
        String FINANCE_REVIEWED = "财务已审核"; // 财务已审核
        String PUBLISHED = "已发布";     // 已发布
        String CANCELLED = "已取消";     // 已取消
        String EXPIRED = "已过期";       // 已过期
    }

    /**
     * 数据来源
     */
    interface DataSource {
        String SYSTEM_AUTO = "系统自动采集";
        String MANUAL_ENTRY = "手动录入";
        String EXTERNAL_IMPORT = "外部导入";
        String INTERFACE_SYNC = "接口同步";
        String DEPT_REPORT = "科室上报";
    }

    /**
     * 审核状态
     */
    interface ApprovalStatus {
        String PENDING = "待审核";
        String UNDER_REVIEW = "审核中";
        String APPROVED = "已审核";
        String REJECTED = "已驳回";
        String TERMINATED = "审核终止";
    }

    /**
     * 核算步骤状态
     */
    interface StepStatus {
        String NOT_STARTED = "未开始";
        String EXECUTING = "执行中";
        String SUCCESS = "成功";
        String FAILED = "失败";
        String SKIPPED = "跳过";
    }

    /**
     * 待办任务紧急程度
     */
    interface UrgencyLevel {
        String NORMAL = "普通";
        String HIGH = "高";
        String URGENT = "紧急";
    }

    /**
     * 文件导入类型
     */
    interface ImportType {
        String INCOME = "income";      // 收入数据
        String EXPENSE = "expense";    // 支出数据
        String PERFORMANCE = "performance"; // 绩效数据
        String EMPLOYEE = "employee";  // 员工数据
    }

    /**
     * 绩效构成
     */
    interface PerformanceComponent {
        String POSITION = "职务绩效";          // 职务绩效
        String CLINICAL_BUSINESS = "临床业务绩效"; // 临床业务绩效
        String WORKLOAD = "工作量绩效";        // 工作量绩效
    }
}