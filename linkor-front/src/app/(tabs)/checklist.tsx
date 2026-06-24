import { useCallback, useEffect, useState } from "react";
import {
  ActivityIndicator,
  Alert,
  FlatList,
  Pressable,
  StyleSheet,
  Text,
  View,
} from "react-native";
import { useSafeAreaInsets } from "react-native-safe-area-context";

import { ChecklistItem, getChecklist, toggleChecklistItem } from "@/apis/checklist";
import { Colors } from "@/constants/theme";

export default function ChecklistScreen() {
  const insets = useSafeAreaInsets();
  const [items, setItems] = useState<ChecklistItem[]>([]);
  const [loading, setLoading] = useState(true);
  const [togglingId, setTogglingId] = useState<number | null>(null);

  const fetchChecklist = useCallback(async () => {
    try {
      setLoading(true);
      const data = await getChecklist();
      const sorted = [...data].sort((a, b) => a.sortOrder - b.sortOrder);
      setItems(sorted);
    } catch (error) {
      const message = error instanceof Error ? error.message : "알 수 없는 오류";
      Alert.alert("체크리스트 로딩 실패", message);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    fetchChecklist();
  }, [fetchChecklist]);

  const handleToggle = async (item: ChecklistItem) => {
    if (togglingId !== null) return;

    setTogglingId(item.id);
    setItems((prev) =>
      prev.map((i) => (i.id === item.id ? { ...i, checked: !i.checked } : i))
    );

    try {
      await toggleChecklistItem(item.id);
    } catch (error) {
      setItems((prev) =>
        prev.map((i) => (i.id === item.id ? { ...i, checked: item.checked } : i))
      );
      const message = error instanceof Error ? error.message : "알 수 없는 오류";
      Alert.alert("오류", message);
    } finally {
      setTogglingId(null);
    }
  };

  const checkedCount = items.filter((i) => i.checked).length;

  if (loading) {
    return (
      <View style={[styles.center, { paddingTop: insets.top }]}>
        <ActivityIndicator
          size="large"
          color={Colors.light.tint}
        />
      </View>
    );
  }

  return (
    <View style={[styles.container, { paddingTop: insets.top }]}>
      <Text style={styles.title}>여행 체크리스트</Text>
      <Text style={styles.progress}>
        {checkedCount} / {items.length} 완료
      </Text>

      <View style={styles.progressBar}>
        <View
          style={[
            styles.progressFill,
            {
              width: items.length > 0 ? `${(checkedCount / items.length) * 100}%` : "0%",
            },
          ]}
        />
      </View>

      <FlatList
        data={items}
        keyExtractor={(item) => String(item.id)}
        contentContainerStyle={styles.list}
        renderItem={({ item }) => (
          <Pressable
            style={styles.itemRow}
            onPress={() => handleToggle(item)}
          >
            <View
              style={[styles.checkbox, item.checked && styles.checkboxChecked]}
            >
              {item.checked && <Text style={styles.checkmark}>✓</Text>}
            </View>
            <Text
              style={[styles.itemName, item.checked && styles.itemNameChecked]}
            >
              {item.itemName}
            </Text>
          </Pressable>
        )}
      />
    </View>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: Colors.light.background,
    padding: 20,
  },
  center: {
    flex: 1,
    alignItems: "center",
    justifyContent: "center",
  },
  title: {
    fontSize: 22,
    fontFamily: "Pretendard-Bold",
    color: Colors.light.text,
    marginBottom: 4,
  },
  progress: {
    fontSize: 14,
    color: Colors.light.icon,
    marginBottom: 12,
  },
  progressBar: {
    height: 6,
    backgroundColor: "#DDE1EE",
    borderRadius: 3,
    marginBottom: 20,
    overflow: "hidden",
  },
  progressFill: {
    height: "100%",
    backgroundColor: Colors.light.tint,
    borderRadius: 3,
  },
  list: {
    gap: 12,
  },
  itemRow: {
    flexDirection: "row",
    alignItems: "center",
    backgroundColor: Colors.light.card,
    borderRadius: 10,
    padding: 14,
    gap: 12,
  },
  checkbox: {
    width: 24,
    height: 24,
    borderRadius: 6,
    borderWidth: 2,
    borderColor: "#DDE1EE",
    alignItems: "center",
    justifyContent: "center",
  },
  checkboxChecked: {
    backgroundColor: Colors.light.tint,
    borderColor: Colors.light.tint,
  },
  checkmark: {
    color: "#FFFFFF",
    fontSize: 14,
    fontFamily: "Pretendard-Bold",
  },
  itemName: {
    fontSize: 15,
    color: Colors.light.text,
    flex: 1,
  },
  itemNameChecked: {
    color: Colors.light.icon,
    textDecorationLine: "line-through",
  },
});
