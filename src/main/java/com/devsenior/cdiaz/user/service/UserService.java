package com.devsenior.cdiaz.user.service;

import java.util.List;

import com.devsenior.cdiaz.user.model.dto.UserRequest;
import com.devsenior.cdiaz.user.model.dto.UserResponse;

public interface UserService {
    UserResponse save(UserRequest user);

    List<UserResponse> getAll();

    UserResponse getById(String id);

    void delete(String id);

    UserResponse getByUsername(String username);

}
