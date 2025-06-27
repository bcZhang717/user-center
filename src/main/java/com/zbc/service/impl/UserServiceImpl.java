package com.zbc.service.impl;


import cn.hutool.core.util.BooleanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zbc.domain.entity.User;
import com.zbc.domain.response.Result;
import com.zbc.domain.vo.UserLoginVO;
import com.zbc.exception.BusinessException;
import com.zbc.service.UserService;
import com.zbc.mapper.UserMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.DigestUtils;

import java.util.*;
import java.util.concurrent.TimeUnit;

import static com.zbc.constant.UserConstants.*;
import static com.zbc.enums.ExceptionEnum.*;


@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Resource
    private UserMapper userMapper;
    @Autowired
    private StringRedisTemplate redisTemplate;

    /**
     * 用户注册
     */
    @Override
    public Long userRegister(String account, String password, String checkPassword, String planetNo) {
        // 参数健壮性检测
        if (StrUtil.hasBlank(account, password, checkPassword, planetNo)) {
            throw new BusinessException(PARAMS_ERROR);
        }
        // 账号的长度至少6位
        if (account.length() < 4) {
            throw new BusinessException(ACCOUNT_LENGTH_ERROR);
        }
        // 账号不能包含特殊字符(空格、符号等),只允许大小写字母和数字
        if (!account.matches("^[a-zA-Z0-9_]+$")) {
            throw new BusinessException(ACCOUNT_CONTAINS_SPECIAL_CHARACTERS_ERROR);
        }
        // 密码至少8位
        if (password.length() < 8 || checkPassword.length() < 8) {
            throw new BusinessException(PASSWORD_LENGTH_ERROR);
        }
        // 二次密码与密码一致
        if (!password.equals(checkPassword)) {
            throw new BusinessException(PASSWORD_INCONSISTENT_ERROR);
        }
        // 账号不能重复
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("account", account);
        long count1 = this.count(wrapper);
        if (count1 > 0) {
            throw new BusinessException(ACCOUNT_DUPLICATE_ERROR);
        }
        // 星球编号不能重复
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("planet_no", planetNo);
        long count2 = this.count(queryWrapper);
        if (count2 > 0) {
            throw new BusinessException(PLANET_NO_DUPLICATE_ERROR);
        }
        // 密码加密
        String newPassword = DigestUtils.md5DigestAsHex((LOGO + password).getBytes());
        // 插入数据
        // User user = User.builder().account(account).password(newPassword).build();
        User user = new User();
        user.setAccount(account);
        user.setPassword(newPassword);
        user.setPlanetNo(planetNo);
        boolean isSaved = this.save(user);
        if (BooleanUtil.isFalse(isSaved)) {
            throw new BusinessException(USER_FAILED_SAVE_ERROR);
        }
        // 返回用户id
        return user.getId();
    }

    /**
     * 用户登录
     */
    @Override
    public User userLogin(String account, String password, HttpServletRequest request) {
        // 参数健壮性检测
        if (StrUtil.hasBlank(account, password)) {
            throw new BusinessException(PARAMS_ERROR);
        }
        // 账号的长度至少6位
        if (account.length() < 4) {
            throw new BusinessException(ACCOUNT_LENGTH_ERROR);
        }
        // 账号不能包含特殊字符(空格、符号等),只允许大小写字母和数字
        if (!account.matches("^[a-zA-Z0-9_]+$")) {
            throw new BusinessException(ACCOUNT_CONTAINS_SPECIAL_CHARACTERS_ERROR);
        }
        // 密码至少8位
        if (password.length() < 8) {
            throw new BusinessException(PASSWORD_LENGTH_ERROR);
        }
        // 密码加密
        String newPassword = DigestUtils.md5DigestAsHex((LOGO + password).getBytes());
        // 查询用户是否存在
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("account", account).eq("password", newPassword);
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            throw new BusinessException(USER_NOT_EXIST_ERROR);
        }
        // 用户存在,脱敏用户信息,返回
        User newUser = getClearUser(user);
        // 记录用户的登录信息
        request.getSession().setAttribute(USER_LOGIN_STATE, newUser);
        return newUser;
    }

    /**
     * 用户脱敏
     */
    @Override
    public User getClearUser(User originUser) {
        User newUser = new User();
        newUser.setId(originUser.getId());
        newUser.setUsername(originUser.getUsername());
        newUser.setAvatar(originUser.getAvatar());
        newUser.setAccount(originUser.getAccount());
        newUser.setGender(originUser.getGender());
        newUser.setPhone(originUser.getPhone());
        newUser.setEmail(originUser.getEmail());
        newUser.setStatus(originUser.getStatus());
        newUser.setPlanetNo(originUser.getPlanetNo());
        newUser.setRole(originUser.getRole());
        newUser.setCreateTime(originUser.getCreateTime());
        newUser.setTags(originUser.getTags());
        return newUser;
    }

    /**
     * 根据用户名查询用户
     */
    @Override
    public List<User> queryByUsername(String username, HttpServletRequest request) {
        // 查看用户身份是否为admin
        boolean admin = isAdmin(request);
        if (BooleanUtil.isFalse(admin)) {
            throw new BusinessException(USER_NOT_ADMIN_ERROR);
        }
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.like("username", username);
        List<User> list = this.list(wrapper);
        // 用户信息脱敏,不展示密码
        return list.stream().peek(i -> i.setPassword(null)).toList();
    }

    /**
     * 删除用户
     */
    @Override
    public Boolean deleteById(Long id, HttpServletRequest request) {
        boolean admin = isAdmin(request);
        if (BooleanUtil.isFalse(admin)) {
            throw new BusinessException(USER_NOT_ADMIN_ERROR);
        }
        boolean result = this.removeById(id);
        if (BooleanUtil.isFalse(result)) {
            return null;
        }
        return true;
    }

    /**
     * 判断用户是否为管理员
     */
    @Override
    public boolean isAdmin(HttpServletRequest request) {
        Object userRole = request.getSession().getAttribute(USER_LOGIN_STATE);
        User user = (User) userRole;
        return user != null && user.getRole() == ADMIN_ROLE;
    }

    /**
     * 用户注销
     */
    @Override
    public Boolean userLogout(HttpServletRequest request) {
        // 判断是否有权限
        boolean isAdmin = isAdmin(request);
        if (BooleanUtil.isFalse(isAdmin)) {
            throw new BusinessException(USER_NOT_ADMIN_ERROR);
        }
        // 移除登录态信息
        request.getSession().removeAttribute(USER_LOGIN_STATE);
        return true;
    }

    /**
     * 获取当前登录用户
     */
    @Override
    public User getCurrentUser(HttpServletRequest request) {
        if (request == null) {
            throw new BusinessException(PARAMS_ERROR);
        }
        Object userObj = request.getSession().getAttribute(USER_LOGIN_STATE);
        User user = (User) userObj;
        if (user == null || user.getStatus() != DEFAULT_STATUS) {
            throw new BusinessException(USER_NOT_EXIST_OR_USER_STATUS_LOCKED_ERROR);
        }
        User newUser = this.getById(user.getId());
        return this.getClearUser(newUser);
    }

    /**
     * 根据标签查询用户
     */
    @Override
    public List<User> queryByTags(List<String> tagsList) {
        if (CollectionUtils.isEmpty(tagsList)) {
            throw new BusinessException(PARAMS_ERROR);
        }
        // 1. 先查询所有用户,再集中处理
        List<User> userList = userMapper.selectList(null);
        if (CollectionUtils.isEmpty(userList)) {
            throw new BusinessException(USER_NOT_EXIST_ERROR);
        }
        return userList.stream().filter(user -> {
            String tags = user.getTags();
            if (StrUtil.isBlank(tags)) {
                return false;
            }
            List<String> list = JSONUtil.toList(tags, String.class);
            Set<String> set = new HashSet<>(list);
            for (String s : tagsList) {
                if (!set.contains(s)) {
                    return false;
                }
            }
            return true;
        }).map(this::getClearUser).toList();
    }

    /**
     * 更新用户信息
     */
    @Transactional
    @Override
    public boolean updateUser(User user, HttpServletRequest request) {
        if (user == null) {
            throw new BusinessException(USER_LOGIN_ERROR);
        }
        boolean isAdmin = isAdmin(request);

        // 1. 管理员 ---> 更改任意用户信息
        if (BooleanUtil.isTrue(isAdmin)) {
            Long userId = user.getId(); // 获取当前用户id
            if (userId == null || userId <= 0) {
                throw new BusinessException(USER_NOT_EXIST_ERROR);
            }
            User userLogin = userMapper.selectById(userId);
            userMapper.updateById(userLogin);
        } else { // 2. 非管理员 ---> 更改自己的信息
            User currentUser = getCurrentUser(request);
            if (currentUser == null) {
                throw new BusinessException(USER_NOT_EXIST_ERROR);
            }
            if (!currentUser.getId().equals(user.getId())) {
                throw new BusinessException(PARAMS_ERROR);
            }
            userMapper.updateById(currentUser);
        }
        return true;
    }

    /**
     * 推荐用户
     */
    @Override
    public List<User> recommendUsers(long pageNum, long pageSize, HttpServletRequest request) {
        if (pageNum <= 0 || pageSize <= 0) {
            throw new BusinessException(PARAMS_ERROR);
        }
        User currentUser = getCurrentUser(request);
        Long userId = currentUser.getId();
        // 1. 先查询redis
        final String key = "recommend:user:" + userId;
        String userStr = redisTemplate.opsForValue().get(key);
        if (StrUtil.isNotBlank(userStr)) {
            // 信息存在于redis,写出
            List<User> list = JSONUtil.toList(userStr, User.class);
            return list.stream().map(this::getClearUser).toList();
        }
        // 2. redis没有,查询数据库
        List<User> userList = userMapper.selectList(new Page<>(pageNum, pageSize), null);
        if (CollectionUtils.isEmpty(userList)) {
            throw new BusinessException(USER_NOT_EXIST_ERROR);
        }
        // 3. 查询数据库之后写入redis
        String jsonStr = JSONUtil.toJsonStr(userList);
        redisTemplate.opsForValue().set(key, jsonStr, 250, TimeUnit.SECONDS);
        return userList.stream().map(this::getClearUser).toList();
    }

    @Override
    public Result<Long> registerUser(UserLoginVO loginVO) {
        return null;
    }
}





