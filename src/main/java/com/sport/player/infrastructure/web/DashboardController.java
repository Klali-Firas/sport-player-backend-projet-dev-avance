package com.sport.player.infrastructure.web;

import com.sport.player.application.dto.DashboardOverviewResponse;
import com.sport.player.application.dto.TeamRosterResponse;
import com.sport.player.application.service.DashboardQueryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/dashboard")
public class DashboardController {
    private final DashboardQueryService dashboardQueryService;

    public DashboardController(DashboardQueryService dashboardQueryService) {
        this.dashboardQueryService = dashboardQueryService;
    }

    @GetMapping("/overview")
    public DashboardOverviewResponse overview() {
        return dashboardQueryService.overview();
    }

    @GetMapping("/team-roster")
    public List<TeamRosterResponse> teamRoster() {
        return dashboardQueryService.teamRoster();
    }
}
