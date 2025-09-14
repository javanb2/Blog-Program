package com.javanbaker.blogprogram.service;

import com.javanbaker.blogprogram.dao.PostDaoImpl;
import com.javanbaker.blogprogram.entity.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService{
    private PostDaoImpl postDao;

    @Autowired
    public PostServiceImpl(PostDaoImpl postDao) {
        this.postDao = postDao;
    }

    @Override
    public List<Post> findAll() {
        List<Post> list = postDao.findAll();
        return list;
    }

    @Override
    public void save(Post post) {
        postDao.save(post);
    }

    @Override
    public List<Post> findByUserId(Integer userId) {
        return postDao.findByUserId(userId);
    }

    @Override
    public Post findById(Integer id) {
        return postDao.findById(id);
    }
}
