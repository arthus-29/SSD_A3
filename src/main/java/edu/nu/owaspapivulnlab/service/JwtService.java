package edu.nu.owaspapivulnlab.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.ttl-seconds}")
    private long ttlSeconds;

    public String issue(String subject, Map<String, Object> claims) {
        long now = System.currentTimeMillis();
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        
        return Jwts.builder()
                .setSubject(subject)
                .addClaims(claims)
                .setIssuedAt(new Date(now))
                .setExpiration(new Date(now + ttlSeconds * 1000))
                .setIssuer("owasp-api-vuln-lab")
                .setAudience("api")
                .signWith(Keys.hmacShaKeyFor(keyBytes))
                .compact();
    }
}
