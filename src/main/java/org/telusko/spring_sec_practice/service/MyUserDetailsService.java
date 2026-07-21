package org.telusko.spring_sec_practice.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.telusko.spring_sec_practice.model.UserPrincipal;
import org.telusko.spring_sec_practice.model.Users;
import org.telusko.spring_sec_practice.repo.Storage;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private Storage storage;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Users user=storage.findByUsername(username);

        if(user==null){
            System.out.println("User not found");
            throw new UsernameNotFoundException(username);
        }
        else {
            System.out.println("User found");
            return new UserPrincipal(user);
        }
    }
}
