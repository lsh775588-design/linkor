import { Platform } from "react-native";

// 틴트 컬러
const tintColorLight = "#5B7CFF";
const tintColorDark = "#7B94FF";

export const Colors = {
  light: {
    text: "#1E2A5A",
    background: "#F6F7FB",

    tint: tintColorLight,

    card: "#FFFFFF",

    icon: "#7B8497",
    tabIconDefault: "#7B8497",
    tabIconSelected: tintColorLight,
  },
  dark: {
    text: "#F4F7FF",
    background: "#121317",

    tint: tintColorDark,

    card: "#1C1F2A",

    icon: "#94A3B8",
    tabIconDefault: "#94A3B8",
    tabIconSelected: tintColorDark,
  },
};

export const Fonts = Platform.select({
  ios: {
    sans: "system-ui",
    serif: "ui-serif",
    rounded: "ui-rounded",
    mono: "ui-monospace",
  },
  default: {
    sans: "normal",
    serif: "serif",
    rounded: "normal",
    mono: "monospace",
  },
  web: {
    sans: "system-ui, -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif",
    serif: "Georgia, 'Times New Roman', serif",
    rounded:
      "'SF Pro Rounded', 'Hiragino Maru Gothic ProN', Meiryo, 'MS PGothic', sans-serif",
    mono: "SFMono-Regular, Menlo, Monaco, Consolas, 'Liberation Mono', 'Courier New', monospace",
  },
});
