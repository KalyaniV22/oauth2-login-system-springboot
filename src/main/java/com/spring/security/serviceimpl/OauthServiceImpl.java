package com.spring.security.serviceimpl;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.spring.security.entity.User;
import com.spring.security.repository.OauthRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class OauthServiceImpl implements AuthenticationSuccessHandler {

    @Autowired
    private OauthRepository repo;

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException {

        OAuth2AuthenticationToken token = (OAuth2AuthenticationToken) authentication;

        OAuth2User user = token.getPrincipal();

        String email = user.getAttribute("email");
        String name = user.getAttribute("name");

        User appUser = repo.findByEmail(email).orElse(new User());

        appUser.setEmail(email);
        appUser.setName(name);

        repo.save(appUser);       
        response.sendRedirect("/login");
    }
}