package com.schemefinder.service;

import com.schemefinder.dto.UserDTO;
import com.schemefinder.entity.User;
import com.schemefinder.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    /**
     * Saves a user profile (optional feature) so personalization could be
     * built on top later, e.g. "schemes for users like you".
     */
    public User saveUser(UserDTO dto) {
        User user = new User(null, dto.getName(), dto.getAge(), dto.getIncome(), dto.getCategory(), dto.getState());
        return userRepository.save(user);
    }
}
