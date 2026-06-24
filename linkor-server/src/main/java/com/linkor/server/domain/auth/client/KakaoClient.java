package com.linkor.server.domain.auth.client;

import com.linkor.server.domain.auth.dto.KakaoUserResponse;
import com.linkor.server.domain.auth.exception.AuthErrorCode;
import com.linkor.server.global.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@RequiredArgsConstructor
public class KakaoClient {

    private final RestClient restClient;


    // 사용자 정보 받아 오는 메서드
    public KakaoUserResponse getUserInfo(String accessToken) {
        return restClient.get()
            .uri("https://kapi.kakao.com/v2/user/me")
            .header("Authorization", "Bearer " + accessToken)
            .retrieve()
            .onStatus(HttpStatusCode::isError, (req, res) -> {
                throw new BusinessException(AuthErrorCode.KAKAO_AUTH_FAILED);
            })
            .body(KakaoUserResponse.class);
    }

}
