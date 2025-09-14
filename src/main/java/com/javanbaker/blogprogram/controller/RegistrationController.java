package com.javanbaker.blogprogram.controller;

import com.javanbaker.blogprogram.user.WebUser;
import com.javanbaker.blogprogram.entity.User;
import com.javanbaker.blogprogram.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import java.util.logging.Logger;

@Controller
@RequestMapping("/register")
public class RegistrationController {
    private Logger logger = Logger.getLogger(getClass().getName());
    private UserService userService;
    @Autowired
    public RegistrationController(UserService userService) {
        this.userService = userService;
    }
    @InitBinder
    public void initBinder(WebDataBinder dataBinder) {
        StringTrimmerEditor stringTrimmerEditor = new StringTrimmerEditor(true);
        dataBinder.registerCustomEditor(String.class, stringTrimmerEditor);
    }

    @GetMapping("/showRegistrationForm")
    public String showMyLoginPage(Model model) {
        model.addAttribute("webUser", new WebUser());
        return "registration-form";
    }

    @PostMapping("/processRegistrationForm")
    public String processRegistrationForm(@Valid @ModelAttribute("webUser") WebUser webUser, BindingResult bindingResult,
                                          HttpSession session, Model model) {
        String userName = webUser.getUserName();
        logger.info("Processing Registration form for: " + userName);
        if (bindingResult.hasErrors()) {
            return "registration-form";
        }

        User existing = userService.findByUserName(userName);
        if(existing != null) {
            model.addAttribute("webUser", new WebUser());
            model.addAttribute("registrationError", "User name already exists.");

            logger.warning("User name already exists.");
            return "registration-form";
        }

        userService.save(webUser);
        logger.info("Successfully created user: " + userName);
        session.setAttribute("user", webUser);
        return "registration-confirmation";
    }
}
