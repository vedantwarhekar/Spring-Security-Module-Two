package com.secritytwo.springsecurity.controller;

import com.secritytwo.springsecurity.cache.AppCache;
import com.secritytwo.springsecurity.entity.User;
import com.secritytwo.springsecurity.repository.UserRepository;
import com.secritytwo.springsecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AppCache appCache;

    @GetMapping("/health-check")
    public String healthCheck() {
        return "Ok";
    }

    @PostMapping("/create-user")
    public void createUser(@RequestBody User user) {
        if (user.getJournalEntries() == null) {
            user.setJournalEntries(new ArrayList<>());
        }
        userService.saveNewUser(user);
    }

    @GetMapping("clear-app-cache")
    public void clearAppCache() {
        appCache.init();
    }
}
