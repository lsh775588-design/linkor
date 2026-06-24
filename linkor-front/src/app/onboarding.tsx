import { useState } from "react";
import {
  Alert,
  Pressable,
  ScrollView,
  StyleSheet,
  Text,
  TextInput,
  View,
} from "react-native";

import { router } from "expo-router";

import { Companion, OnboardingData, TravelType, submitOnboarding } from "@/apis/onboarding";
import { Colors } from "@/constants/theme";

const TRAVEL_TYPE_OPTIONS: { label: string; value: TravelType }[] = [
  { label: "관광", value: "TOURISM" },
  { label: "비즈니스", value: "BUSINESS" },
  { label: "유학", value: "STUDY" },
  { label: "워킹홀리데이", value: "WORKING_HOLIDAY" },
];

const COMPANION_OPTIONS: { label: string; value: Companion }[] = [
  { label: "혼자", value: "ALONE" },
  { label: "동행 있음", value: "WITH_OTHERS" },
];

export default function OnboardingScreen() {
  const [country, setCountry] = useState("");
  const [departureDate, setDepartureDate] = useState("");
  const [returnDate, setReturnDate] = useState("");
  const [travelType, setTravelType] = useState<TravelType | null>(null);
  const [companion, setCompanion] = useState<Companion | null>(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async () => {
    if (!country.trim()) {
      Alert.alert("입력 오류", "여행 나라를 입력해주세요.");
      return;
    }
    if (!/^\d{4}-\d{2}-\d{2}$/.test(departureDate)) {
      Alert.alert("입력 오류", "출국 날짜를 YYYY-MM-DD 형식으로 입력해주세요.");
      return;
    }
    if (!/^\d{4}-\d{2}-\d{2}$/.test(returnDate)) {
      Alert.alert("입력 오류", "귀국 날짜를 YYYY-MM-DD 형식으로 입력해주세요.");
      return;
    }
    if (!travelType) {
      Alert.alert("입력 오류", "여행 유형을 선택해주세요.");
      return;
    }
    if (!companion) {
      Alert.alert("입력 오류", "동행 여부를 선택해주세요.");
      return;
    }

    const data: OnboardingData = {
      country,
      departureDate,
      returnDate,
      travelType,
      companion,
    };

    try {
      setLoading(true);
      await submitOnboarding(data);
      router.replace("/(tabs)");
    } catch (error) {
      const message = error instanceof Error ? error.message : "알 수 없는 오류";
      Alert.alert("온보딩 실패", message);
    } finally {
      setLoading(false);
    }
  };

  return (
    <ScrollView
      style={styles.container}
      contentContainerStyle={styles.content}
    >
      <Text style={styles.title}>여행 정보 입력</Text>
      <Text style={styles.subtitle}>
        여행 정보를 입력하면 체크리스트를 자동으로 만들어드려요.
      </Text>

      <View style={styles.field}>
        <Text style={styles.label}>여행 나라</Text>
        <TextInput
          style={styles.input}
          value={country}
          onChangeText={setCountry}
          placeholder="예: 일본"
          placeholderTextColor={Colors.light.icon}
        />
      </View>

      <View style={styles.field}>
        <Text style={styles.label}>출국 날짜</Text>
        <TextInput
          style={styles.input}
          value={departureDate}
          onChangeText={setDepartureDate}
          placeholder="YYYY-MM-DD"
          placeholderTextColor={Colors.light.icon}
          keyboardType="numeric"
          maxLength={10}
        />
      </View>

      <View style={styles.field}>
        <Text style={styles.label}>귀국 날짜</Text>
        <TextInput
          style={styles.input}
          value={returnDate}
          onChangeText={setReturnDate}
          placeholder="YYYY-MM-DD"
          placeholderTextColor={Colors.light.icon}
          keyboardType="numeric"
          maxLength={10}
        />
      </View>

      <View style={styles.field}>
        <Text style={styles.label}>여행 유형</Text>
        <View style={styles.optionRow}>
          {TRAVEL_TYPE_OPTIONS.map((opt) => (
            <Pressable
              key={opt.value}
              style={[
                styles.option,
                travelType === opt.value && styles.optionSelected,
              ]}
              onPress={() => setTravelType(opt.value)}
            >
              <Text
                style={[
                  styles.optionText,
                  travelType === opt.value && styles.optionTextSelected,
                ]}
              >
                {opt.label}
              </Text>
            </Pressable>
          ))}
        </View>
      </View>

      <View style={styles.field}>
        <Text style={styles.label}>동행 여부</Text>
        <View style={styles.optionRow}>
          {COMPANION_OPTIONS.map((opt) => (
            <Pressable
              key={opt.value}
              style={[
                styles.option,
                companion === opt.value && styles.optionSelected,
              ]}
              onPress={() => setCompanion(opt.value)}
            >
              <Text
                style={[
                  styles.optionText,
                  companion === opt.value && styles.optionTextSelected,
                ]}
              >
                {opt.label}
              </Text>
            </Pressable>
          ))}
        </View>
      </View>

      <Pressable
        style={[styles.submitButton, loading && styles.submitButtonDisabled]}
        onPress={handleSubmit}
        disabled={loading}
      >
        <Text style={styles.submitText}>
          {loading ? "처리 중..." : "체크리스트 생성하기"}
        </Text>
      </Pressable>

      <Pressable
        style={styles.skipButton}
        onPress={() => router.replace("/(tabs)")}
      >
        <Text style={styles.skipText}>건너뛰기</Text>
      </Pressable>
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: Colors.light.background,
  },
  content: {
    padding: 24,
    paddingTop: 60,
    paddingBottom: 40,
  },
  title: {
    fontSize: 24,
    fontFamily: "Pretendard-Bold",
    color: Colors.light.text,
    marginBottom: 8,
  },
  subtitle: {
    fontSize: 14,
    color: Colors.light.icon,
    marginBottom: 32,
  },
  field: {
    marginBottom: 24,
  },
  label: {
    fontSize: 15,
    fontFamily: "Pretendard-SemiBold",
    color: Colors.light.text,
    marginBottom: 8,
  },
  input: {
    borderWidth: 1,
    borderColor: "#DDE1EE",
    borderRadius: 10,
    paddingHorizontal: 14,
    paddingVertical: 12,
    fontSize: 15,
    color: Colors.light.text,
    backgroundColor: Colors.light.card,
  },
  optionRow: {
    flexDirection: "row",
    flexWrap: "wrap",
    gap: 8,
  },
  option: {
    paddingHorizontal: 16,
    paddingVertical: 10,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: "#DDE1EE",
    backgroundColor: Colors.light.card,
  },
  optionSelected: {
    backgroundColor: Colors.light.tint,
    borderColor: Colors.light.tint,
  },
  optionText: {
    fontSize: 14,
    color: Colors.light.text,
  },
  optionTextSelected: {
    color: "#FFFFFF",
    fontFamily: "Pretendard-SemiBold",
  },
  submitButton: {
    backgroundColor: Colors.light.tint,
    borderRadius: 12,
    paddingVertical: 16,
    alignItems: "center",
    marginTop: 8,
  },
  submitButtonDisabled: {
    opacity: 0.6,
  },
  submitText: {
    color: "#FFFFFF",
    fontSize: 16,
    fontFamily: "Pretendard-SemiBold",
  },
  skipButton: {
    alignItems: "center",
    marginTop: 16,
    paddingVertical: 8,
  },
  skipText: {
    color: Colors.light.icon,
    fontSize: 14,
  },
});
