import React, { useEffect } from "react";
import { Text } from "react-native";
import Animated, { useAnimatedStyle, useSharedValue, withDelay, withSpring, withTiming } from "react-native-reanimated";
import { LinearGradient } from "expo-linear-gradient";
import { Ionicons } from "@expo/vector-icons";
import { NativeStackScreenProps } from "@react-navigation/native-stack";

import { RootStackParamList } from "@/navigation/types";

type Props = NativeStackScreenProps<RootStackParamList, "Splash">;

export function SplashScreen({ navigation }: Props) {
  useEffect(() => {
    const timer = setTimeout(() => navigation.replace("Onboarding"), 1800);
    return () => clearTimeout(timer);
  }, [navigation]);
  const scale = useSharedValue(0.7);
  const opacity = useSharedValue(0);

  useEffect(() => {
    scale.value = withDelay(120, withSpring(1, { damping: 12, stiffness: 140 }));
    opacity.value = withDelay(80, withTiming(1, { duration: 420 }));
  }, []);

  const logoStyle = useAnimatedStyle(() => ({ transform: [{ scale: scale.value }], opacity: opacity.value }));

  return (
    <LinearGradient colors={["#12081f", "#26104f", "#09060f"]} className="flex-1 items-center justify-center px-8">
      <Animated.View style={logoStyle} className="items-center">
        <Animated.View className="mb-6 h-28 w-28 items-center justify-center rounded-[34px] border border-white/15 bg-white/10 shadow-2xl">
          <Ionicons name="git-network-outline" size={48} color="#fff" />
        </Animated.View>
        <Text className="text-5xl font-black tracking-tight text-white">DevBridge</Text>
        <Text className="mt-4 max-w-[280px] text-center text-lg leading-7 text-white/70">
          Where ideas connect developers, sponsors, and opportunities.
        </Text>
      </Animated.View>
    </LinearGradient>
  );
}
