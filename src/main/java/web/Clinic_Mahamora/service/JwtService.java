package web.Clinic_Mahamora.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {

    // Secret Key (sementara)
    private final String SECRET_KEY = "ClinicMahamoraSecretKey2026SuperSecureKey";

    // Masa berlaku token (24 jam)
    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    // Generate Token
    public String generateToken(String email) {

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(
                        io.jsonwebtoken.security.Keys.hmacShaKeyFor(SECRET_KEY.getBytes()),
                        SignatureAlgorithm.HS256
                )
                .compact();
    }

    // Ambil email dari token
    public String extractEmail(String token) {

        Claims claims = Jwts.parser()
                .verifyWith(
                        io.jsonwebtoken.security.Keys.hmacShaKeyFor(SECRET_KEY.getBytes())
                )
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims.getSubject();
    }
}