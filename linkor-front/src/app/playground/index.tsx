import { ScrollView, StyleSheet, Text } from "react-native";

import { Href, Link } from "expo-router";

const menus: { title: string; href: Href }[] = [
  { title: "색 팔레트", href: "/playground/colors" },
];

export default function Playground() {
  return (
    <ScrollView style={styles.container}>
      <Text style={styles.title}>Playground</Text>

      {menus.map((menu) => (
        <Link
          key={menu.title}
          href={menu.href}
          style={styles.menuItem}
        >
          {menu.title}
        </Link>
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
    fontSize: 20,
    paddingVertical: 16,
  },
  menuItem: {
    fontSize: 16,
    paddingVertical: 12,
  },
});
