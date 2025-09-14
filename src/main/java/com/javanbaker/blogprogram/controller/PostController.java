package com.javanbaker.blogprogram.controller;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.javanbaker.blogprogram.entity.Post;
import com.javanbaker.blogprogram.entity.User;
import com.javanbaker.blogprogram.service.PostService;
import com.javanbaker.blogprogram.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
public class PostController {
    private PostService postService;
    private UserService userService;
    private Cloudinary cloudinary;

    @Autowired
    public PostController(PostService postService, UserService userService, Cloudinary cloudinary) {
        this.postService = postService;
        this.userService = userService;
        this.cloudinary = cloudinary;
    }

    @GetMapping("/createPost")
    public String createPost(Model model) {
        Post post = new Post();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUserName(auth.getName());
        LocalDate date = LocalDate.now();
        //System.out.println(user.getUsername() + date.toString());
        post.setUserId((Integer) user.getId());
        post.setPublishedDate(date);
        model.addAttribute("post", post);
        return "create-post";
    }

    @PostMapping("/processPost")
    public String postBlog(@ModelAttribute("post") Post post, @RequestParam("image") MultipartFile image) {
        try {
            if (image.isEmpty()) {
                System.out.println("Image is empty");
                return "post-blog";
            }
            System.out.println("Uploading image...");
            Map uploadResult = cloudinary.uploader().upload(image.getBytes(), ObjectUtils.emptyMap());
            String imageUrl = uploadResult.get("url").toString();

            System.out.println("Image uploaded. URL: " + imageUrl);
            post.setImageUrl(imageUrl);
            postService.save(post);
            System.out.println("Post saved successfully");

            return "post-blog";
        } catch (IOException e) {
            System.out.println("IOException: " + e.getMessage());
            e.printStackTrace();
            return "error";
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            e.printStackTrace();
            return "error";
        }
    }

    @GetMapping("/loadProfile")
    public String loadProfile(Model model) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            User user = userService.findByUserName(auth.getName());

            List<Post> postList = postService.findByUserId(user.getId());
            model.addAttribute("postList", postList);

            return "post";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    @GetMapping("/post/{postId}")
    public String loadPost(@PathVariable Integer postId, Model model) {
        try {
            Post post = postService.findById(postId);
            model.addAttribute("post", post);

            User user = userService.findByUserId(post.getUserId());
            model.addAttribute("user", user);

            return "selected-post";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }
}
