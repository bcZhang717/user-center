package com.zbc.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zbc.domain.entity.User;
import com.zbc.domain.response.Result;
import com.zbc.domain.vo.UserLoginVO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


public interface UserService extends IService<User> {
    /**
     * 用户注册
     *
     * @param account       用户账号
     * @param password      用户密码
     * @param checkPassword 用户二次密码校验
     * @return 用户id
     */
    Long userRegister(String account, String password, String checkPassword, String planetNo);

    /**
     * 用户登录
     *
     * @param account  用户账号
     * @param password 用户密码
     * @param request  请求体信息
     * @return 用户信息(脱敏)
     */
    User userLogin(String account, String password, HttpServletRequest request);

    /**
     * 获取脱敏用户信息
     *
     * @param originUser 原始用户信息
     * @return 脱敏用户信息
     */
    User getClearUser(User originUser);

    /**
     * 根据用户名查询用户
     *
     * @param username 用户名
     * @param request  查看用户权限
     * @return 用户列表
     */
    List<User> queryByUsername(String username, HttpServletRequest request);

    /**
     * 根据id删除用户
     *
     * @param id      用户id
     * @param request 查看用户权限
     * @return 是否删除成功
     */
    Boolean deleteById(Long id, HttpServletRequest request);

    /**
     * 判断用户身份是否是管理员
     *
     * @param request 查看用户权限
     * @return 是否是管理员
     */
    boolean isAdmin(HttpServletRequest request);

    /**
     * 用户注销
     *
     * @param request 移除登录态
     * @return 是否注销成功
     */
    Boolean userLogout(HttpServletRequest request);

    /**
     * 获取当前登录用户
     *
     * @param request 获取当前登录用户
     * @return 当前用户
     */
    User getCurrentUser(HttpServletRequest request);

    /**
     * 根据标签搜索用户
     *
     * @param tagsList 标签列表
     * @return 用户列表
     */
    List<User> queryByTags(List<String> tagsList);

    /**
     * 更新用户信息
     *
     * @param user 用户信息
     * @return 是否更新成功
     */
    boolean updateUser(User user, HttpServletRequest request);

    /**
     * 推荐用户
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @return 用户列表
     */
    List<User> recommendUsers(long pageNum, long pageSize, HttpServletRequest request);

    Result<Long> registerUser(UserLoginVO loginVO);
}
