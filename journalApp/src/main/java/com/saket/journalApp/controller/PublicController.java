package com.saket.journalApp.controller;

import com.saket.journalApp.entity.User;
import com.saket.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    UserService userService;

    @GetMapping("/health-check")
    public String healthCheck()
    {
        return "OK";
    }

    @PostMapping("/create-user")
    public void saveUser(@RequestBody User user)
    {
        user.setRoles(Arrays.asList("USER"));
        userService.saveNewUser(user);
    }

}
