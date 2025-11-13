package com.saferoute.pedidos.auth;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Date;

public class JwtUtil {

    // chave qualquer, mas razoavelmente grande
    private static final String SECRET = "SAFEROUTE_SUPER_SECRETO_2025_GS_SOA_SEGURANCA_JWT";

    // 4 horas de validade
    private static final long EXPIRATION_MS = 4 * 60 * 60 * 1000;

    private static Key getSigningKey() {
        byte[] keyBytes = SECRET.getBytes(); // simples, não precisa Base64
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public static String generateToken(String username) {
        Date agora = new Date();
        Date expira = new Date(agora.getTime() + EXPIRATION_MS);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(agora)
                .setExpiration(expira)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public static String getUsernameFromToken(String token) {
        return getClaims(token).getSubject();
    }

    public static boolean isTokenValid(String token) {
        try {
            Claims claims = getClaims(token);
            Date expiration = claims.getExpiration();
            return expiration.after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    private static Claims getClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
