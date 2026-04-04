// CacheConstants.java - 缓存常量
package com.hpzyy.jx.common.constant;

/**
 * 缓存常量
 */
public interface CacheConstants {

    /**
     * Redis缓存过期时间（秒）
     */
    long EXPIRE_TIME = 7200; // 2小时

    /**
     * 验证码过期时间（秒）
     */
    long CAPTCHA_EXPIRE_TIME = 300; // 5分钟

    /**
     * 登录用户缓存时间（秒）
     */
    long LOGIN_USER_EXPIRE_TIME = 1800; // 30分钟

    /**
     * 字典缓存时间（秒）
     */
    long DICT_EXPIRE_TIME = 86400; // 24小时

    /**
     * 配置缓存时间（秒）
     */
    long CONFIG_EXPIRE_TIME = 86400; // 24小时

    /**
     * 科室树缓存时间（秒）
     */
    long DEPT_TREE_EXPIRE_TIME = 3600; // 1小时

    /**
     * 绩效核算结果缓存时间（秒）
     */
    long PERFORMANCE_RESULT_EXPIRE_TIME = 3600; // 1小时

    /**
     * 缓存key前缀
     */
    interface Key {
        String LOGIN_TOKEN = "login_tokens:";
        String ONLINE_USER = "online_user:";
        String CAPTCHA_CODE = "captcha_codes:";
        String SYS_CONFIG = "sys_config:";
        String SYS_DICT = "sys_dict:";
        String DEPT_TREE = "dept_tree:";
        String EMPLOYEE_INFO = "employee:";
        String KPI_LIST = "kpi_list:";
        String PERFORMANCE_RESULT = "performance_result:";
        String ACCOUNTING_BATCH = "accounting_batch:";
    }
}