package com.udacity.jwdnd.course1.cloudstorage.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.udacity.jwdnd.course1.cloudstorage.models.User;
import com.udacity.jwdnd.course1.cloudstorage.services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/signup")
public class SignupController {

    private UserService userService;

    public SignupController(
        UserService userService
    ){
        this.userService = userService;
    }

    @GetMapping
    public String getSignupPage(){
        return "signup";
    }

    @PostMapping
    public String processSignup(@ModelAttribute User user, Model model, HttpSession session){
        System.out.println("Trying to signup user " + user.getUsername());

        if(!userService.isUsernameAvailable(user.getUsername())){
            return withError("Username is already taken", model);
        }

        try{
            System.out.println("Attempting to create user");
            int affectedRows = userService.createUser(user);
            if(affectedRows == 0){
                return withError("User could not be created", model);
            }
        }catch(RuntimeException error){
            System.err.println(error.getMessage());
            return withError("Internal server error", model);
        }
        
        System.out.println("Finished signup process");
        model.addAttribute("signupSuccess", true);
        session.setAttribute("signupSuccess", true);
        return "redirect:/login";
    }

    private String withError(String errorMessage, Model model){
        System.err.println(errorMessage);
        model.addAttribute("signupError", errorMessage);
        return "signup";
    }
}
