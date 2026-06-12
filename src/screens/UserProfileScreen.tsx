import React from "react";
import { Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";

import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { PrimaryButton } from "@/components/PrimaryButton";
import { trendingProjects } from "@/data/mock";
import { AnimatedPressable } from "@/components/AnimatedPressable";
import { ThemeToggle } from "@/components/ThemeToggle";

export function UserProfileScreen({ navigation }: any) {
  const rootNavigation = navigation.getParent?.();

  return (
    <Screen>
      <ScreenHeader title="My Profile" subtitle="Manage your projects, feedback, and account settings." rightIcon="settings-outline" onRightPress={() => rootNavigation?.navigate("AdminDashboard")} />
      <View className="gap-4 pb-6">
        <GlassCard>
          <View className="items-center gap-3 py-3">
            <View className="h-20 w-20 items-center justify-center rounded-[28px] bg-violet-500/20">
              <Text className="text-2xl font-black text-white">RV</Text>
            </View>
            <Text className="text-2xl font-black text-white">Rohan Verma</Text>
            <Text className="text-sm text-white/65">Developer • Bangalore, India</Text>
            <AnimatedPressable className="rounded-full border border-white/10 bg-white/8 px-4 py-2">
              <Text className="text-sm font-bold text-white">Edit Profile</Text>
            </AnimatedPressable>
          </View>
        </GlassCard>

        <View className="flex-row gap-3">
          {[
            { label: "Projects", value: "12" },
            { label: "Reviews", value: "34" },
            { label: "Followers", value: "256" },
            { label: "Following", value: "128" },
          ].map((stat) => (
            <GlassCard key={stat.label}>
              <View className="w-[74px] items-center gap-1 py-1">
                <Text className="text-xl font-black text-white">{stat.value}</Text>
                <Text className="text-[10px] uppercase tracking-[0.14em] text-white/45">{stat.label}</Text>
              </View>
            </GlassCard>
          ))}
        </View>

        <View>
          <View className="mb-3 flex-row items-center justify-between">
            <Text className="text-lg font-bold text-white">My Projects</Text>
            <Text className="text-sm font-bold text-violet-200">See All</Text>
          </View>
          <View className="gap-3">
            {trendingProjects.slice(0, 3).map((project) => (
              <GlassCard key={project.id}>
                <View className="flex-row items-center justify-between">
                  <View>
                    <Text className="text-base font-bold text-white">{project.name}</Text>
                    <Text className="text-sm text-white/60">{project.category}</Text>
                  </View>
                  <Text className="text-sm font-bold text-violet-200">{project.stars}★</Text>
                </View>
              </GlassCard>
            ))}
          </View>
        </View>

        <GlassCard>
          <View className="gap-3">
            {[
              { label: "Notifications", icon: "notifications-outline" },
              { label: "Saved Projects", icon: "bookmark-outline" },
              { label: "Admin Dashboard", icon: "shield-checkmark-outline" },
            ].map((item) => (
              <AnimatedPressable key={item.label} className="flex-row items-center justify-between rounded-2xl border border-white/10 bg-white/8 px-4 py-4" onPress={() => item.label === "Admin Dashboard" && rootNavigation?.navigate("AdminDashboard")}>
                <View className="flex-row items-center gap-3">
                  <View className="h-10 w-10 items-center justify-center rounded-2xl bg-violet-500/20">
                    <Ionicons name={item.icon as keyof typeof Ionicons.glyphMap} size={18} color="#fff" />
                  </View>
                  <Text className="text-sm font-semibold text-white">{item.label}</Text>
                </View>
                <Ionicons name="chevron-forward" size={16} color="rgba(255,255,255,0.6)" />
              </AnimatedPressable>
            ))}
          </View>
        </GlassCard>

        <GlassCard>
          <View>
            <ThemeToggle />
          </View>
        </GlassCard>

        <PrimaryButton label="Logout" variant="ghost" onPress={() => rootNavigation?.navigate("Welcome")} />
      </View>
    </Screen>
  );
}
