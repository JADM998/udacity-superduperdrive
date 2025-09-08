package com.udacity.jwdnd.course1.cloudstorage.controllers.home;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.udacity.jwdnd.course1.cloudstorage.constants.domain.home.ActiveTab;
import com.udacity.jwdnd.course1.cloudstorage.services.domain.home.HomeService;

import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequestMapping("/home")
public class HomeController {

    private final HomeService homeService;

    public HomeController(
        HomeService homeService
    ) {
        this.homeService = homeService;
    }

    @GetMapping
    public String getHomePage(Model model) {
        homeService.populateHomePage(model, ActiveTab.FILES);

        return "home";
    }
}
