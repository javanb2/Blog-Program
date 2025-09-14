package com.javanbaker.blogprogram.controller;

import com.javanbaker.blogprogram.entity.User;
import com.javanbaker.blogprogram.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SearchController {
    private UserService userService;

    @Autowired
    public SearchController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/search")
    public String getSearch(@RequestParam(value = "query") String query, Model model) {
        User user = userService.findByUserName(query);
        if (user == null) {
            System.out.println("User not found");
            return "error";
        }
        model.addAttribute("user", user);
        return "search-results";
    }
}
