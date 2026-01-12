package com.notification.apiservice.controller;

import com.notification.apiservice.dto.JobRequest;
import com.notification.apiservice.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @PostMapping
    public ResponseEntity<?> createJob(@Valid @RequestBody JobRequest request) {
        UUID jobId = jobService.submitJob(request);
        return ResponseEntity.ok(
                Map.of("jobId", jobId, "status", "QUEUED")
        );
    }
}
