import React, { useState } from "react";
import { Text, TextInput, View } from "react-native";
import { Ionicons } from "@expo/vector-icons";
import { NativeStackScreenProps } from "@react-navigation/native-stack";

import { RootStackParamList } from "@/navigation/types";
import { Screen } from "@/components/Screen";
import { ScreenHeader } from "@/components/ScreenHeader";
import { GlassCard } from "@/components/GlassCard";
import { PrimaryButton } from "@/components/PrimaryButton";
import { AnimatedPressable } from "@/components/AnimatedPressable";

type Props = NativeStackScreenProps<RootStackParamList, "Register">;

const roles = ["Developer", "Founder", "Designer", "Sponsor"];

export function RegisterScreen({ navigation }: Props) {
  const [selectedRole, setSelectedRole] = useState("Developer");

  return (
    <Screen>
      <ScreenHeader title="Create Account" subtitle="Join DevBridge and turn your ideas into reality." onBack={() => navigation.goBack()} />
      <GlassCard>
        <View className="gap-4">
          {[
            { icon: "person-outline", placeholder: "Full Name" },
            { icon: "mail-outline", placeholder: "Email" },
            { icon: "lock-closed-outline", placeholder: "Password" },
            { icon: "lock-closed-outline", placeholder: "Confirm Password" },
          ].map((field) => (
            <View key={field.placeholder} className="flex-row items-center gap-3 rounded-2xl border border-white/10 bg-white/8 px-4 py-4">
              <Ionicons name={field.icon as keyof typeof Ionicons.glyphMap} size={18} color="rgba(255,255,255,0.65)" />
              <TextInput placeholder={field.placeholder} placeholderTextColor="rgba(255,255,255,0.45)" className="flex-1 text-[15px] text-white" secureTextEntry={field.placeholder.includes("Password")} />
            </View>
          ))}

          <View className="rounded-2xl border border-white/10 bg-white/8 px-4 py-4">
            <Text className="mb-3 text-sm font-semibold text-white/70">I am a</Text>
            <View className="flex-row flex-wrap gap-2">
              {roles.map((role) => {
                const active = selectedRole === role;
                return (
                  <AnimatedPressable key={role} onPress={() => setSelectedRole(role)} className={`rounded-full px-4 py-2 ${active ? "bg-violet-500" : "bg-white/8"}`}>
                    <Text className={`text-sm font-bold ${active ? "text-white" : "text-white/70"}`}>{role}</Text>
                  </AnimatedPressable>
                );
              })}
            </View>
          </View>

          <PrimaryButton label="Register" onPress={() => navigation.replace("Main")} />
        </View>
      </GlassCard>

      <AnimatedPressable onPress={() => navigation.navigate("Login")} className="mt-5 items-center pb-4">
        <Text className="text-sm text-white/65">
          Already have an account? <Text className="font-bold text-violet-200">Login</Text>
        </Text>
      </AnimatedPressable>
    </Screen>
  );
}
