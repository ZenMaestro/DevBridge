import React from "react";
import { ScrollView, Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { SearchBar } from "@/components/SearchBar";
import { SectionHeader } from "@/components/SectionHeader";
import { GlassCard } from "@/components/GlassCard";
import { ProjectCard } from "@/components/ProjectCard";
import { AnimatedPressable } from "@/components/AnimatedPressable";
import { featuredProject, trendingProjects } from "@/data/mock";

export function HomeScreen({ navigation }: any) {
  const rootNavigation = navigation.getParent?.();

  return (
    <Screen>
      <ScreenHeader title="DevBridge" subtitle="Connect, showcase, and grow your project." rightIcon="notifications-outline" onRightPress={() => navigation.navigate("Notifications")} />
      <ScrollView showsVerticalScrollIndicator={false} contentContainerStyle={{ paddingBottom: 120 }}>
        <View className="gap-4">
          <SearchBar />

          <GlassCard>
            <View className="overflow-hidden rounded-[24px] bg-white/6 p-5">
              <View className="flex-row items-start justify-between">
                <View className="flex-1 pr-4">
                  <Text className="text-sm font-bold uppercase tracking-[0.16em] text-violet-200">Featured project</Text>
                  <Text className="mt-2 text-3xl font-black text-white">Turn your idea into impact.</Text>
                  <Text className="mt-2 text-sm leading-6 text-white">
                    Showcase your project, get feedback, connect with sponsors, and build in public with a premium experience.
                  </Text>
                </View>
                <View className="h-20 w-20 items-center justify-center rounded-full bg-violet-500/20">
                  <Ionicons name="rocket-outline" size={34} color="#fff" />
                </View>
              </View>

              <View className="mt-4 flex-row flex-wrap gap-2">
                {["AI", "Funding", "Community", "Growth"].map((chip) => (
                  <View key={chip} className="rounded-full border border-white/10 bg-white/8 px-3 py-2">
                    <Text className="text-xs font-semibold text-white/75">{chip}</Text>
                  </View>
                ))}
              </View>
            </View>
          </GlassCard>

          <View className="flex-row gap-3">
            {[
              { label: "Projects", value: "534", icon: "grid-outline" },
              { label: "Sponsors", value: "89", icon: "briefcase-outline" },
              { label: "Reviews", value: "1.2k", icon: "star-outline" },
            ].map((stat) => (
              <GlassCard key={stat.label}>
                <View className="w-[104px] items-start gap-3 p-1">
                  <View className="h-10 w-10 items-center justify-center rounded-2xl bg-white/10">
                    <Ionicons name={stat.icon as keyof typeof Ionicons.glyphMap} size={18} color="#fff" />
                  </View>
                  <Text className="text-2xl font-black text-white">{stat.value}</Text>
                  <Text className="text-xs font-semibold uppercase tracking-[0.14em] text-white/50">{stat.label}</Text>
                </View>
              </GlassCard>
            ))}
          </View>

          <View>
            <SectionHeader title="Trending Projects" actionLabel="See All" onAction={() => rootNavigation?.navigate("ProjectDetails", { projectId: featuredProject.id })} />
            <View className="gap-4">
              {trendingProjects.map((project) => (
                <ProjectCard key={project.id} project={project} onPress={() => rootNavigation?.navigate("ProjectDetails", { projectId: project.id })} compact />
              ))}
            </View>
          </View>

          <View>
            <SectionHeader title="Quick Actions" />
            <View className="flex-row flex-wrap gap-3">
              {[
                { label: "Upload Project", icon: "cloud-upload-outline", action: () => navigation.navigate("ProjectUpload") },
                { label: "Reviews", icon: "star-outline", action: () => rootNavigation?.navigate("Reviews") },
                { label: "Collaboration", icon: "people-outline", action: () => rootNavigation?.navigate("Collaboration") },
                { label: "Sponsors", icon: "briefcase-outline", action: () => rootNavigation?.navigate("SponsorConnection") },
              ].map((item) => (
                <AnimatedPressable key={item.label} onPress={item.action} className="w-[48%]">
                  <GlassCard>
                    <View className="items-start gap-3 p-1">
                      <View className="h-11 w-11 items-center justify-center rounded-2xl bg-violet-500/20">
                        <Ionicons name={item.icon as keyof typeof Ionicons.glyphMap} size={20} color="#fff" />
                      </View>
                      <Text className="text-sm font-bold text-white">{item.label}</Text>
                    </View>
                  </GlassCard>
                </AnimatedPressable>
              ))}
            </View>
          </View>
        </View>
      </ScrollView>
    </Screen>
  );
}
