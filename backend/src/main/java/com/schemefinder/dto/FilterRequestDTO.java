package com.schemefinder.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * DTO that captures what the user submits in the "find schemes for me" form.
 * Bean Validation annotations (@NotNull, @Min) automatically reject bad
 * input before it ever reaches our business logic.
 */
@Data
public class FilterRequestDTO {

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "Age cannot be negative")
    private Integer age;

    @NotNull(message = "Income is required")
    @Min(value = 0, message = "Income cannot be negative")
    private Double income;

    // Optional filters - if not provided, we don't filter by them
    private String category;
    private String state;
}
