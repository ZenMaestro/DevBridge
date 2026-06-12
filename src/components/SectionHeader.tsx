import React from "react";
import { Text, View } from "react-native";
import { AnimatedPressable } from "./AnimatedPressable";

interface SectionHeaderProps {
  title: string;
  actionLabel?: string;
  onAction?: () => void;
}

export function SectionHeader({ title, actionLabel, onAction }: SectionHeaderProps) {
  return (
    <View className="mb-3 flex-row items-center justify-between">
      <Text className="text-lg font-bold text-white">{title}</Text>
      {actionLabel && onAction ? (
        <AnimatedPressable onPress={onAction}>
          <Text className="text-sm font-bold text-violet-200">{actionLabel}</Text>
        </AnimatedPressable>
      ) : null}
    </View>
  );
}
