import React from "react";
import { Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { AnimatedPressable } from "./AnimatedPressable";
import { useTheme } from "@/context/ThemeContext";

export function ThemeToggle() {
  const { mode, effective, cycleMode } = useTheme();

  const label = mode === "auto" ? `Auto (${effective})` : mode === "dark" ? "Dark" : "Light";

  return (
    <AnimatedPressable onPress={cycleMode} className="flex-row items-center gap-3 rounded-2xl border border-white/10 bg-white/8 px-4 py-3">
      <View className="h-10 w-10 items-center justify-center rounded-2xl bg-violet-500/20">
        <Ionicons name={mode === "dark" ? "moon" : mode === "light" ? "sunny" : "sync-outline"} size={18} color="#fff" />
      </View>
      <View className="flex-1">
        <Text className="text-sm font-bold text-white">Theme</Text>
        <Text className="text-xs text-white/60">{label}</Text>
      </View>
      <Text className="text-sm font-semibold text-violet-200">Change</Text>
    </AnimatedPressable>
  );
}

export default ThemeToggle;
