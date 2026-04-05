package com.saikiran.financedashboard.auth.config;


import com.saikiran.financedashboard.auth.service.CustomUserDetailsService;
import com.saikiran.financedashboard.auth.service.JWTService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
//
//@Component
//public class JwtFilter extends OncePerRequestFilter {
//
//    private JWTService jwtService;
//    ApplicationContext context;
//
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//
//        String authHeader = request.getHeader("Authorization");
//        String token = null;
//        String username = null;
//
//        if(authHeader != null && authHeader.startsWith("Bearer ")){
//            token = authHeader.substring(7);
//            username = jwtService.extractUserName(token);
//        }
//
//        if(username != null && SecurityContextHolder.getContext().getAuthentication() == null){
//
//            UserDetails userDetails = context.getBean(CustomUserDetailsService.class).loadUserByUsername(username);
//
//            if(jwtService.validateToken(token,userDetails)){
//                UsernamePasswordAuthenticationToken token1 =
//                        new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
//
//                token1.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                SecurityContextHolder.getContext().setAuthentication(token1);
//            }
//        }
//
//        filterChain.doFilter(request,response);
//    }
//}

@Component
public class JwtFilter extends OncePerRequestFilter {

    private final JWTService jwtService;
    private final ApplicationContext context;

    public JwtFilter(JWTService jwtService, ApplicationContext context) {
        this.jwtService = jwtService;
        this.context = context;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");
        String token = null;
        String username = null;

        // 🔹 Step 1: Extract token
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
            username = jwtService.extractUserName(token);
        }

        // 🔹 Step 2: Check authentication not already set
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            UserDetails userDetails = context
                    .getBean(CustomUserDetailsService.class)
                    .loadUserByUsername(username);

            // 🔹 Step 3: Validate token
            if (jwtService.validateToken(token, userDetails)) {

                // ✅ 🔥 NEW: Extract role from JWT
                String role = jwtService.extractClaim(
                        token,
                        claims -> claims.get("role", String.class)
                );

                // ✅  Convert to Spring Security format
                var authorities = java.util.List.of(
                        new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + role)
                );

                // 🔹 Step 4: Create auth token
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails,
                                null,
                                authorities   // 🔥 use JWT role instead of DB
                        );

                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                // 🔹 Step 5: Set security context
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        filterChain.doFilter(request, response);
    }
}