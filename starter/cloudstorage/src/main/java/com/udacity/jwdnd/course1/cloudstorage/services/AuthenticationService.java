package com.udacity.jwdnd.course1.cloudstorage.services;

import java.util.ArrayList;
import java.util.Objects;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.udacity.jwdnd.course1.cloudstorage.models.User;

@Service
public class AuthenticationService implements AuthenticationProvider {
    private final UserService userService;
    private final HashService hashService;

    public AuthenticationService(
        UserService userService,
        HashService hashService
    ){
        this.userService = userService;
        this.hashService = hashService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        
        String username = authentication.getName();
        String password = authentication.getCredentials().toString();

        System.out.println("Trying to authenticate user " + username);

        User user = userService.getUser(username);
        if(Objects.isNull(user)) {
            System.err.println("User does not exists");
            return null;
        };

        String hashedPassword = hashService.getHashedValue(password, user.getSalt());
        if(!user.getPassword().equals(hashedPassword)) {
            System.err.println("Password credentials did not match");
            return null;
        };

        System.out.println("User " + username + " authenticated");
        return new UsernamePasswordAuthenticationToken(username, password, new ArrayList<>());
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.equals(UsernamePasswordAuthenticationToken.class);
    }

}
