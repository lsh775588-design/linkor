package com.linkor.server.global.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtProvider jwtProvider;

    @Override
    protected void doFilterInternal(
        HttpServletRequest request,
        HttpServletResponse response,
        FilterChain filterChain
    ) throws ServletException, IOException {

        // 헤더에서 토큰 꺼내기
        String token = resolveToken(request);

        // 토큰이 있고 유효하면 인증 처리
        if (token != null && jwtProvider.validateToken(token)) {
            String socialId = jwtProvider.getSocialId(token);

            // 인증 되었음을 SecurityContext에 등록하기
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                socialId, null, List.of());
            SecurityContextHolder.getContext()
                .setAuthentication(authentication);
        }

        // 다음 필터로 넘기기 (이걸 안 해주면 요청이 멈춰버림)
        filterChain.doFilter(request, response);
    }

    // "Authorization: Bearer xxx" 헤더에서 토큰만 추출하기
    private String resolveToken(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }

        return null;
    }

}
