package com.spring.security.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import com.spring.security.serviceimpl.OauthServiceImpl;

@Configuration
public class SecurityConfig {
    @Autowired
    private OauthServiceImpl handler;


	@Bean
	public SecurityFilterChain SecurityConfig(HttpSecurity http) throws Exception{
		
		http.authorizeHttpRequests((req)->req.requestMatchers("/registration")
			.permitAll()
			.anyRequest().authenticated())
        .oauth2Login(oauth -> oauth
                .successHandler(handler)
            );

		return http.build();
	}

}
