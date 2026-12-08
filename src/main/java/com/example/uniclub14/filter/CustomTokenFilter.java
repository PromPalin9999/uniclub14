package com.example.uniclub14.filter;


import com.example.uniclub14.utils.JwtUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CustomTokenFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String headerAuthor = request.getHeader("Authorization");


        if (headerAuthor != null && headerAuthor.startsWith("Bearer ")) {
            String token = headerAuthor.substring(7);
            String data = jwtUtils.decodeToken(token);
            if (data != null) {
                List<GrantedAuthority> list = new ArrayList<>();
                SimpleGrantedAuthority authority = new SimpleGrantedAuthority(data);
                list.add(authority);


                SecurityContext securityContext = SecurityContextHolder.getContext();
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken("", "", list);
                securityContext.setAuthentication(authentication);
            }

            System.out.println("Token : " + token);
        }
        filterChain.doFilter(request, response);


    }


}
