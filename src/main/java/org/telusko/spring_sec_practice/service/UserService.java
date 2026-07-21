package org.telusko.spring_sec_practice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.telusko.spring_sec_practice.model.Users;
import org.telusko.spring_sec_practice.repo.Storage;

@Service
public class UserService {

    @Autowired
    private Storage storage;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTService jwtService;

    BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    public Users addUser(Users user)
    {
        user.setPassword(encoder.encode(user.getPassword()));
        return storage.save(user);
    }

    public String verify(Users user)
    {
        Authentication authentication =

            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));

        if(authentication.isAuthenticated())return jwtService.JwtToken(user.getUsername());

        return "Fail";
    }
}
