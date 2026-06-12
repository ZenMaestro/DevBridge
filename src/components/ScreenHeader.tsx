import React from "react";
import { Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { AnimatedPressable } from "./AnimatedPressable";

interface ScreenHeaderProps {
  title: string;
  subtitle?: string;
  onBack?: () => void;
  rightIcon?: keyof typeof Ionicons.glyphMap;
  onRightPress?: () => void;
}

export function ScreenHeader({ title, subtitle, onBack, rightIcon, onRightPress }: ScreenHeaderProps) {
  return (
    <View className="mb-5 flex-row items-start justify-between">
      <View className="flex-1 flex-row items-start gap-3">
        {onBack ? (
          <AnimatedPressable onPress={onBack} className="mt-1 h-10 w-10 items-center justify-center rounded-2xl border border-white/15 bg-white/8">
            <Ionicons name="arrow-back" size={20} color="#fff" />
          </AnimatedPressable>
        ) : null}
        <View className="flex-1">
          <Text className="text-2xl font-extrabold text-white">{title}</Text>
          {subtitle ? <Text className="mt-1 text-sm leading-5 text-white/65">{subtitle}</Text> : null}
        </View>
      </View>
      {rightIcon ? (
        <AnimatedPressable onPress={onRightPress ?? (() => undefined)} className="mt-1 h-10 w-10 items-center justify-center rounded-2xl border border-white/15 bg-white/8">
          <Ionicons name={rightIcon} size={19} color="#fff" />
        </AnimatedPressable>
      ) : null}
    </View>
  );
}
