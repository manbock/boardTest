package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDto;
import com.example.demo.mapper.UserMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;

    public void register(UserDto userdto) {
        userMapper.insertUser(userdto);
    }

    public UserDto login(String username, String password) {
        UserDto userdto = userMapper.findByUsername(username);
        if (userdto != null && userdto.getPassword().equals(password)) {
            return userdto;
        }
        return null;
    }
}

