import React, { PropsWithChildren } from "react";
import { View } from "react-native";
import { LinearGradient } from "expo-linear-gradient";

export function GradientBackground({ children }: PropsWithChildren) {
  return (
    <View className="flex-1 bg-[#0b0717]">
      <LinearGradient
        colors={["#160b32", "#0b0717", "#180a3a"]}
        locations={[0, 0.45, 1]}
        style={{ position: "absolute", inset: 0 }}
      />
      <View className="absolute -left-20 top-24 h-72 w-72 rounded-full bg-violet-500/20 blur-3xl" />
      <View className="absolute -right-24 top-44 h-80 w-80 rounded-full bg-fuchsia-500/15 blur-3xl" />
      <View className="absolute bottom-8 left-8 h-56 w-56 rounded-full bg-indigo-500/15 blur-3xl" />
      {children}
    </View>
  );
}
