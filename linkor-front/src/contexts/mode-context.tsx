import { ReactNode, createContext, useContext, useState } from "react";

// 서비스 이용 모드 - 국내 or 해외
type Mode = "domestic" | "international";

// context에는 현재 모드와 모드를 토글하는 함수가 포함됨
type ModeContextValue = {
  mode: Mode;
  toggleMode: () => void;
};

// 채널 개설
const ModeContext = createContext<ModeContextValue | undefined>(undefined);

// 송출 provider - 이거로 감싸진 컴포넌트들은 모드와 토글 함수를 사용할 수 있음
export function ModeProvider({ children }: { children: ReactNode }) {
  const [mode, setMode] = useState<Mode>("domestic");

  const toggleMode = () => {
    setMode((prevMode) =>
      prevMode === "domestic" ? "international" : "domestic",
    );
  };

  return (
    <ModeContext.Provider value={{ mode, toggleMode }}>
      {children}
    </ModeContext.Provider>
  );
}

// 수신 useMode 훅 - 이거로 모드랑 토글 함수를 꺼내서 사용할 수 있음
export function useMode() {
  const context = useContext(ModeContext);
  if (!context) {
    throw new Error("useMode는 ModeProvider 안에서만 사용할 수 있습니다.");
  }

  return context;
}
