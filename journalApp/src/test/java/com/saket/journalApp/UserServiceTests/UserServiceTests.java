package com.saket.journalApp.UserServiceTests;


import com.saket.journalApp.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

@SpringBootTest
public class UserServiceTests {

    @Autowired
    UserService userService;

    @Test
    public void testGetAllUsers()
    {
        Assert.notNull(userService.getAllUsers(),"it should not be null");
    }

}
