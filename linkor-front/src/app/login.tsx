import { Alert, Image, Pressable, StyleSheet, View } from "react-native";

import { router } from "expo-router";

import { kakaoLogin } from "@/apis/auth";
import { Screen } from "@/components/screen";
import { ThemedText } from "@/components/themed-text";
import GlobalWebview from "@/components/three/globe-webview";

export default function LoginScreen() {
  const handleKakaoLogin = async () => {
    try {
      await kakaoLogin();
      router.replace("/onboarding");
    } catch (error) {
      const message =
        error instanceof Error ? error.message : "알 수 없는 오류";
      Alert.alert("카카오 로그인 실패", message);
    }
  };

  return (
    <Screen edges={["top", "bottom"]}>
      <View style={styles.container}>
        <ThemedText
          type="title"
          style={{ fontFamily: "Pretendard-Bold" }}
        >
          어디에 있든, 안전하게
        </ThemedText>

        {/* 3D 지구본 */}
        <View style={styles.threeContainer}>
          <GlobalWebview />
        </View>

        {/* 카카오 로그인 버튼 */}
        <Pressable onPress={handleKakaoLogin}>
          <Image source={require("@/assets/images/kakao_login_kr.png")} />
        </Pressable>
      </View>
    </Screen>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    paddingBottom: 20,
    alignItems: "center",
    justifyContent: "space-between",
  },
  threeContainer: {
    width: 250,
    height: 250,
  },
});
