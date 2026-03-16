package com.example.finance.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomUserDetailsService userDetailsService;


    @Override
    protected void doFilterInternal(

            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain

    ) throws ServletException, IOException {


        String header = request.getHeader("Authorization");


        try {

            if (header != null && header.startsWith("Bearer ")) {

                String token = header.substring(7);

                String email = jwtUtil.extractEmail(token);


                if (email != null &&
                        SecurityContextHolder.getContext().getAuthentication() == null) {


                    UserDetails userDetails =
                            userDetailsService.loadUserByUsername(email);


                    UsernamePasswordAuthenticationToken auth =
                            new UsernamePasswordAuthenticationToken(

                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()

                            );


                    SecurityContextHolder.getContext().setAuthentication(auth);

                }

            }


            filterChain.doFilter(request, response);

        }


        // ✅ TOKEN EXPIRED
        catch (ExpiredJwtException e) {

            response.setStatus(HttpStatus.UNAUTHORIZED.value());

            response.getWriter().write("Token expired. Please login again.");

        }


        // ✅ INVALID TOKEN
        catch (JwtException e) {

            response.setStatus(HttpStatus.UNAUTHORIZED.value());

            response.getWriter().write("Invalid token.");

        }

    }

}