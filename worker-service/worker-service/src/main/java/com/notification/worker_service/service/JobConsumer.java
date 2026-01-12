package com.notification.workerservice.service;

import com.notification.workerservice.model.Job;
import com.notification.workerservice.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class JobConsumer {

    private final RedisTemplate<String, String> redisTemplate;
    private final JobRepository jobRepository;

    private static final String QUEUE_NAME = "notification:jobs";

    @Scheduled(fixedDelay = 1000)
    public void consumeJob() {
        String jobId = redisTemplate.opsForList().rightPop(QUEUE_NAME);

        if (jobId == null) {
            return;
        }

        try {
            System.out.println("Processing job: " + jobId);

            Job job = jobRepository.findById(UUID.fromString(jobId))
                    .orElseThrow();

            job.setStatus("PROCESSING");
            jobRepository.save(job);

            Thread.sleep(2000); // simulate work

            job.setStatus("SUCCESS");
            jobRepository.save(job);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
