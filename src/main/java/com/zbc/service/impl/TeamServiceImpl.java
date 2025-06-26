package com.zbc.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zbc.domain.dto.AddTeamDTO;
import com.zbc.domain.entity.Team;
import com.zbc.domain.entity.User;
import com.zbc.domain.entity.UserTeam;
import com.zbc.exception.BusinessException;
import com.zbc.mapper.TeamMapper;
import com.zbc.service.TeamService;
import com.zbc.service.UserTeamService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

import static com.zbc.enums.ExceptionEnum.*;

@Service
public class TeamServiceImpl extends ServiceImpl<TeamMapper, Team> implements TeamService {

    @Resource
    private UserTeamService userTeamService;

    @Override
    public long addTeams(AddTeamDTO addTeamDTO, User currentUser) {
        // 1. 参数健壮性校验
        if (addTeamDTO == null) {
            throw new BusinessException(PARAMS_ERROR);
        }
        // 2. 用户是否登录,未登录不允许创建
        if (currentUser == null) {
            throw new BusinessException(USER_NOT_LOGIN_ERROR);
        }
        // 3. 队伍人数 > 1, < 20
        int maxNum = Optional.ofNullable(addTeamDTO.getMaxNum()).orElse(0);
        if (maxNum < 1 || maxNum > 20) {
            throw new BusinessException(TEAM_NUM_ERROR);
        }
        // 4. 队伍标题 <= 20
        String teamTitle = Optional.ofNullable(addTeamDTO.getName()).orElse("0");
        if (teamTitle.length() > 20 || StrUtil.isBlank(teamTitle)) {
            throw new BusinessException(TEAM_TITLE_ERROR);
        }
        // 5. 队伍描述 <= 512
        String teamDesc = Optional.ofNullable(addTeamDTO.getDescription()).orElse("");
        if (teamDesc.length() > 512 || StrUtil.isBlank(teamDesc)) {
            throw new BusinessException(TEAM_DESC_ERROR);
        }
        // 6. 队伍状态 0 正常 1 私有 2 满
        int status = Optional.ofNullable(addTeamDTO.getStatus()).orElse(0);
        if (status != 0 && status != 1 && status != 2) {
            throw new BusinessException(TEAM_STATUS_ERROR);
        }
        // 状态是2,需要有密码,密码 <= 32
        if (status == 2) {
            String password = addTeamDTO.getPassword();
            if (StrUtil.isBlank(password) || password.length() > 32) {
                throw new BusinessException(TEAM_PASSWORD_ERROR);
            }
        }
        // 7. 队伍超时时间 > 当前时间
        Date expireTime = addTeamDTO.getExpireTime();
        if (new Date().after(expireTime)) {
            throw new BusinessException(TEAM_EXPIRE_TIME_ERROR);
        }
        // 8. 最多创建5个队伍
        QueryWrapper<Team> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", currentUser.getId());
        long count = this.count(wrapper);
        if (count >= 5) {
            throw new BusinessException(TEAM_NUM_ERROR);
        }
        // 9. 创建成功,插入队伍信息到队伍表
        boolean save = this.save(new Team());
        if (!save) {
            throw new BusinessException(TEAM_EXPIRE_TIME_ERROR);
        }
        // 10. 创建成功,插入用户-队伍关系到关系表
        boolean saved = userTeamService.save(new UserTeam());
        if (!saved) {
            throw new BusinessException(TEAM_EXPIRE_TIME_ERROR);
        }
        BeanUtil.copyProperties(addTeamDTO, new Team());
        return new Team().getId();
    }
}




