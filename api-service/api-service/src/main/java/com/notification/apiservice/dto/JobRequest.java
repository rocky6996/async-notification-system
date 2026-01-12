package com.notification.apiservice.dto;

import jakarta.validation.constraints.NotNull;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class JobRequest {

    @NotBlank
    private String type;     // EMAIL, SMS

    @NotNull
    private String payload;  // JSON string

    private String priority; // HIGH, MEDIUM, LOW
}
