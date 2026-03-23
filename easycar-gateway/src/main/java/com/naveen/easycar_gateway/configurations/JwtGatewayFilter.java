package com.naveen.easycar_gateway.configurations;

import com.naveen.easycar_gateway.utils.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

@Component
public class JwtGatewayFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    public JwtGatewayFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getRequestURI();
System.out.println("path ->  "+path);
        // Allow auth endpoints without token
        if (path.contains("/auth")) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader =
                request.getHeader("Authorization");

        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.validateToken(token)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String email = jwtUtil.extractUsername(token);
        String userId = jwtUtil.extractUserId(token).toString();
        List<String> roles = jwtUtil.extractRoles(token);
        HttpServletRequestWrapper wrapper =
                new HttpServletRequestWrapper(request) {

                    @Override
                    public String getHeader(String name) {

                        if ("X-User-Email".equalsIgnoreCase(name)) {
                            return email;
                        }

                        if ("X-User-Id".equalsIgnoreCase(name)) {
                            return userId;
                        }

                        if ("X-User-Roles".equalsIgnoreCase(name) && roles != null) {
                            return String.join(",", roles);
                        }

                        return super.getHeader(name);
                    }

                    @Override
                    public Enumeration<String> getHeaders(String name) {

                        if ("X-User-Email".equalsIgnoreCase(name)) {
                            return Collections.enumeration(List.of(email));
                        }

                        if ("X-User-Id".equalsIgnoreCase(name)) {
                            return Collections.enumeration(List.of(userId));
                        }

                        if ("X-User-Roles".equalsIgnoreCase(name) && roles != null) {
                            return Collections.enumeration(roles);
                        }

                        return super.getHeaders(name);
                    }

                    @Override
                    public Enumeration<String> getHeaderNames() {

                        List<String> names = Collections.list(super.getHeaderNames());

                        names.add("X-User-Email");
                        names.add("X-User-Id");
                        names.add("X-User-Roles");

                        return Collections.enumeration(names);
                    }
                };


        filterChain.doFilter(wrapper, response);
    }
}

