import React, { useEffect } from "react";
import { Pressable } from "react-native";
import type { BottomTabBarButtonProps } from "@react-navigation/bottom-tabs";
import Animated, { useAnimatedStyle, useSharedValue, withTiming } from "react-native-reanimated";

export function AnimatedTabBarButton(props: BottomTabBarButtonProps) {
  const selected = Boolean(props.accessibilityState?.selected);
  const progress = useSharedValue(selected ? 1 : 0);

  useEffect(() => {
    progress.value = withTiming(selected ? 1 : 0, { duration: 220 });
  }, [progress, selected]);

  const animatedStyle = useAnimatedStyle(() => {
    return {
      transform: [{ translateY: withTiming(progress.value ? -2 : 0, { duration: 220 }) }, { scale: 1 + progress.value * 0.04 }],
      backgroundColor: `rgba(139, 92, 246, ${0.08 + progress.value * 0.18})`,
      borderRadius: 16,
      marginHorizontal: 6,
      marginTop: 8,
      marginBottom: 8,
      paddingTop: 2,
    };
  });

  return (
    <Pressable {...props}>
      <Animated.View style={animatedStyle}>{props.children}</Animated.View>
    </Pressable>
  );
}
