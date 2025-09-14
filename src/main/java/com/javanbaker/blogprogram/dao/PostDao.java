package com.javanbaker.blogprogram.dao;

import com.javanbaker.blogprogram.entity.Post;

import java.util.List;

public interface PostDao {
    List<Post> findAll();
    void save(Post post);

    List<Post> findByUserId(Integer iD);
    Post findById(Integer id);
}
