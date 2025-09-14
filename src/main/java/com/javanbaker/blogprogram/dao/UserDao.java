package com.javanbaker.blogprogram.dao;

import com.javanbaker.blogprogram.entity.User;

public interface UserDao {
    User findByUserName(String userName);
    void save(User user);

    void update(User user);

    User findByUserId(Integer id);
}
