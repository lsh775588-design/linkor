import { login } from "@react-native-seoul/kakao-login";

import { apiPost } from "./client";
import { setToken } from "@/store/auth";

export async function kakaoLogin() {
  const kakaoToken = await login();
  const data = await apiPost("/auth/login/kakao", {
    kakaoAccessToken: kakaoToken.accessToken,
  });
  setToken(data.accessToken);
  return data;
}
