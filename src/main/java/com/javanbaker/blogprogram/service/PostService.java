package com.javanbaker.blogprogram.service;

import com.javanbaker.blogprogram.entity.Post;

import java.util.List;

public interface PostService {
    List<Post> findAll();
    void save(Post post);
    List<Post> findByUserId(Integer userId);
    Post findById(Integer id);
}
