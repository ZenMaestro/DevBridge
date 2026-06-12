import React from "react";
import { createBottomTabNavigator } from "@react-navigation/bottom-tabs";
import { Ionicons } from "@expo/vector-icons";
import { Platform } from "react-native";

import { HomeScreen } from "@/screens/HomeScreen";
import { ProjectUploadScreen } from "@/screens/ProjectUploadScreen";
import { NotificationsScreen } from "@/screens/NotificationsScreen";
import { UserProfileScreen } from "@/screens/UserProfileScreen";
import { AnimatedTabBarButton } from "@/components/AnimatedTabBarButton";
import { MainTabParamList } from "./types";

const Tab = createBottomTabNavigator<MainTabParamList>();

export function MainTabs() {
  return (
    <Tab.Navigator
      screenOptions={({ route }) => ({
        headerShown: false,
        tabBarActiveTintColor: "#e9ddff",
        tabBarInactiveTintColor: "rgba(255,255,255,0.45)",
        tabBarStyle: {
          position: "absolute",
          left: 16,
          right: 16,
          bottom: Platform.OS === "ios" ? 18 : 14,
          height: 72,
          borderRadius: 24,
          backgroundColor: "rgba(23, 10, 52, 0.92)",
          borderTopWidth: 0,
          shadowColor: "#000",
          shadowOpacity: 0.3,
          shadowOffset: { width: 0, height: 18 },
          shadowRadius: 28,
          elevation: 16,
        },
        tabBarLabelStyle: {
          fontSize: 11,
          fontWeight: "700",
          marginBottom: 6,
        },
        tabBarIcon: ({ color, size }) => {
          const iconMap: Record<string, keyof typeof Ionicons.glyphMap> = {
            Home: "home-outline",
            ProjectUpload: "cloud-upload-outline",
            Notifications: "notifications-outline",
            Profile: "person-outline",
          };

          return <Ionicons name={iconMap[route.name]} size={size + 1} color={color} />;
        },
        tabBarButton: (props) => <AnimatedTabBarButton {...props} />,
      })}
    >
      <Tab.Screen name="Home" component={HomeScreen} />
      <Tab.Screen name="ProjectUpload" component={ProjectUploadScreen} options={{ title: "Upload" }} />
      <Tab.Screen name="Notifications" component={NotificationsScreen} />
      <Tab.Screen name="Profile" component={UserProfileScreen} />
    </Tab.Navigator>
  );
}
