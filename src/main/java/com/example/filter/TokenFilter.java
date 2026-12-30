package com.example.filter;


import com.example.util.JwtTokenUtil;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.IOException;

@WebFilter("/*")
public class TokenFilter implements Filter {

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // get the request uri
        String path = req.getRequestURI();


        // if the request path starts with /login, by pass
        if (path.startsWith("/login")) {
            chain.doFilter(req, resp);
            return;
        }

        // if the request does not have a jwt token in request header, return
        String token = req.getHeader("token");
        if (token == null) {
            resp.setStatus(401);
            return;
        }

        // if the token is valid, by pass, else  return
        try {
            jwtTokenUtil.parseToken(token);
            chain.doFilter(req, resp);
        } catch (Exception e) {
            resp.setStatus(401);
        }
    }
}
