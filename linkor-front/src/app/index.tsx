import { Pressable, StyleSheet, Text, View } from "react-native";

import { useRouter } from "expo-router";

export default function HeroScreen() {
  const router = useRouter();

  return (
    <View style={styles.container}>
      {/* 추후 히어로 섹션이 들어올 자리 */}
      <Text>Hero Screen</Text>

      <Pressable onPress={() => router.push("/login")}>
        <Text>시작하기</Text>
      </Pressable>
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    alignItems: "center",
    justifyContent: "center",
  },
});
