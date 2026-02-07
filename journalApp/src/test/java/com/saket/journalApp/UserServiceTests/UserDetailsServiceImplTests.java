package com.saket.journalApp.UserServiceTests;

import com.saket.journalApp.entity.User;
import com.saket.journalApp.repository.UserRepository;
import com.saket.journalApp.service.UserDetailsServiceImpl;
import lombok.NonNull;
import org.bson.assertions.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Arrays;

import static org.mockito.Mockito.when;

public class UserDetailsServiceImplTests {

    @InjectMocks
    UserDetailsServiceImpl userDetailsService;

    @Mock
    UserRepository userRepository;

    @BeforeEach
    void setUp()
    {
        MockitoAnnotations.openMocks(this); //MockitoAnnotations.initMocks(this);
    }

    @Test
    void loadUserByUsernameTest()
    {
        User mockUser = new User("ram2","dflf");
        mockUser.setRoles(new ArrayList<>());

        when(userRepository.findByUserName(ArgumentMatchers.anyString())).thenReturn(mockUser);
        UserDetails user = userDetailsService.loadUserByUsername("ram2");
        Assertions.assertNotNull(user);
    }
}
