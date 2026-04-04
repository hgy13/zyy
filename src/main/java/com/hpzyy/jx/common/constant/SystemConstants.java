package com.hpzyy.jx.common.constant;
// SystemConstants.java - 系统常量


/**
 * 系统常量
 */
public interface SystemConstants {

    /**
     * 系统配置前缀
     */
    String SYSTEM_CONFIG_PREFIX = "sys.";

    /**
     * 默认分页大小
     */
    int DEFAULT_PAGE_SIZE = 20;

    /**
     * 最大分页大小
     */
    int MAX_PAGE_SIZE = 1000;

    /**
     * 默认排序字段
     */
    String DEFAULT_SORT_FIELD = "created_at";

    /**
     * 默认排序方向
     */
    String DEFAULT_SORT_DIRECTION = "desc";

    /**
     * 登录用户缓存key
     */
    String LOGIN_USER_KEY = "login_user:";

    /**
     * 登录token缓存key
     */
    String LOGIN_TOKEN_KEY = "login_tokens:";

    /**
     * 验证码缓存key
     */
    String CAPTCHA_CODE_KEY = "captcha_codes:";

    /**
     * 参数管理缓存key
     */
    String SYS_CONFIG_KEY = "sys_config:";

    /**
     * 字典管理缓存key
     */
    String SYS_DICT_KEY = "sys_dict:";

    /**
     * 防重提交缓存key
     */
    String REPEAT_SUBMIT_KEY = "repeat_submit:";

    /**
     * 限流缓存key
     */
    String RATE_LIMIT_KEY = "rate_limit:";

    /**
     * 系统默认密码
     */
    String DEFAULT_PASSWORD = "123456";

    /**
     * 系统管理员ID
     */
    Long SUPER_ADMIN_ID = 1L;

    /**
     * 启用状态
     */
    int STATUS_ENABLE = 1;

    /**
     * 禁用状态
     */
    int STATUS_DISABLE = 0;

    /**
     * 是/否
     */
    String YES = "Y";
    String NO = "N";

    /**
     * 文件上传路径
     */
    String UPLOAD_PATH = "/upload/";

    /**
     * Excel导入模板路径
     */
    String EXCEL_TEMPLATE_PATH = "/template/excel/";
}