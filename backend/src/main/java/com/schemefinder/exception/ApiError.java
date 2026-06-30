package com.schemefinder.exception;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * Standard shape for every error response, so the frontend can rely on
 * a predictable JSON structure no matter what went wrong.
 */
@Data
@AllArgsConstructor
public class ApiError {
    private LocalDateTime timestamp;
    private int status;
    private String message;
}
