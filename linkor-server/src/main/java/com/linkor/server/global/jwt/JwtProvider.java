package com.linkor.server.global.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtProvider {

    private final SecretKey secretKey;
    private final long expirationMs; // 1시간

    // 비밀키 문자열을 서명용 키 객체로 변환
    public JwtProvider(@Value("${JWT_SECRET}") String secret,
        @Value("${JWT_EXPIRATION}") long expirationMs) {
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    // 토큰 만들기
    public String createToken(String socialId) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expirationMs);

        return Jwts.builder()
            .subject(socialId) // 토큰 주인
            .issuedAt(now) // 발급 시각
            .expiration(expiryDate) // 만료 시각
            .signWith(secretKey) // 비밀키로 서명
            .compact(); // 최종 문자열로 완성
    }

    // 토큰 검증 (서명 및 만료 확인)
    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                .verifyWith(secretKey) // 우리 비밀키로 서명 검증
                .build()
                .parseSignedClaims(token); // 파싱 시도 (실패하면 예외)
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false; // 잘못된 토큰
        }
    }

    // 토큰에서 socialId 꺼내기
    public String getSocialId(String token) {
        return Jwts.parser()
            .verifyWith(secretKey)
            .build()
            .parseSignedClaims(token)
            .getPayload()
            .getSubject(); // createToken에서 .subject()로 넣은 값
    }
}
