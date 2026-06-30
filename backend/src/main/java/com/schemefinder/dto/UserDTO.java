package com.schemefinder.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Age is required")
    @Min(0)
    private Integer age;

    @NotNull(message = "Income is required")
    @Min(0)
    private Double income;

    private String category;
    private String state;
}
