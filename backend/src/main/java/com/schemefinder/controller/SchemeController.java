package com.schemefinder.controller;

import com.schemefinder.dto.FilterRequestDTO;
import com.schemefinder.dto.SchemeDTO;
import com.schemefinder.service.SchemeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller layer = the "front door" of the API.
 * Each method maps an HTTP request to a method call, and delegates the
 * actual work to the Service layer. No business logic should live here.
 *
 * @CrossOrigin allows our plain HTML/JS frontend (served from a different
 * origin/port, e.g. via Live Server on port 5500) to call this API.
 */
@RestController
@RequestMapping("/api/schemes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class SchemeController {

    private final SchemeService schemeService;

    // GET /api/schemes -> list every scheme
    @GetMapping
    public List<SchemeDTO> getAllSchemes() {
        return schemeService.getAllSchemes();
    }

    // GET /api/schemes/{id} -> single scheme details
    @GetMapping("/{id}")
    public SchemeDTO getSchemeById(@PathVariable Long id) {
        return schemeService.getSchemeById(id);
    }

    // POST /api/schemes/filter -> schemes the user is eligible for
    // @Valid triggers the Bean Validation rules defined on FilterRequestDTO
    @PostMapping("/filter")
    public List<SchemeDTO> filterSchemes(@Valid @RequestBody FilterRequestDTO request) {
        return schemeService.filterSchemes(request);
    }
}
