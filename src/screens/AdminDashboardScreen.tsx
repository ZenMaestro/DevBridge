import React from "react";
import { Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";

import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { dashboardStats, adminProjects } from "@/data/mock";

export function AdminDashboardScreen() {
  return (
    <Screen>
      <ScreenHeader title="Admin Dashboard" subtitle="A high-level control room for the DevBridge marketplace." rightIcon="notifications-outline" />
      <View className="gap-4 pb-6">
        <View className="flex-row flex-wrap gap-3">
          {dashboardStats.map((stat) => (
            <GlassCard key={stat.label}>
              <View className="w-[46%] min-w-[150px] gap-2 p-1">
                <Text className="text-xs uppercase tracking-[0.16em] text-white/45">{stat.label}</Text>
                <Text className="text-3xl font-black text-white">{stat.value}</Text>
              </View>
            </GlassCard>
          ))}
        </View>

        <GlassCard>
          <View className="gap-3">
            <View className="flex-row items-center justify-between">
              <Text className="text-base font-bold text-white">Recent Projects</Text>
              <Text className="text-sm font-bold text-violet-200">See All</Text>
            </View>
            {adminProjects.map((project) => (
              <View key={project.name} className="flex-row items-center justify-between rounded-2xl border border-white/10 bg-white/8 px-4 py-4">
                <View className="flex-row items-center gap-3">
                  <View className="h-10 w-10 items-center justify-center rounded-2xl bg-violet-500/20">
                    <Ionicons name="cube-outline" size={18} color="#fff" />
                  </View>
                  <View>
                    <Text className="text-sm font-bold text-white">{project.name}</Text>
                    <Text className="text-xs text-white/55">{project.author}</Text>
                  </View>
                </View>
                <Ionicons name="chevron-forward" size={16} color="rgba(255,255,255,0.6)" />
              </View>
            ))}
          </View>
        </GlassCard>

        <GlassCard>
          <View className="gap-3">
            <Text className="text-base font-bold text-white">Moderation Actions</Text>
            {[
              "Review flagged submissions",
              "Approve sponsor connections",
              "Audit reported comments",
              "Monitor growth metrics",
            ].map((item, index) => (
              <View key={item} className="flex-row items-center gap-3 rounded-2xl border border-white/10 bg-white/8 px-4 py-3">
                <View className="h-8 w-8 items-center justify-center rounded-full bg-violet-500/20">
                  <Text className="text-xs font-black text-white">{index + 1}</Text>
                </View>
                <Text className="text-sm text-white/75">{item}</Text>
              </View>
            ))}
          </View>
        </GlassCard>
      </View>
    </Screen>
  );
}
