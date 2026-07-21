package org.telusko.spring_sec_practice.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.telusko.spring_sec_practice.model.Users;
import org.telusko.spring_sec_practice.service.UserService;

@RestController
public class controllerrr {

    @Autowired
    private UserService userService;

    @GetMapping("/get_csrf_token")
    public CsrfToken token_get(HttpServletRequest request) {

        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/")
    public String post()
    {
        return "post";
    }

    @GetMapping("/")
    public String get(HttpServletRequest request)
    {
        return request.getSession().getId();
    }

    @PostMapping("/register")
    public String register(@RequestBody Users user)
    {
        userService.addUser(user);
        return "success";
    }

    @PostMapping("/login")
    public String login(@RequestBody Users user)
    {
        return userService.verify(user);
    }
}
