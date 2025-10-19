package com.akshar.planticketbooking.srevices;

import com.akshar.planticketbooking.models.User;

public interface UserService {

    void registerUser(User user);

    void deleteUser(Long userId);

}
