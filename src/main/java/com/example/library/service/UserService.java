package com.example.library.service;

import com.example.library.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserService {
    List<User> listUsers();
}
