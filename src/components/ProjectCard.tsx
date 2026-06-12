import React from "react";
import { Text, View } from "react-native";
import { LinearGradient } from "expo-linear-gradient";
import { Ionicons } from "@expo/vector-icons";
import { AnimatedPressable } from "./AnimatedPressable";
import { GlassCard } from "./GlassCard";
import { Project } from "@/data/mock";

interface ProjectCardProps {
  project: Project;
  onPress: () => void;
  compact?: boolean;
}

export function ProjectCard({ project, onPress, compact = false }: ProjectCardProps) {
  return (
    <AnimatedPressable onPress={onPress}>
      <GlassCard>
        <View className="space-y-4">
          <LinearGradient colors={project.accent} start={{ x: 0, y: 0 }} end={{ x: 1, y: 1 }} className="h-36 overflow-hidden rounded-[24px] p-4">
            <View className="flex-row items-start justify-between">
              <View className="rounded-full bg-white/18 px-3 py-1">
                <Text className="text-xs font-bold text-white">{project.category}</Text>
              </View>
              <View className="h-12 w-12 items-center justify-center rounded-2xl bg-white/18">
                <Ionicons name={project.icon as keyof typeof Ionicons.glyphMap} size={24} color="#fff" />
              </View>
            </View>
            <View className="mt-auto flex-row items-end justify-between">
              <View className="flex-1 pr-4">
                <Text className="text-2xl font-extrabold text-white" numberOfLines={1}>
                  {project.name}
                </Text>
                <Text className="mt-1 text-sm text-white/85" numberOfLines={2}>
                  {project.tagline}
                </Text>
              </View>
              <View className="rounded-2xl bg-black/15 px-3 py-2">
                <Text className="text-sm font-bold text-white">{project.stars}★</Text>
              </View>
            </View>
          </LinearGradient>

          <View className="gap-3">
            <Text className="text-sm leading-5 text-white/70" numberOfLines={compact ? 2 : 3}>
              {project.description}
            </Text>
            <View className="flex-row flex-wrap gap-2">
              {project.tags.slice(0, compact ? 2 : 4).map((tag) => (
                <View key={tag} className="rounded-full border border-white/10 bg-white/6 px-3 py-1">
                  <Text className="text-xs font-semibold text-white/75">{tag}</Text>
                </View>
              ))}
            </View>
            <View className="flex-row items-center justify-between">
              <View>
                <Text className="text-xs uppercase tracking-[0.16em] text-white/45">by</Text>
                <Text className="text-sm font-bold text-white">{project.author}</Text>
              </View>
              <Text className="text-sm font-bold text-violet-200">{project.metricLabel}</Text>
            </View>
          </View>
        </View>
      </GlassCard>
    </AnimatedPressable>
  );
}
