import React, { PropsWithChildren } from "react";
import { View, useColorScheme } from "react-native";
import { BlurView } from "expo-blur";

export function GlassCard({ children }: PropsWithChildren) {
  const colorScheme = useColorScheme();
  const tint = colorScheme === "dark" ? "dark" : "light";

  return (
    <BlurView intensity={80} tint={tint} className="overflow-hidden rounded-[28px] border border-white/15 bg-white/10 shadow-2xl">
      <View className="bg-white/6 p-4">{children}</View>
    </BlurView>
  );
}
