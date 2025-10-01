package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.dto.UserDto;

@Mapper
public interface UserMapper {
	void insertUser(UserDto user);
	
	UserDto findByUsername(String username);
}
