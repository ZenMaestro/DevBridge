import React from "react";
import { Text, View } from "react-native";
import { LinearGradient } from "expo-linear-gradient";
import { Ionicons } from "@expo/vector-icons";
import { NativeStackScreenProps } from "@react-navigation/native-stack";

import { RootStackParamList } from "@/navigation/types";
import { Screen } from "@/components/Screen";
import { GlassCard } from "@/components/GlassCard";
import { PrimaryButton } from "@/components/PrimaryButton";
import { AnimatedPressable } from "@/components/AnimatedPressable";

type Props = NativeStackScreenProps<RootStackParamList, "Welcome">;

const featurePoints = [
  { icon: "layers-outline", title: "Premium portfolio experience", text: "Beautiful project discovery for startup teams." },
  { icon: "shield-checkmark-outline", title: "Trust and feedback ready", text: "Built for reviews, sponsors, and collaboration." },
  { icon: "sparkles-outline", title: "Modern mobile polish", text: "Glassmorphism, gradients, and smooth motion." },
];

export function WelcomeScreen({ navigation }: Props) {
  return (
    <Screen>
      <View className="flex-1 justify-between pt-2">
        <View className="flex-row items-center justify-between">
          <View className="h-11 w-11 items-center justify-center rounded-2xl border border-white/15 bg-white/10">
            <Ionicons name="git-network-outline" size={22} color="#fff" />
          </View>
          <AnimatedPressable onPress={() => navigation.replace("Main")}>
            <Text className="text-sm font-bold text-violet-200">Skip demo</Text>
          </AnimatedPressable>
        </View>

        <View className="mt-10 gap-6">
          <View>
            <Text className="text-5xl font-black leading-[54px] text-white">Build the next great thing.</Text>
            <Text className="mt-4 max-w-[340px] text-base leading-7 text-white/68">
              DevBridge gives founders a polished mobile stage to share projects, connect with talent, and attract sponsors.
            </Text>
          </View>

          <GlassCard>
            <LinearGradient colors={["rgba(139,92,246,0.42)", "rgba(17,24,39,0.35)", "rgba(99,102,241,0.25)"]} className="rounded-[24px] p-5">
              <View className="flex-row items-center justify-between">
                <View className="max-w-[220px]">
                  <Text className="text-sm font-bold uppercase tracking-[0.16em] text-violet-200">Startup-ready UI</Text>
                  <Text className="mt-3 text-2xl font-extrabold text-white">Turn your idea into impact.</Text>
                </View>
                <View className="h-20 w-20 items-center justify-center rounded-full bg-white/12">
                  <Ionicons name="rocket-outline" size={34} color="#fff" />
                </View>
              </View>
            </LinearGradient>
          </GlassCard>

          <View className="gap-4">
            {featurePoints.map((feature) => (
              <GlassCard key={feature.title}>
                <View className="flex-row items-start gap-4">
                  <View className="mt-1 h-12 w-12 items-center justify-center rounded-2xl bg-white/10">
                    <Ionicons name={feature.icon as keyof typeof Ionicons.glyphMap} size={22} color="#fff" />
                  </View>
                  <View className="flex-1">
                    <Text className="text-base font-bold text-white">{feature.title}</Text>
                    <Text className="mt-1 text-sm leading-6 text-white/65">{feature.text}</Text>
                  </View>
                </View>
              </GlassCard>
            ))}
          </View>
        </View>

        <View className="gap-3 pb-3">
          <PrimaryButton label="Get Started" onPress={() => navigation.navigate("Register")} />
          <PrimaryButton label="Already have an account? Login" variant="ghost" onPress={() => navigation.navigate("Login")} />
        </View>
      </View>
    </Screen>
  );
}
