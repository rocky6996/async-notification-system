package com.notification.apiservice.service;

import com.notification.apiservice.dto.JobRequest;
import com.notification.apiservice.model.Job;
import com.notification.apiservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final RedisTemplate<String, String> redisTemplate;

    private static final String QUEUE_NAME = "notification:jobs";

    public UUID submitJob(JobRequest request) {

        Job job = Job.builder()
                .type(request.getType())
                .payload(request.getPayload())
                .status("QUEUED")
                .retryCount(0)
                .priority(request.getPriority())
                .build();

        job = jobRepository.save(job);

        redisTemplate.opsForList()
                .leftPush(QUEUE_NAME, job.getJobId().toString());

        return job.getJobId();
    }
}
