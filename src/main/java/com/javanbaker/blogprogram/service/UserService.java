package com.javanbaker.blogprogram.service;

import com.javanbaker.blogprogram.user.WebUser;
import com.javanbaker.blogprogram.entity.User;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    User findByUserName(String userName);
    User findByUserId(Integer id);
    void save(WebUser user);

    void update(User user);
}
