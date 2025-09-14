package com.javanbaker.blogprogram.dao;

import com.javanbaker.blogprogram.entity.Post;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.Collections;
import java.util.List;

@Repository
public class PostDaoImpl implements PostDao{
    private EntityManager entityManager;

    @Autowired
    public PostDaoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Post> findAll() {
        TypedQuery<Post> query = entityManager.createQuery("from post", Post.class);
        return query.getResultList();
    }

    @Override
    @Transactional
    public void save(Post post) {
        entityManager.merge(post);
    }

    @Override
    public List<Post> findByUserId(Integer iD) {
        try {
            TypedQuery<Post> query = entityManager.createQuery("SELECT p FROM Post p WHERE p.userId= :id",
                    Post.class);
            query.setParameter("id", iD);
            return query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    @Override
    public Post findById(Integer id) {
        try {
            TypedQuery<Post> query = entityManager.createQuery("SELECT p FROM Post p WHERE p.id= :id",
                    Post.class);
            query.setParameter("id", id);
            return query.getSingleResult();
        } catch (NoResultException e) {
            e.printStackTrace();
            return null;
        }
        catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }
}
