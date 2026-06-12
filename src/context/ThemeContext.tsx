import React, { createContext, useContext, useMemo, useState } from "react";
import { useColorScheme } from "react-native";

type ThemeMode = "auto" | "light" | "dark";

type ThemeContextValue = {
  mode: ThemeMode;
  effective: "light" | "dark";
  setMode: (m: ThemeMode) => void;
  cycleMode: () => void;
};

const ThemeContext = createContext<ThemeContextValue | undefined>(undefined);

export const ThemeProvider: React.FC<{ children: React.ReactNode }> = ({ children }) => {
  const system = useColorScheme();
  const [mode, setMode] = useState<ThemeMode>("auto");

  const effective: "light" | "dark" = useMemo(() => {
    if (mode === "auto") return system === "dark" ? "dark" : "light";
    return mode === "dark" ? "dark" : "light";
  }, [mode, system]);

  const value = useMemo(
    () => ({
      mode,
      effective,
      setMode,
      cycleMode: () => setMode((m) => (m === "auto" ? "dark" : m === "dark" ? "light" : "auto")),
    }),
    [mode, effective]
  );

  return <ThemeContext.Provider value={value}>{children}</ThemeContext.Provider>;
};

export function useTheme() {
  const ctx = useContext(ThemeContext);
  if (!ctx) throw new Error("useTheme must be used within ThemeProvider");
  return ctx;
}

export default ThemeContext;
