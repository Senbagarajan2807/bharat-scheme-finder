package com.schemefinder.repository;

import com.schemefinder.entity.Scheme;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Repository = the "database access" layer.
 * By extending JpaRepository, we automatically get methods like
 * findAll(), findById(), save(), delete() with NO implementation code needed -
 * Spring Data JPA generates them for us at runtime.
 *
 * We also define one custom query for the eligibility filter logic.
 */
public interface SchemeRepository extends JpaRepository<Scheme, Long> {

    /**
     * Returns schemes where:
     *  - the user's age falls within [min_age, max_age] (nulls in DB mean "no limit")
     *  - the user's income is <= max_income (null max_income means "no limit")
     *  - state matches OR the scheme is open to all states ("All")
     *  - category matches OR no category filter was supplied
     *
     * Using :param syntax with JPQL keeps this readable and safe from SQL injection.
     */
    @Query("SELECT s FROM Scheme s WHERE " +
           "(:age >= COALESCE(s.minAge, 0)) AND " +
           "(:age <= COALESCE(s.maxAge, 999)) AND " +
           "(:income <= COALESCE(s.maxIncome, 999999999)) AND " +
           "(:state IS NULL OR s.state = :state OR s.state = 'All') AND " +
           "(:category IS NULL OR s.category = :category)")
    List<Scheme> findEligibleSchemes(
            @Param("age") Integer age,
            @Param("income") Double income,
            @Param("state") String state,
            @Param("category") String category
    );
}
