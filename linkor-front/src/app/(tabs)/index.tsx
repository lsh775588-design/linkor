import { Pressable, StyleSheet, Text } from "react-native";
import { useSafeAreaInsets } from "react-native-safe-area-context";

import { Link } from "expo-router";

import { ThemedText } from "@/components/themed-text";
import { ThemedView } from "@/components/themed-view";
import { Colors } from "@/constants/theme";
import { useMode } from "@/contexts/mode-context";

export default function HomeScreen() {
  const insets = useSafeAreaInsets();
  const { mode, toggleMode } = useMode();

  return (
    <ThemedView style={[styles.container, { paddingTop: insets.top }]}>
      <Link
        href="/playground"
        style={[
          styles.button,
          {
            backgroundColor: Colors.light.background,
            borderColor: Colors.light.text,
            borderWidth: 1,
          },
        ]}
      >
        playground
      </Link>

      <ThemedText type="title">
        현재 모드: {mode === "domestic" ? "국내" : "해외 "}
      </ThemedText>
      <Pressable
        style={styles.toggleButton}
        onPress={toggleMode}
      >
        <ThemedText
          type="subtitle"
          style={styles.toggleText}
        >
          모드 변경
        </ThemedText>
      </Pressable>

      {mode === "domestic" ? (
        <ThemedView>
          <ThemedText type="subtitle">국내 모드</ThemedText>
          <Text>이심 비교 서비스</Text>
          <Text>날씨 정보</Text>
          <Text>입국 심사 간편화</Text>
          <Text>짐 체크리스트</Text>
        </ThemedView>
      ) : (
        <ThemedView>
          <ThemedText type="subtitle">해외 모드</ThemedText>
          <Text>환율 계산기</Text>
          <Text>현지 날씨 정보</Text>
          <Text>동행인 위치 정보</Text>
          <Text>긴급 연락처</Text>
        </ThemedView>
      )}
    </ThemedView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 20,
  },
  button: {
    alignSelf: "flex-end",
    fontSize: 16,
    paddingVertical: 4,
    paddingHorizontal: 8,
    borderRadius: 999,
    overflow: "hidden",
  },

  toggleText: {
    fontSize: 16,
    color: Colors.light.text,
  },
  toggleButton: {
    alignSelf: "flex-end",
    justifyContent: "center",
    alignItems: "center",
    fontSize: 16,
    paddingVertical: 4,
    paddingHorizontal: 8,
    backgroundColor: Colors.light.icon,
    borderRadius: 999,
    overflow: "hidden",
  },
});
