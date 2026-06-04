package com.meconnect.medconnect.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET =
            "medconnect-chave-super-secreta-2026";

    public String gerarToken(
            String email,
            String perfil) {

        return Jwts.builder()
                .subject(email)
                .claim("perfil", perfil)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 86400000))
                .signWith(
                        SignatureAlgorithm.HS256,
                        SECRET.getBytes())
                .compact();

    }

    public String extrairEmail(String token) {

        Claims claims = Jwts.parser()
                .setSigningKey(SECRET.getBytes())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims.getSubject();
    }
    public String extrairPerfil(String token) {

        Claims claims = Jwts.parser()
                .setSigningKey(SECRET.getBytes())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims.get("perfil", String.class);
    }

    public boolean tokenValido(String token) {

        try {

            Jwts.parser()
                    .setSigningKey(SECRET.getBytes())
                    .build()
                    .parseSignedClaims(token);

            return true;

        } catch (Exception e) {

            return false;
        }
    }
}