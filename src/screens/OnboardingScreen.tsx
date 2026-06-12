import React, { useCallback, useMemo, useRef, useState } from "react";
import { Dimensions, ListRenderItemInfo, Text, View } from "react-native";
import { LinearGradient } from "expo-linear-gradient";
import { Ionicons } from "@expo/vector-icons";
import { NativeStackScreenProps } from "@react-navigation/native-stack";
import Animated, { FadeInDown, interpolate, useAnimatedScrollHandler, useAnimatedStyle, useSharedValue } from "react-native-reanimated";

import { RootStackParamList } from "@/navigation/types";
import { Screen } from "@/components/Screen";
import { AnimatedPressable } from "@/components/AnimatedPressable";
import { PrimaryButton } from "@/components/PrimaryButton";

type Props = NativeStackScreenProps<RootStackParamList, "Onboarding">;

const { width } = Dimensions.get("window");
const ITEM_WIDTH = width - 40;

type Step = {
  key: string;
  icon: keyof typeof Ionicons.glyphMap;
  title: string;
  description: string;
  colors: [string, string, string];
};

const steps: Step[] = [
  {
    key: "discover",
    icon: "sparkles-outline",
    title: "Discover Startup-Ready Projects",
    description: "Browse trending ideas with premium cards, quick signals, and creator credibility built right in.",
    colors: ["#8b5cf6", "#4c1d95", "#111827"],
  },
  {
    key: "collaborate",
    icon: "people-outline",
    title: "Collaborate With Builders",
    description: "Invite designers, developers, and product minds with focused collaboration requests and feedback loops.",
    colors: ["#7c3aed", "#4338ca", "#111827"],
  },
  {
    key: "fund",
    icon: "briefcase-outline",
    title: "Connect With Sponsors",
    description: "Present your concept with confidence and move from concept to funding-ready momentum.",
    colors: ["#6d28d9", "#312e81", "#0f172a"],
  },
];

export function OnboardingScreen({ navigation }: Props) {
  const [index, setIndex] = useState(0);
  const listRef = useRef<Animated.FlatList<Step>>(null);
  const scrollX = useSharedValue(0);

  const onScroll = useAnimatedScrollHandler((event) => {
    scrollX.value = event.contentOffset.x;
  });

  const onViewableItemsChanged = useRef(({ viewableItems }: { viewableItems: Array<{ index: number | null }> }) => {
    if (viewableItems[0]?.index != null) setIndex(viewableItems[0].index);
  }).current;

  const viewabilityConfig = useMemo(() => ({ viewAreaCoveragePercentThreshold: 60 }), []);

  const goNext = useCallback(() => {
    if (index >= steps.length - 1) {
      navigation.replace("Welcome");
      return;
    }
    listRef.current?.scrollToIndex({ index: index + 1, animated: true });
  }, [index, navigation]);

  const skip = useCallback(() => navigation.replace("Welcome"), [navigation]);

  const renderItem = ({ item, index: itemIndex }: ListRenderItemInfo<Step>) => {
    const cardStyle = useAnimatedStyle(() => {
      const input = [(itemIndex - 1) * width, itemIndex * width, (itemIndex + 1) * width];
      const scale = interpolate(scrollX.value, input, [0.92, 1, 0.92]);
      const opacity = interpolate(scrollX.value, input, [0.5, 1, 0.5]);
      return { transform: [{ scale }], opacity };
    });

    return (
      <View style={{ width }} className="px-5">
        <Animated.View entering={FadeInDown.duration(420).delay(80)} style={cardStyle}>
          <LinearGradient colors={item.colors} start={{ x: 0, y: 0 }} end={{ x: 1, y: 1 }} className="min-h-[440px] rounded-[34px] border border-white/12 p-7">
            <View className="h-20 w-20 items-center justify-center rounded-[24px] bg-white/12">
              <Ionicons name={item.icon} size={34} color="#fff" />
            </View>
            <Text className="mt-10 text-4xl font-black leading-[46px] text-white">{item.title}</Text>
            <Text className="mt-5 text-base leading-7 text-white/78">{item.description}</Text>
            <View className="mt-auto rounded-2xl border border-white/10 bg-black/15 px-4 py-3">
              <Text className="text-sm font-semibold text-white/85">Step {itemIndex + 1} of {steps.length}</Text>
            </View>
          </LinearGradient>
        </Animated.View>
      </View>
    );
  };

  return (
    <Screen scroll={false} contentClassName="justify-between pb-10">
      <View className="flex-row items-center justify-between px-1 pb-3">
        <Text className="text-xl font-black text-white">DevBridge</Text>
        <AnimatedPressable onPress={skip} className="rounded-full border border-white/15 bg-white/8 px-4 py-2">
          <Text className="text-sm font-bold text-violet-200">Skip</Text>
        </AnimatedPressable>
      </View>

      <Animated.FlatList
        ref={listRef}
        data={steps}
        keyExtractor={(item) => item.key}
        horizontal
        pagingEnabled
        bounces={false}
        showsHorizontalScrollIndicator={false}
        renderItem={renderItem}
        onScroll={onScroll}
        scrollEventThrottle={16}
        onViewableItemsChanged={onViewableItemsChanged}
        viewabilityConfig={viewabilityConfig}
      />

      <View className="mt-6 gap-4 px-1">
        <View className="flex-row items-center justify-center gap-2">
          {steps.map((step, dotIndex) => {
            const active = dotIndex === index;
            return (
              <View key={step.key} className={`h-2 rounded-full ${active ? "w-8 bg-violet-300" : "w-2 bg-white/35"}`} />
            );
          })}
        </View>
        <PrimaryButton label={index === steps.length - 1 ? "Start Building" : "Next"} onPress={goNext} />
      </View>
    </Screen>
  );
}
