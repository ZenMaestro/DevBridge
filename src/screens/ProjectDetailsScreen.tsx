import React from "react";
import { ScrollView, Text, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { NativeStackScreenProps } from "@react-navigation/native-stack";

import { RootStackParamList } from "@/navigation/types";
import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { PrimaryButton } from "@/components/PrimaryButton";
import { ProjectCard } from "@/components/ProjectCard";
import { trendingProjects, featuredProject } from "@/data/mock";

type Props = NativeStackScreenProps<RootStackParamList, "ProjectDetails">;

const activeProject = featuredProject;

export function ProjectDetailsScreen({ navigation }: Props) {
  return (
    <Screen>
      <ScreenHeader title="Project Details" subtitle="A clean, sponsor-ready project showcase." onBack={() => navigation.goBack()} rightIcon="share-outline" />
      <ScrollView showsVerticalScrollIndicator={false} contentContainerStyle={{ paddingBottom: 120 }}>
        <View className="gap-4">
          <ProjectCard project={activeProject} onPress={() => undefined} />

          <GlassCard>
            <View className="gap-4">
              <View className="flex-row items-center justify-between">
                {[
                  { label: "Rating", value: "4.8" },
                  { label: "Views", value: "12.4k" },
                  { label: "Saves", value: "1.8k" },
                ].map((stat) => (
                  <View key={stat.label} className="items-center">
                    <Text className="text-2xl font-black text-white">{stat.value}</Text>
                    <Text className="mt-1 text-xs uppercase tracking-[0.16em] text-white/45">{stat.label}</Text>
                  </View>
                ))}
              </View>

              <Text className="text-sm leading-6 text-white/68">
                {activeProject.description} This listing blends premium visuals with practical product signals like live demo buttons, tech stack chips, and structured feedback.
              </Text>

              <View className="flex-row flex-wrap gap-2">
                {activeProject.tags.map((tag) => (
                  <View key={tag} className="rounded-full border border-white/10 bg-white/8 px-3 py-2">
                    <Text className="text-xs font-semibold text-white/75">{tag}</Text>
                  </View>
                ))}
              </View>
            </View>
          </GlassCard>

          <View className="gap-3">
            <PrimaryButton label="Live Demo" onPress={() => undefined} />
            <View className="flex-row gap-3">
              <View className="flex-1">
                <PrimaryButton label="Reviews" variant="ghost" onPress={() => navigation.navigate("Reviews")} />
              </View>
              <View className="flex-1">
                <PrimaryButton label="Collaborate" variant="ghost" onPress={() => navigation.navigate("Collaboration")} />
              </View>
            </View>
            <PrimaryButton label="Sponsor Connection" variant="ghost" onPress={() => navigation.navigate("SponsorConnection")} />
          </View>

          <View>
            <Text className="mb-3 text-lg font-bold text-white">More Projects</Text>
            <View className="gap-4">
              {trendingProjects.slice(0, 2).map((project) => (
                <ProjectCard key={project.id} project={project} compact onPress={() => undefined} />
              ))}
            </View>
          </View>
        </View>
      </ScrollView>
    </Screen>
  );
}
