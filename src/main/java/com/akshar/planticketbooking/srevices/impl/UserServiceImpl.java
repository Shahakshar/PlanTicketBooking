package com.akshar.planticketbooking.srevices.impl;

import com.akshar.planticketbooking.models.User;
import com.akshar.planticketbooking.respositories.UserRepository;
import com.akshar.planticketbooking.srevices.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void registerUser(User user) {

        userRepository.save(user);

    }

    @Override
    public void deleteUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new IllegalArgumentException("User with ID " + userId + " does not exist.");
        }

        userRepository.deleteById(userId);
    }
}
