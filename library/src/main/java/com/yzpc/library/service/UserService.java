package com.yzpc.library.service;

import com.yzpc.library.dto.UserLoginDto;
import com.yzpc.library.entity.User;

import java.util.List;

public interface UserService {
    List<User> queryUserlist(User user);

    boolean checkExist(UserLoginDto user);

    void addUser(User user);

    void updateUser(User user);

    void deleteById(int userId);
}
