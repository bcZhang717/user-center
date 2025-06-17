package com.zbc.domain.requset;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户登录请求参数
 */
public class UserLogin implements Serializable {
    private String account;
    private String password;

    public UserLogin() {
    }

    public UserLogin(String account, String password) {
        this.account = account;
        this.password = password;
    }

    /**
     * 获取
     * @return account
     */
    public String getAccount() {
        return account;
    }

    /**
     * 设置
     * @param account
     */
    public void setAccount(String account) {
        this.account = account;
    }

    /**
     * 获取
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    public String toString() {
        return "UserLogin{account = " + account + ", password = " + password + "}";
    }
}
