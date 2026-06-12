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

type Props = NativeStackScreenProps<RootStackParamList, "Login">;

export function LoginScreen({ navigation }: Props) {
  const [remember, setRemember] = useState(true);

  return (
    <Screen>
      <ScreenHeader title="Welcome Back!" subtitle="Login to continue to DevBridge" onBack={() => navigation.goBack()} />
      <GlassCard>
        <View className="gap-4">
          {[
            { icon: "mail-outline", placeholder: "Email" },
            { icon: "lock-closed-outline", placeholder: "Password" },
          ].map((field) => (
            <View key={field.placeholder} className="flex-row items-center gap-3 rounded-2xl border border-white/10 bg-white/8 px-4 py-4">
              <Ionicons name={field.icon as keyof typeof Ionicons.glyphMap} size={18} color="rgba(255,255,255,0.65)" />
              <TextInput placeholder={field.placeholder} placeholderTextColor="rgba(255,255,255,0.45)" className="flex-1 text-[15px] text-white" secureTextEntry={field.placeholder === "Password"} />
            </View>
          ))}

          <View className="flex-row items-center justify-between">
            <AnimatedPressable onPress={() => setRemember((value) => !value)} className="flex-row items-center gap-2">
              <View className={`h-5 w-5 items-center justify-center rounded-md border ${remember ? "border-violet-300 bg-violet-400" : "border-white/20 bg-white/8"}`}>
                {remember ? <Ionicons name="checkmark" size={14} color="#fff" /> : null}
              </View>
              <Text className="text-sm text-white/70">Remember me</Text>
            </AnimatedPressable>
            <Text className="text-sm font-semibold text-violet-200">Forgot Password?</Text>
          </View>

          <PrimaryButton label="Login" onPress={() => navigation.replace("Main")} />
        </View>
      </GlassCard>

      <View className="mt-5 gap-3">
        <Text className="text-center text-xs uppercase tracking-[0.2em] text-white/45">or</Text>
        <View className="gap-3">
          <AnimatedPressable className="flex-row items-center justify-center gap-3 rounded-2xl border border-white/10 bg-white/8 px-5 py-4">
            <Ionicons name="logo-google" size={20} color="#fff" />
            <Text className="font-semibold text-white">Login with Google</Text>
          </AnimatedPressable>
          <AnimatedPressable className="flex-row items-center justify-center gap-3 rounded-2xl border border-white/10 bg-white/8 px-5 py-4">
            <Ionicons name="logo-facebook" size={20} color="#fff" />
            <Text className="font-semibold text-white">Login with Facebook</Text>
          </AnimatedPressable>
        </View>
      </View>

      <AnimatedPressable onPress={() => navigation.navigate("Register")} className="mt-5 items-center pb-4">
        <Text className="text-sm text-white/65">
          Don’t have an account? <Text className="font-bold text-violet-200">Register</Text>
        </Text>
      </AnimatedPressable>
    </Screen>
  );
}
