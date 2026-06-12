import React from "react";
import { Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";

import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { PrimaryButton } from "@/components/PrimaryButton";
import { collaborationRequests } from "@/data/mock";
import { AnimatedPressable } from "@/components/AnimatedPressable";

export function CollaborationScreen() {
  return (
    <Screen>
      <ScreenHeader title="Collaborate" subtitle="Manage requests and keep the work moving forward." />
      <View className="gap-4 pb-6">
        <GlassCard>
          <View className="gap-4">
            <View className="flex-row items-center justify-between">
              <View>
                <Text className="text-base font-bold text-white">Team Requests</Text>
                <Text className="text-sm text-white/60">New requests are grouped by project.</Text>
              </View>
              <View className="h-12 w-12 items-center justify-center rounded-2xl bg-violet-500/20">
                <Ionicons name="people-outline" size={22} color="#fff" />
              </View>
            </View>
          </View>
        </GlassCard>

        <View className="gap-3">
          {collaborationRequests.map((request) => (
            <GlassCard key={request.id}>
              <View className="gap-3">
                <View className="flex-row items-start gap-3">
                  <View className="h-12 w-12 items-center justify-center rounded-2xl bg-violet-500/20">
                    <Text className="text-sm font-black text-white">{request.avatar}</Text>
                  </View>
                  <View className="flex-1">
                    <Text className="text-base font-bold text-white">{request.name}</Text>
                    <Text className="text-sm text-white/60">{request.role}</Text>
                    <Text className="mt-1 text-sm font-semibold text-violet-200">{request.project}</Text>
                  </View>
                </View>
                <Text className="text-sm leading-6 text-white/68">{request.message}</Text>
                <View className="flex-row gap-3">
                  <View className="flex-1">
                    <PrimaryButton label="Accept" onPress={() => undefined} />
                  </View>
                  <View className="flex-1">
                    <PrimaryButton label="Decline" variant="ghost" onPress={() => undefined} />
                  </View>
                </View>
              </View>
            </GlassCard>
          ))}
        </View>

        <GlassCard>
          <View className="gap-3">
            <Text className="text-base font-bold text-white">Collaboration Board</Text>
            {[
              "Assign onboarding tasks",
              "Share design references",
              "Lock API boundaries",
              "Schedule weekly syncs",
            ].map((step, index) => (
              <View key={step} className="flex-row items-center gap-3 rounded-2xl border border-white/10 bg-white/8 px-4 py-3">
                <View className="h-8 w-8 items-center justify-center rounded-full bg-violet-500/20">
                  <Text className="text-xs font-black text-white">{index + 1}</Text>
                </View>
                <Text className="text-sm text-white/75">{step}</Text>
              </View>
            ))}
          </View>
        </GlassCard>
      </View>
    </Screen>
  );
}
