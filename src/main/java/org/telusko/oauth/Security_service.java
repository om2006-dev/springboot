package org.telusko.oauth;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Service;

import java.net.http.HttpRequest;

@Service
public class Security_service {

    @Bean
  public SecurityFilterChain security(HttpSecurity http)throws Exception
  {
      http.authorizeHttpRequests(auth->auth.anyRequest().authenticated());
      http.oauth2Login(Customizer.withDefaults());
      return http.build();
  }
}
