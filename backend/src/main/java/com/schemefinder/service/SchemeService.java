package com.schemefinder.service;

import com.schemefinder.dto.FilterRequestDTO;
import com.schemefinder.dto.SchemeDTO;
import com.schemefinder.entity.Scheme;
import com.schemefinder.exception.ResourceNotFoundException;
import com.schemefinder.repository.SchemeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer = where business logic lives. Controllers should stay
 * "thin" (just handle HTTP in/out) and delegate the real work here.
 * This also makes the logic unit-testable without spinning up a web server.
 */
@Service
@RequiredArgsConstructor // Lombok generates a constructor for the final field below (constructor injection)
public class SchemeService {

    private final SchemeRepository schemeRepository;

    public List<SchemeDTO> getAllSchemes() {
        return schemeRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public SchemeDTO getSchemeById(Long id) {
        Scheme scheme = schemeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found with id: " + id));
        return toDTO(scheme);
    }

    /**
     * Core eligibility-filtering logic. We normalize blank strings to null
     * so "no preference" selections from the frontend dropdown don't
     * accidentally exclude every scheme.
     */
    public List<SchemeDTO> filterSchemes(FilterRequestDTO request) {
        String state = blankToNull(request.getState());
        String category = blankToNull(request.getCategory());

        return schemeRepository
                .findEligibleSchemes(request.getAge(), request.getIncome(), state, category)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private String blankToNull(String value) {
        return (value == null || value.isBlank()) ? null : value;
    }

    // Converts Entity -> DTO so we never expose JPA entities directly over the API
    private SchemeDTO toDTO(Scheme s) {
        return new SchemeDTO(
                s.getId(),
                s.getName(),
                s.getDescription(),
                s.getCategory(),
                s.getState(),
                s.getMinAge(),
                s.getMaxAge(),
                s.getMaxIncome(),
                s.getEligibilityCriteria()
        );
    }
}
