package com.zbc.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zbc.domain.entity.User;
import com.zbc.domain.requset.UserLogin;
import com.zbc.domain.requset.UserRegister;
import com.zbc.domain.response.Result;
import com.zbc.domain.vo.UserLoginVO;
import com.zbc.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@Tag(name = "用户注册", description = "用户注册controller")
public class UserController {
    @Resource
    private UserService userService;

    /**
     * 用户注册
     *
     * @param register 请求参数封装
     * @return 用户id
     */
    @Operation(description = "用户注册")
    @PostMapping("/register")
    public Result<Long> userRegister(@RequestBody UserRegister register) {
        if (register == null) {
            return Result.error("参数不存在");
        }
        String account = register.getAccount();
        String password = register.getPassword();
        String checkPassword = register.getCheckPassword();
        String planetNo = register.getPlanetNo();
        if (StrUtil.hasBlank(account, password, checkPassword, planetNo)) {
            return Result.error("参数错误");
        }
        Long userId = userService.userRegister(account, password, checkPassword, planetNo);
        return Result.success(userId);
    }

    /**
     * 用户登录
     *
     * @param login   请求参数封装
     * @param request 存储请求头信息
     * @return 用户信息(脱敏)
     */
    @PostMapping("/login")
    public Result<User> userLogin(@RequestBody UserLogin login, HttpServletRequest request) {
        if (login == null) {
            return Result.error("参数不存在");
        }
        String account = login.getAccount();
        String password = login.getPassword();
        if (StrUtil.hasBlank(account, password)) {
            return Result.error("参数错误");
        }
        User user = userService.userLogin(account, password, request);
        return Result.success(user);
    }

    /**
     * 根据用户名查询用户信息
     *
     * @param username 用户名
     * @return 用户列表
     */
    @GetMapping("/list")
    public Result<List<User>> queryByUsername(@RequestParam String username, HttpServletRequest request) {
        if (StrUtil.isBlank(username)) {
            return Result.error("用户不存在");
        }

        List<User> list = userService.queryByUsername(username, request);
        return Result.success(list);
    }

    /**
     * 根据id删除用户
     *
     * @param id 用户id
     * @return 是否删除成功
     */
    @DeleteMapping("/delete")
    public Result<Boolean> deleteById(@RequestParam Long id, HttpServletRequest request) {
        if (id == null || id <= 0) {
            return Result.error("用户不存在");
        }
        Boolean isSuccess = userService.deleteById(id, request);
        return Result.success(isSuccess);
    }


    /**
     * 用户注销
     *
     * @param request 移除登录态
     * @return 是否注销成功
     */
    @PostMapping("/logout")
    public Result<Boolean> userLogout(HttpServletRequest request) {
        if (request == null) {
            return Result.error("注销失败");
        }
        Boolean isSuccess = userService.userLogout(request);
        return Result.success(isSuccess);
    }

    /**
     * 获取当前登录用户信息
     *
     * @param request 获取当前登录用户信息
     * @return 当前登录用户信息(脱敏)
     */
    @GetMapping("/current")
    public Result<User> getCurrentUser(HttpServletRequest request) {
        if (request == null) {
            return Result.error("用户未登录或用户信息不存在");
        }
        User user = userService.getCurrentUser(request);
        return Result.success(user);
    }

    /**
     * 根据标签查询用户
     *
     * @param tagList 标签列表
     * @return 用户列表
     */
    @GetMapping("/search/tags")
    public Result<List<User>> queryByTags(@RequestParam List<String> tagList) {
        if (CollectionUtils.isEmpty(tagList)) {
            return Result.error("标签为空");
        }
        List<User> userList = userService.queryByTags(tagList);
        return Result.success(userList);
    }

    /**
     * 修改用户信息
     *
     * @param user 当前登录用户
     * @return 修改是否成功
     */
    @PostMapping("/update")
    public Result<Boolean> updateUser(@RequestBody User user, HttpServletRequest request) {
        if (user == null) {
            return Result.error("用户不存在");
        }
        boolean isSuccess = userService.updateUser(user, request);
        return Result.success(isSuccess);
    }

    /**
     * 推荐用户-分页
     *
     * @param pageNum  页码
     * @param pageSize 每页数量
     * @return 用户列表
     */
    @GetMapping("/recommend")
    public Result<List<User>> recommendUsers(@RequestParam(defaultValue = "1") long pageNum,
                                             @RequestParam(defaultValue = "10") long pageSize,
                                             HttpServletRequest request) {
        if (pageNum <= 0 || pageSize <= 0) {
            return Result.error("参数错误");
        }
        List<User> list = userService.recommendUsers(pageNum, pageSize, request);
        return Result.success(list);
    }

    @PostMapping("/registerUser")
    public Result<Long> registerUser(@Validated @RequestBody UserLoginVO loginVO) {
        return userService.registerUser(loginVO);
    }
}
