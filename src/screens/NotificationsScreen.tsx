import React from "react";
import { Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";

import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { notifications } from "@/data/mock";

export function NotificationsScreen() {
  return (
    <Screen>
      <ScreenHeader title="Notifications" subtitle="Stay on top of project activity and community updates." />
      <View className="gap-3 pb-6">
        {notifications.map((notification) => (
          <GlassCard key={notification.id}>
            <View className="flex-row items-start gap-3">
              <View className="h-11 w-11 items-center justify-center rounded-2xl bg-violet-500/20">
                <Ionicons name={notification.icon as keyof typeof Ionicons.glyphMap} size={18} color="#fff" />
              </View>
              <View className="flex-1">
                <View className="flex-row items-start justify-between gap-3">
                  <Text className="flex-1 text-base font-bold text-white">{notification.title}</Text>
                  <Text className="text-xs font-semibold text-white/40">{notification.time}</Text>
                </View>
                <Text className="mt-1 text-sm leading-6 text-white/65">{notification.subtitle}</Text>
              </View>
            </View>
          </GlassCard>
        ))}
      </View>
    </Screen>
  );
}
