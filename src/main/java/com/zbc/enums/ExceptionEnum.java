package com.zbc.enums;

public enum ExceptionEnum {
    PARAMS_ERROR(40001, "参数错误"),
    USER_NOT_EXIST_ERROR(40002, "用户不存在"),
    USER_LOGIN_ERROR(40003, "用户未登录"),
    USER_NOT_ADMIN_ERROR(40004, "用户无权限"),
    USER_EXIST_ERROR(40005, "用户已存在"),
    USER_NOT_LOGIN_ERROR(40006, "用户未登录"),
    ACCOUNT_LENGTH_ERROR(40007, "账号长度小于6位"),
    PASSWORD_LENGTH_ERROR(40008, "密码长度小于8位"),
    ACCOUNT_CONTAINS_SPECIAL_CHARACTERS_ERROR(40009, "账号包含特殊字符"),
    PASSWORD_INCONSISTENT_ERROR(40010, "两次密码不一致"),
    ACCOUNT_DUPLICATE_ERROR(40011, "账号重复"),
    PLANET_NO_DUPLICATE_ERROR(40012, "星球编号重复"),
    USER_FAILED_SAVE_ERROR(40013, "用户保存失败"),
    USER_NOT_EXIST_OR_USER_STATUS_LOCKED_ERROR(40002, "用户不存在或用户账号被封禁"),
    TEAM_NUM_ERROR(40014, "团队人数已满"),
    TEAM_TITLE_ERROR(40015, "团队标题长度不能超过20个字符"),
    TEAM_DESC_ERROR(40016, "团队描述长度不能超过512个字符"),
    TEAM_STATUS_ERROR(40017, "团队状态错误"),
    TEAM_EXPIRE_TIME_ERROR(40018, "团队过期时间错误"),
    TEAM_PASSWORD_ERROR(40018, "团队密码错误");

    private final int code;
    private final String message;

    ExceptionEnum(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
