import React from "react";
import { Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";

import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { PrimaryButton } from "@/components/PrimaryButton";
import { reviews } from "@/data/mock";

export function ReviewsScreen() {
  return (
    <Screen>
      <ScreenHeader title="Reviews & Feedback" subtitle="Collect ratings and keep the product conversation moving." />
      <View className="gap-4 pb-6">
        <GlassCard>
          <View className="items-center gap-2 py-2">
            <Text className="text-5xl font-black text-white">4.6</Text>
            <View className="flex-row gap-1">
              {Array.from({ length: 5 }).map((_, index) => (
                <Ionicons key={String(index)} name="star" size={18} color="#fbbf24" />
              ))}
            </View>
            <Text className="text-sm text-white/65">128 reviews</Text>
          </View>
        </GlassCard>

        <View className="gap-3">
          {reviews.map((review) => (
            <GlassCard key={review.id}>
              <View className="gap-3">
                <View className="flex-row items-start justify-between">
                  <View>
                    <Text className="text-base font-bold text-white">{review.name}</Text>
                    <Text className="text-sm text-white/55">{review.role}</Text>
                  </View>
                  <Text className="text-xs font-semibold text-white/45">{review.time}</Text>
                </View>
                <View className="flex-row gap-1">
                  {Array.from({ length: review.rating }).map((_, index) => (
                    <Ionicons key={String(index)} name="star" size={15} color="#fbbf24" />
                  ))}
                </View>
                <Text className="text-sm leading-6 text-white/68">{review.comment}</Text>
              </View>
            </GlassCard>
          ))}
        </View>

        <GlassCard>
          <View className="gap-3">
            <Text className="text-base font-bold text-white">Write a Review</Text>
            <View className="h-32 rounded-[20px] border border-white/10 bg-white/8 px-4 py-4">
              <Text className="text-sm text-white/45">Share what worked well and what could improve...</Text>
            </View>
            <PrimaryButton label="Write a Review" onPress={() => undefined} />
          </View>
        </GlassCard>
      </View>
    </Screen>
  );
}
