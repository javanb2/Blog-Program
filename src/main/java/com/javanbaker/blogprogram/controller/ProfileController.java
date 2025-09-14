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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Controller
public class ProfileController {

    private PostService postService;
    private UserService userService;

    private Cloudinary cloudinary;



    @Autowired
    public ProfileController(PostService postService, UserService userService, Cloudinary cloudinary) {
        this.postService = postService;
        this.userService = userService;
        this.cloudinary = cloudinary;
    }

    @GetMapping("/profile")
    public String showProfile(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Authenticated name: " + auth.getName());

        User user = userService.findByUserName(auth.getName());
        if (user == null) {
            System.out.println("User not found");
            return "error";
        }
        System.out.println("User ID: " + user.getId());

        List<Post> usersPosts = postService.findByUserId(user.getId());
        System.out.println("Number of posts: " + usersPosts.size());

        model.addAttribute("userName", user.getUsername());

        model.addAttribute("postList", usersPosts);
        return "profile-home";
    }

    @GetMapping("/tempprof")
    public String showTemp(@RequestParam String query, Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("Authenticated name: " + auth.getName());

        User user = userService.findByUserName(auth.getName());
        List<Post> usersPosts = postService.findByUserId(user.getId());
        model.addAttribute("usersPosts", user.getUsername());

        model.addAttribute("postList", usersPosts);
        return "practice-page";

    }

    @GetMapping("/account")
    public String showAccount() {
        return "account";
    }

    @GetMapping("/aboutMe")
    public String showAboutMe(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUserName(auth.getName());

        model.addAttribute("user", user);

        return "about-me";
    }

    @PostMapping("/updateAboutMe")
    public String updateAboutMe(@ModelAttribute("user") User user) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            User authuser = userService.findByUserName(authentication.getName());
            authuser.setAboutMe(user.getAboutMe());
            System.out.println(user.toString());
            userService.update(authuser);
            return "confirm-update";
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    @GetMapping("/profilePicture")
    public String showProfilePic(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findByUserName(auth.getName());
        System.out.println("User found: " + user.getUsername());

        model.addAttribute("user", user);

        return "profile-picture";
    }

    @PostMapping("/updateProfilePic")
    public String updateProfilePic(@RequestParam("image") MultipartFile image) {
        try {
            if (image.isEmpty()) {
                System.out.println("Image is Empty");
                return "profile-picture";
            }
            System.out.println("Uploading image...");
            Map uploadResults = cloudinary.uploader().upload(image.getBytes(), ObjectUtils.emptyMap());
            String imageUrl = uploadResults.get("url").toString();

            System.out.println("Image uploaded. URL: " + imageUrl);
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            User user = userService.findByUserName(authentication.getName());
            user.setImageUrl(imageUrl);
            userService.update(user);
            return "successful-upload";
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
}
