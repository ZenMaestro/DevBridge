import "react-native-gesture-handler";

import React from "react";
import { NavigationContainer, DarkTheme as NavigationDarkTheme, DefaultTheme as NavigationLightTheme } from "@react-navigation/native";
import { GestureHandlerRootView } from "react-native-gesture-handler";
import { enableScreens } from "react-native-screens";
import { StatusBar } from "expo-status-bar";
import { useColorScheme } from "react-native";
import { RootNavigator } from "@/navigation/RootNavigator";
import { ThemeProvider, useTheme } from "@/context/ThemeContext";

enableScreens();

export default function App() {
  return (
    <ThemeProvider>
      <InnerApp />
    </ThemeProvider>
  );
}

function InnerApp() {
  const colorScheme = useColorScheme();
  const { effective } = useTheme();

  const theme = effective === "dark" || colorScheme === "dark" ? NavigationDarkTheme : NavigationLightTheme;

  return (
    <GestureHandlerRootView style={{ flex: 1 }}>
      <NavigationContainer theme={theme}>
        <RootNavigator />
        <StatusBar style={effective === "dark" ? "light" : "dark"} />
      </NavigationContainer>
    </GestureHandlerRootView>
  );
}
