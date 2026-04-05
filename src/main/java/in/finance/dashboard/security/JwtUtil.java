package in.finance.dashboard.security;

import in.finance.dashboard.config.JwtConfigProperties;
import in.finance.dashboard.constants.SecurityConstants;
import in.finance.dashboard.service.UserService;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

import static in.finance.dashboard.constants.SecurityConstants.ROLE_CLAIM;

@Component
public class JwtUtil {

    private final Key key;
    private final long expirationTime;


    JwtUtil(JwtConfigProperties jwtConfigProperties) {

        this.key = Keys.hmacShaKeyFor(jwtConfigProperties.getSecretKey().getBytes());
        this.expirationTime = jwtConfigProperties.getExpirationTime();

    }

    public String generateToken(String email,String role) {

        return Jwts.builder()
                .setSubject(email)
                .claim(ROLE_CLAIM, role)
                .setIssuedAt(new Date())               // current time
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(key,SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractRole(String token) {
        return extractClaims(token).get(ROLE_CLAIM, String.class);
    }

    public String extractEmail(String token) {

        return extractClaims(token).getSubject();
    }


    public Date extractExpiration(String token) {

        return extractClaims(token).getExpiration();
    }


    private Claims extractClaims(String token) {

       return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
               .parseClaimsJws(token)
               .getBody();

   }

    public boolean validateToken(String token, String email) {

        try {
            String extractedEmail = extractEmail(token);
            return extractedEmail.equals(email) && !isTokenExpired(token);
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }

    }


    private boolean isTokenExpired(String token) {

        return extractExpiration(token).before(new Date());
    }
}