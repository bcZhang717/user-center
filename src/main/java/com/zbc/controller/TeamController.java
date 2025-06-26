package com.zbc.controller;

import com.zbc.domain.dto.AddTeamDTO;
import com.zbc.domain.entity.User;
import com.zbc.domain.response.Result;
import com.zbc.service.TeamService;
import com.zbc.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/team")
public class TeamController {
    @Resource
    private TeamService teamService;
    @Resource
    private UserService userService;

    /**
     * 创建队伍
     *
     * @param addTeamDTO 创建队伍的参数
     * @param request    当前登录用户
     * @return 创建成功的队伍id
     */
    @PostMapping("/add")
    public Result<Long> addTeam(@RequestBody AddTeamDTO addTeamDTO, HttpServletRequest request) {
        if (addTeamDTO == null) {
            return Result.error("参数为空");
        }
        User currentUser = userService.getCurrentUser(request);
        long teamId = teamService.addTeams(addTeamDTO, currentUser);
        return Result.success(teamId);
    }

}
