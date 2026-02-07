package com.saket.journalApp.service;

import com.saket.journalApp.entity.User;
import com.saket.journalApp.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserService {

    Logger logger = LoggerFactory.getLogger(UserService.class);

    @Autowired
    UserRepository userRepository;

    public static final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User findByUserName(String userName) {
        return userRepository.findByUserName(userName);
    }

    public List<User>  getAllUsers()
    {
        return userRepository.findAll();
    }

    public void saveUser(User user) {
        userRepository.save(user);
    }

    public void saveNewUser(User user) {
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            User save = userRepository.save(user);
        }
        catch (Exception e)
        {
            logger.error("Hahahaha Error for User {} : ",user.getUserName(),e);
            throw new RuntimeException("Error occurred : ",e);
        }
    }

    public void updateUser(User user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName = authentication.getName();
        User getUser = userRepository.findByUserName(userName);

        getUser.setUserName(user.getUserName());
        getUser.setPassword(user.getPassword());
        saveNewUser(getUser);
    }

    public void deleteByUserName() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
    }

}
