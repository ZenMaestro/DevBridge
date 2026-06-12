import React from "react";
import { Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";

import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { sponsors } from "@/data/mock";
import { AnimatedPressable } from "@/components/AnimatedPressable";

export function SponsorConnectionScreen() {
  return (
    <Screen>
      <ScreenHeader title="Sponsors" subtitle="Connect with investors and accelerators that fit your story." />
      <View className="gap-4 pb-6">
        <GlassCard>
          <View className="flex-row items-center justify-between">
            <View className="flex-1 pr-4">
              <Text className="text-xl font-black text-white">Find the right backing.</Text>
              <Text className="mt-2 text-sm leading-6 text-white/65">
                Curated sponsor profiles help your project stand out with a sharper narrative and trusted introductions.
              </Text>
            </View>
            <View className="h-16 w-16 items-center justify-center rounded-full bg-violet-500/20">
              <Ionicons name="briefcase-outline" size={28} color="#fff" />
            </View>
          </View>
        </GlassCard>

        <View className="flex-row flex-wrap gap-2">
          {["All", "VC", "Angel", "Accelerator", "Seed"].map((chip, index) => (
            <AnimatedPressable key={chip} className={`rounded-full px-4 py-2 ${index === 0 ? "bg-violet-500" : "bg-white/8"}`}>
              <Text className={`text-sm font-bold ${index === 0 ? "text-white" : "text-white/70"}`}>{chip}</Text>
            </AnimatedPressable>
          ))}
        </View>

        <View className="gap-3">
          {sponsors.map((sponsor) => (
            <GlassCard key={sponsor.id}>
              <View className="gap-3">
                <View className="flex-row items-start justify-between">
                  <View className="flex-1 pr-4">
                    <Text className="text-lg font-bold text-white">{sponsor.name}</Text>
                    <Text className="text-sm text-violet-200">{sponsor.type}</Text>
                  </View>
                  <AnimatedPressable className="rounded-full border border-white/10 bg-white/8 px-3 py-2">
                    <Text className="text-xs font-bold text-white">{sponsor.label}</Text>
                  </AnimatedPressable>
                </View>
                <Text className="text-sm leading-6 text-white/68">{sponsor.description}</Text>
              </View>
            </GlassCard>
          ))}
        </View>
      </View>
    </Screen>
  );
}
