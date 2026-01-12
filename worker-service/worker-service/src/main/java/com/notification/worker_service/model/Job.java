package com.notification.workerservice.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "jobs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue
    private UUID jobId;

    @Column(nullable = false)
    private String type;   // EMAIL, SMS

    @Column(nullable = false)
    private String status; // QUEUED, PROCESSING, SUCCESS, FAILED

    @Column(nullable = false)
    private int retryCount;

    @Column(columnDefinition = "TEXT")
    private String payload;

    private String priority;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
