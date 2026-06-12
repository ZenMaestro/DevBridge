import React from "react";
import { Text, TextInput, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { PrimaryButton } from "@/components/PrimaryButton";
import { AnimatedPressable } from "@/components/AnimatedPressable";

const categories = ["AI / SaaS", "Healthcare", "Education", "Travel", "FinTech"];

export function ProjectUploadScreen() {
  return (
    <Screen>
      <ScreenHeader title="Upload Project" subtitle="Create a polished listing with media, tags, and a clear story." />
      <View className="gap-4 pb-6">
        <GlassCard>
          <View className="items-center gap-3 py-4">
            <View className="h-20 w-20 items-center justify-center rounded-full bg-violet-500/20">
              <Ionicons name="images-outline" size={34} color="#fff" />
            </View>
            <Text className="text-base font-bold text-white">Upload Images</Text>
            <Text className="text-sm text-white/65">Max 5 images</Text>
          </View>
        </GlassCard>

        {[
          "Project Title",
          "Description",
          "Project Link (Optional)",
        ].map((placeholder) => (
          <GlassCard key={placeholder}>
            <TextInput
              placeholder={placeholder}
              placeholderTextColor="rgba(255,255,255,0.45)"
              multiline={placeholder === "Description"}
              numberOfLines={placeholder === "Description" ? 5 : 1}
              className="min-h-[54px] rounded-[20px] border border-white/10 bg-white/8 px-4 py-4 text-[15px] text-white"
            />
          </GlassCard>
        ))}

        <GlassCard>
          <View className="gap-3">
            <Text className="text-sm font-semibold text-white/70">Category</Text>
            <View className="flex-row flex-wrap gap-2">
              {categories.map((category, index) => (
                <AnimatedPressable key={category} className={`rounded-full px-4 py-2 ${index === 0 ? "bg-violet-500" : "bg-white/8"}`}>
                  <Text className={`text-sm font-bold ${index === 0 ? "text-white" : "text-white/72"}`}>{category}</Text>
                </AnimatedPressable>
              ))}
            </View>
          </View>
        </GlassCard>

        <GlassCard>
          <View className="gap-3">
            <Text className="text-sm font-semibold text-white/70">Tags</Text>
            <View className="flex-row flex-wrap gap-2">
              {["AI", "Mobile", "Startup", "B2B", "Open Source", "Design"].map((tag) => (
                <View key={tag} className="rounded-full border border-white/10 bg-white/8 px-3 py-2">
                  <Text className="text-xs font-semibold text-white/75">#{tag}</Text>
                </View>
              ))}
            </View>
          </View>
        </GlassCard>

        <PrimaryButton label="Upload Project" onPress={() => undefined} />
      </View>
    </Screen>
  );
}
