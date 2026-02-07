package com.saket.journalApp.controller;

import com.saket.journalApp.entity.User;
import com.saket.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;

//    @GetMapping("/username")
//    public User findByUserName(@PathVariable String username)
//    {
//        return userService.findByUserName(username);
//    }

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user)
    {
        userService.updateUser(user);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteByUserName()
    {
        userService.deleteByUserName();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
