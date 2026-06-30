package com.schemefinder.controller;

import com.schemefinder.dto.UserDTO;
import com.schemefinder.entity.User;
import com.schemefinder.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * Optional endpoint: lets the frontend save a user's profile so it doesn't
 * have to be re-typed. Not required for the core search/filter flow.
 */
@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@Valid @RequestBody UserDTO dto) {
        return userService.saveUser(dto);
    }
}
