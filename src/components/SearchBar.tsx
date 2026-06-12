import React from "react";
import { TextInput, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { GlassCard } from "./GlassCard";

interface SearchBarProps {
  placeholder?: string;
}

export function SearchBar({ placeholder = "Search projects, developers, sponsors..." }: SearchBarProps) {
  return (
    <GlassCard>
      <View className="flex-row items-center gap-3 rounded-2xl border border-white/10 bg-white/8 px-4 py-3">
        <Ionicons name="search-outline" size={18} color="rgba(255,255,255,0.7)" />
        <TextInput
          placeholder={placeholder}
          placeholderTextColor="rgba(255,255,255,0.45)"
          className="flex-1 text-[15px] text-white"
        />
      </View>
    </GlassCard>
  );
}
