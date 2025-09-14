package com.javanbaker.blogprogram.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table(name = "post")
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;
    @Column(name = "title")
    private String title;
    @Column(name = "post_content")
    private String blogPost;
    @Column(name = "user_id")
    private Integer userId;
    @Column(name = "published_date")
    private LocalDate publishedDate;

    @Column(name = "image_url")
    private String imageUrl;

    public Post() {
    }

    public Post(String title, String blogPost, Integer userId, LocalDate publishedDate) {
        this.title = title;
        this.blogPost = blogPost;
        this.userId = userId;
        this.publishedDate = publishedDate;
    }

    public Post(Integer id, String title, String blogPost, Integer userId, LocalDate publishedDate) {
        this.id = id;
        this.title = title;
        this.blogPost = blogPost;
        this.userId = userId;
        this.publishedDate = publishedDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBlogPost() {
        return blogPost;
    }

    public void setBlogPost(String blogPost) {
        this.blogPost = blogPost;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public LocalDate getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(LocalDate datePostCreated) {
        this.publishedDate = datePostCreated;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", blogPost='" + blogPost + '\'' +
                ", userId=" + userId +
                ", publishedDate=" + publishedDate +
                '}';
    }
}
