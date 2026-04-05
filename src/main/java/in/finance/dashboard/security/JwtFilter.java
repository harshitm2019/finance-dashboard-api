package in.finance.dashboard.security;

import in.finance.dashboard.config.JwtConfigProperties;
import in.finance.dashboard.enums.Role;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

import static in.finance.dashboard.constants.SecurityConstants.ROLE_PREFIX;

@Component
public class JwtFilter extends OncePerRequestFilter {


    private final JwtUtil jwtUtil;
    private final JwtConfigProperties  jwtConfigProperties;

    public JwtFilter(JwtUtil jwtUtil, JwtConfigProperties jwtConfigProperties) {

        this.jwtConfigProperties = jwtConfigProperties;
        this.jwtUtil = jwtUtil;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader(jwtConfigProperties.getHeader());

        if (authHeader == null || !authHeader.startsWith(jwtConfigProperties.getPrefix())) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(jwtConfigProperties.getPrefix().length());

        try {
            String email = jwtUtil.extractEmail(token);

            if (email != null
                    && jwtUtil.validateToken(token, email)
                    && SecurityContextHolder.getContext().getAuthentication() == null) {

                String role = jwtUtil.extractRole(token);

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                email,
                                null,
                                List.of(new SimpleGrantedAuthority(ROLE_PREFIX + role))
                        );

                SecurityContextHolder.getContext().setAuthentication(authentication);

            }

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        filterChain.doFilter(request, response);
    }


}
