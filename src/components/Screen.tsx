import React, { PropsWithChildren } from "react";
import { KeyboardAvoidingView, Platform, ScrollView, View } from "react-native";
import { SafeAreaView } from "react-native-safe-area-context";
import { GradientBackground } from "./GradientBackground";

type ScreenProps = PropsWithChildren<{
  scroll?: boolean;
  contentClassName?: string;
}>;

export function Screen({ children, scroll = true, contentClassName = "" }: ScreenProps) {
  return (
    <GradientBackground>
      <SafeAreaView className="flex-1">
        <KeyboardAvoidingView behavior={Platform.OS === "ios" ? "padding" : undefined} className="flex-1">
          {scroll ? (
            <ScrollView className={`flex-1 ${contentClassName}`} contentContainerClassName="flex-grow px-5 pb-32 pt-3" showsVerticalScrollIndicator={false}>
              {children}
            </ScrollView>
          ) : (
            <View className={`flex-1 px-5 pt-3 ${contentClassName}`}>{children}</View>
          )}
        </KeyboardAvoidingView>
      </SafeAreaView>
    </GradientBackground>
  );
}
