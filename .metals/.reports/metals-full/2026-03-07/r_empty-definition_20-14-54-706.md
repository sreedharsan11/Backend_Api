error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/security/JwtUtil.java:_empty_/SignatureAlgorithm#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/security/JwtUtil.java
empty definition using pc, found symbol in pc: _empty_/SignatureAlgorithm#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 955
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/security/JwtUtil.java
text:
```scala
package com.hostel.foodorder.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final Key key;
    private final long expirationMs;

    public JwtUtil(@Value("${app.jwtSecret}") String jwtSecret,
                   @Value("${app.jwtExpirationMs}") long jwtExpirationMs) {
        this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        this.expirationMs = jwtExpirationMs;
    }

    public String generateToken(String subject) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + expirationMs);
        return Jwts.builder()
                .setSubject(subject)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, Si@@gnatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (JwtException ex) {
            return false;
        }
    }

    public String getUsernameFromToken(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token).getBody();
        return claims.getSubject();
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/SignatureAlgorithm#