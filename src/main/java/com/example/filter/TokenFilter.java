package com.example.filter;


import com.example.pojo.LoginInfo;
import com.example.util.JwtTokenUtil;
import com.example.util.ThreadLocalUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;

@Component
@Order(1)
public class TokenFilter extends OncePerRequestFilter {

    private final JwtTokenUtil jwtTokenUtil;

    public TokenFilter(JwtTokenUtil jwtTokenUtil) {
        this.jwtTokenUtil = jwtTokenUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = request.getHeader("token");
        if (token == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        try {
            Claims claims = jwtTokenUtil.parseToken(token);
            String empId = Objects.toString(claims.get("empId"));
            String name = Objects.toString(claims.get("name"));
            String username = Objects.toString(claims.get("username"));
            LoginInfo loginInfo = new LoginInfo();
            loginInfo.setId(Long.parseLong(empId));
            loginInfo.setUsername(username);
            loginInfo.setName(name);
            ThreadLocalUtil.set(loginInfo);
            filterChain.doFilter(request, response);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        } finally {
            ThreadLocalUtil.remove();
        }
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        return request.getRequestURI().startsWith("/login");
    }
}
