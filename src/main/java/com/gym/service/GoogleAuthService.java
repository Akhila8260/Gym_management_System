package com.gym.service;

import org.springframework.stereotype.Service;

import com.gym.entity.User;
import com.gym.enums.Provider;
import com.gym.enums.RoleName;
import com.gym.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GoogleAuthService {

    private final UserRepository userRepository;

    public User processGoogleLogin(String email, String name) {

        return userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setEmail(email);
                    newUser.setName(name);
                    newUser.setRole(RoleName.USER);
                    newUser.setProvider(Provider.GOOGLE);
                    newUser.setActive(true);

                    return userRepository.save(newUser);
                });
    }
}