package com.zbc.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zbc.domain.dto.AddTeamDTO;
import com.zbc.domain.entity.Team;
import com.zbc.domain.entity.User;

public interface TeamService extends IService<Team> {

    /**
     * 创建队伍
     *
     * @param addTeamDTO  创建队伍的参数
     * @param currentUser 当前用户
     * @return 创建的队伍id
     */
    long addTeams(AddTeamDTO addTeamDTO, User currentUser);
}
