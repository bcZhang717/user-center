package com.zbc.constant;

/**
 * 用户常量类
 */
public class UserConstants {
    // 用户登录态,请求头的key,value为user对象
    public static final String USER_LOGIN_STATE = "userLoginState";
    // 密码加密前缀
    public static final String LOGO = "SALT";
    // 身份,1-admin;0-普通用户
    public static final int ADMIN_ROLE = 1;
    public static final int DEFAULT_ROLE = 0;
    // 用户状态,1-封禁;0-正常
    public static final int EXCEPTION_STATUS = 1;
    public static final int DEFAULT_STATUS = 0;
}
