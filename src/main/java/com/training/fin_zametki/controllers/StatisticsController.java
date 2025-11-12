package com.training.fin_zametki.controllers;

import com.training.fin_zametki.models.dto.statistics.PeriodStatisticsRequest;
import com.training.fin_zametki.models.dto.statistics.StatisticsResponse;
import com.training.fin_zametki.services.StatisticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users/{userId}/statistics")
public class StatisticsController {

    private final StatisticsService statisticsService;

    @PostMapping
    public ResponseEntity<StatisticsResponse> getStatistics(
            @PathVariable("userId") Long userId,
            @RequestBody(required = false) PeriodStatisticsRequest period
    ) {
        StatisticsResponse response = statisticsService.getUserStatistics(userId,
                period != null ? period : new PeriodStatisticsRequest());
        return ResponseEntity.ok(response);
    }



}
