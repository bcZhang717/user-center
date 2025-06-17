package com.zbc.domain.requset;

import lombok.Data;

/**
 * 用户注册请求参数
 *
 * @author zbc
 */
public class UserRegister {
    private String account; // 账号
    private String password; // 密码
    private String checkPassword; // 确认密码
    private String planetNo; // 星球编号

    public UserRegister() {
    }

    public UserRegister(String account, String password, String checkPassword, String planetNo) {
        this.account = account;
        this.password = password;
        this.checkPassword = checkPassword;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCheckPassword() {
        return checkPassword;
    }

    public void setCheckPassword(String checkPassword) {
        this.checkPassword = checkPassword;
    }

    public String getPlanetNo() {
        return planetNo;
    }

    public void setPlanetNo(String planetNo) {
        this.planetNo = planetNo;
    }

    public String toString() {
        return "UserRegister{account = " + account + ", password = " + password + ", checkPassword = " + checkPassword + "}";
    }
}
