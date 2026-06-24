import { ReactNode } from "react";
import { StyleProp, ViewStyle } from "react-native";
import { Edge, SafeAreaView } from "react-native-safe-area-context";

type ScreenProps = {
  children: ReactNode; // Screen 태그가 감싸는 자식들
  style?: StyleProp<ViewStyle>; // Screen 컨테이너 전체에 줄 스타일
  edges?: Edge[]; // 어느 방향에 인셋을 줄지
};

export function Screen({ children, style, edges }: ScreenProps) {
  return (
    <SafeAreaView
      style={[{ flex: 1 }, style]}
      edges={edges}
    >
      {children}
    </SafeAreaView>
  );
}
