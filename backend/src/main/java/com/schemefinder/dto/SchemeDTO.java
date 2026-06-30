package com.schemefinder.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO returned to the frontend for scheme list/detail endpoints.
 * Keeping a separate DTO (instead of returning the Entity directly)
 * means we can change the database structure later without breaking
 * the API contract the frontend depends on.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SchemeDTO {
    private Long id;
    private String name;
    private String description;
    private String category;
    private String state;
    private Integer minAge;
    private Integer maxAge;
    private Double maxIncome;
    private String eligibilityCriteria;
}
