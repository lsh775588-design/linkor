import { ScrollView, StyleSheet, Text, View } from "react-native";

import { Colors } from "@/constants/theme";

export default function Playground() {
  const lightColors = Object.entries(Colors.light);
  const darkColors = Object.entries(Colors.dark);

  return (
    <ScrollView style={styles.container}>
      <Text style={styles.title}>라이트 모드</Text>
      {lightColors.map(([name, color]) => (
        <View
          key={name}
          style={styles.colorBoxWrapper}
        >
          <View style={[styles.colorBox, { backgroundColor: color }]} />
          <Text>
            {name} - {color}
          </Text>
        </View>
      ))}

      <Text style={styles.title}>다크 모드</Text>
      {darkColors.map(([name, color]) => (
        <View
          key={name}
          style={styles.colorBoxWrapper}
        >
          <View style={[styles.colorBox, { backgroundColor: color }]} />
          <Text>
            {name} - {color}
          </Text>
        </View>
      ))}
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  container: {
    flex: 1,
    padding: 20,
  },
  title: {
    fontSize: 16,
    marginTop: 20,
    marginBottom: 10,
  },

  colorBoxWrapper: {
    flexDirection: "row",
    alignItems: "center",
    marginBottom: 10,
  },
  colorBox: {
    width: 50,
    height: 50,
    borderRadius: 4,
    marginRight: 10,
  },
});
