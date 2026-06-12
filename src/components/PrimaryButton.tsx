import React from "react";
import { Text, ViewStyle } from "react-native";
import { LinearGradient } from "expo-linear-gradient";
import { AnimatedPressable } from "./AnimatedPressable";

interface PrimaryButtonProps {
  label: string;
  onPress: () => void;
  variant?: "solid" | "ghost";
  style?: ViewStyle;
}

export function PrimaryButton({ label, onPress, variant = "solid", style }: PrimaryButtonProps) {
  if (variant === "ghost") {
    return (
      <AnimatedPressable
        onPress={onPress}
        className="items-center justify-center rounded-2xl border border-white/15 bg-white/8 px-5 py-4"
        style={style}
      >
        <Text className="text-center text-[15px] font-bold text-white">{label}</Text>
      </AnimatedPressable>
    );
  }

  return (
    <AnimatedPressable onPress={onPress} style={style}>
      <LinearGradient colors={["#8b5cf6", "#5b21b6", "#312e81"]} start={{ x: 0, y: 0 }} end={{ x: 1, y: 1 }} className="overflow-hidden rounded-2xl px-5 py-4 shadow-glow">
        <Text className="text-center text-[15px] font-bold text-white">{label}</Text>
      </LinearGradient>
    </AnimatedPressable>
  );
}
