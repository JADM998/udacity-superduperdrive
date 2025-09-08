package com.udacity.jwdnd.course1.cloudstorage.services;

import java.security.SecureRandom;
import java.util.Base64;
import java.util.Objects;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.mappers.UserMapper;
import com.udacity.jwdnd.course1.cloudstorage.models.User;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final HashService hashService;

    public UserService (
        UserMapper userMapper,
        HashService hashService
    ){
        this.userMapper = userMapper;
        this.hashService = hashService;
    }

    public User getUser(String username){
        return this.userMapper.getUser(username);
    }

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        if(Objects.isNull(username)) return null;

        return getUser(username);
    }

    public boolean isUsernameAvailable(String username){
        return this.userMapper.getUser(username) == null;
    }

    public int createUser(User user){
        var random = new SecureRandom();
        var salt = new byte[16];
        random.nextBytes(salt);
        var encodedSalt = Base64.getEncoder().encodeToString(salt);
        String hashedPassword = hashService.getHashedValue(user.getPassword(), encodedSalt);
    
        System.out.println("Creating user in database");
        User insertedUser = new User(
            user.getUserId(), user.getUsername(), encodedSalt, 
            hashedPassword, user.getFirstname(), user.getLastname()
        );
        int rowsAffected = userMapper.insert(insertedUser);
        System.out.println("Inserted users: " + rowsAffected);
        return rowsAffected;
    }
}
