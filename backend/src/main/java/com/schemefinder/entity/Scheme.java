package com.schemefinder.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity = a Java class that maps 1:1 to a database table.
 * Hibernate (JPA implementation) uses this class to generate the
 * "schemes" table and to convert rows <-> Java objects automatically.
 */
@Entity
@Table(name = "schemes")
@Data                 // Lombok: auto-generates getters, setters, equals, hashCode, toString
@NoArgsConstructor     // Lombok: empty constructor (JPA requires this)
@AllArgsConstructor    // Lombok: constructor with all fields
public class Scheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-increment primary key
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String description;

    private String category; // e.g. "Education", "Health", "Agriculture"

    private String state;    // e.g. "Tamil Nadu", or "All" for central schemes

    @Column(name = "min_age")
    private Integer minAge;

    @Column(name = "max_age")
    private Integer maxAge;

    @Column(name = "max_income")
    private Double maxIncome;

    @Column(name = "eligibility_criteria", length = 3000)
    private String eligibilityCriteria;
}
