<div align="center">

<img src="assets/logo.png" alt="DevBridge Logo" width="120" />

# DevBridge

**Bridge the gap between ideas and impact.**

A premium mobile platform where developers showcase projects, gather feedback, find collaborators, and connect with sponsors — all in one ecosystem.

![React Native](https://img.shields.io/badge/React_Native-0.81.5-61DAFB?style=flat-square&logo=react)
![Expo](https://img.shields.io/badge/Expo-54.0-000020?style=flat-square&logo=expo)
![TypeScript](https://img.shields.io/badge/TypeScript-5.9-3178C6?style=flat-square&logo=typescript)
![NativeWind](https://img.shields.io/badge/NativeWind-4.1-38BDF8?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)

<img src="assets/mockup.png" alt="DevBridge App Mockup" width="700" />

</div>

---

## 📖 Table of Contents

- [About](#-about)
- [Features](#-features)
- [Screens](#-screens)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Getting Started](#-getting-started)
- [Navigation Flow](#-navigation-flow)
- [Components](#-components)
- [Theme Support](#-theme-support)
- [Known Limitations](#-known-limitations)
- [Roadmap](#-roadmap)
- [Author](#-author)

---

## 🌉 About

DevBridge is a college project built as a full-featured mobile application frontend for Android. It solves a real problem: developers currently need multiple platforms (GitHub for code, LinkedIn for networking, Kickstarter for funding, Reddit for feedback) to do what DevBridge does in one place.

> **DevBridge bridges developers, collaborators, testers, and sponsors — helping developers transform ideas into successful products.**

---

## ✨ Features

| Feature | Description |
|---|---|
| 🚀 **Project Showcase** | Upload and display projects with rich cards, tech stack tags, ratings, and stats |
| 🤝 **Collaboration Marketplace** | Post team requirements and apply to join other projects |
| 💰 **Sponsor Marketplace** | Browse investors and pitch ideas directly to sponsors |
| ⭐ **Reviews & Feedback** | Community-driven star ratings, written reviews, and bug reports |
| 🔔 **Notifications** | Real-time alerts for team requests, sponsor interest, and reviews |
| 💬 **Messaging** | Direct messages with collaborators and sponsors |
| 🏆 **Developer Reputation** | Levels and badges based on contributions and reviews |
| 🛡️ **Admin Dashboard** | Manage users, approve projects, and view platform analytics |
| 🌗 **Dark / Light / Auto Theme** | Full theme support respecting system color scheme |

---

## 📱 Screens

The app includes **14 screens** across the full user journey:

**Auth Flow**
- `SplashScreen` — Animated brand intro
- `OnboardingScreen` — 3-step animated walkthrough with parallax cards
- `WelcomeScreen` — Login / Register entry point
- `LoginScreen` — Email + password with Remember Me and social login options
- `RegisterScreen` — Registration with role selection (Developer, Founder, Designer, Sponsor)

**Main App (Bottom Tab Navigation)**
- `HomeScreen` — Featured project banner, trending projects, quick stats, and action shortcuts
- `ProjectUploadScreen` — Upload form with image, category, tech stack, GitHub and demo links
- `NotificationsScreen` — Activity feed grouped by type
- `UserProfileScreen` — Profile card, stats, projects, settings, and theme toggle

**Stack Screens (navigated from Home)**
- `ProjectDetailsScreen` — Full project view with stats, tags, reviews, and action buttons
- `ReviewsScreen` — Star ratings and written community feedback
- `CollaborationScreen` — Team requests and collaboration board
- `SponsorConnectionScreen` — Curated sponsor profiles with filter chips
- `MessagingScreen` — Conversation list + live in-app chat
- `AdminDashboardScreen` — Platform stats, project moderation, and user management

---

## 🛠 Tech Stack

| Technology | Version | Purpose |
|---|---|---|
| [React Native](https://reactnative.dev/) | 0.81.5 | Core mobile framework |
| [Expo](https://expo.dev/) | 54.0 | Build tooling and native APIs |
| [TypeScript](https://www.typescriptlang.org/) | 5.9 | Type safety across all screens and components |
| [NativeWind](https://www.nativewind.dev/) | 4.1 | Tailwind CSS utility classes for React Native |
| [React Navigation](https://reactnavigation.org/) | 6 | Stack + bottom tab navigation |
| [React Native Reanimated](https://docs.swmansion.com/react-native-reanimated/) | 4.1 | Smooth animations and gesture-driven transitions |
| [Expo Linear Gradient](https://docs.expo.dev/versions/latest/sdk/linear-gradient/) | 15.0 | Gradient backgrounds and card accents |
| [Expo Blur](https://docs.expo.dev/versions/latest/sdk/blur-view/) | 15.0 | Glassmorphism card effect |
| [Expo Vector Icons](https://icons.expo.fyi/) | 15.0 | Ionicons throughout the UI |

---

## 📁 Project Structure

```
DevBridge/
├── App.tsx                        # App entry point and navigation container
├── app.json                       # Expo configuration
├── assets/                        # Images, icons, and demo GIFs
│   ├── logo.png
│   ├── mockup.png
│   └── demo-theme-toggle.gif
├── src/
│   ├── navigation/
│   │   ├── RootNavigator.tsx      # Root stack navigator (all screens)
│   │   ├── MainTabs.tsx           # Bottom tab navigator
│   │   └── types.ts               # Typed param lists for all routes
│   ├── screens/
│   │   ├── SplashScreen.tsx
│   │   ├── OnboardingScreen.tsx
│   │   ├── WelcomeScreen.tsx
│   │   ├── LoginScreen.tsx
│   │   ├── RegisterScreen.tsx
│   │   ├── HomeScreen.tsx
│   │   ├── ProjectDetailsScreen.tsx
│   │   ├── ProjectUploadScreen.tsx
│   │   ├── ReviewsScreen.tsx
│   │   ├── CollaborationScreen.tsx
│   │   ├── SponsorConnectionScreen.tsx
│   │   ├── MessagingScreen.tsx
│   │   ├── NotificationsScreen.tsx
│   │   ├── UserProfileScreen.tsx
│   │   └── AdminDashboardScreen.tsx
│   ├── components/
│   │   ├── GlassCard.tsx          # Blur-backed glassmorphism card
│   │   ├── GradientBackground.tsx # Full-screen purple gradient base
│   │   ├── PrimaryButton.tsx      # Primary and ghost button variants
│   │   ├── ProjectCard.tsx        # Rich project display card
│   │   ├── AnimatedPressable.tsx  # Scale-on-press touchable wrapper
│   │   ├── AnimatedTabBarButton.tsx # Reanimated bottom tab button
│   │   ├── Screen.tsx             # Safe area + scroll wrapper
│   │   ├── ScreenHeader.tsx       # Title, subtitle, and icon header
│   │   ├── SearchBar.tsx          # Styled search input
│   │   ├── SectionHeader.tsx      # Section title with optional action
│   │   └── ThemeToggle.tsx        # Auto / Dark / Light switcher
│   ├── context/
│   │   └── ThemeContext.tsx       # Theme state and provider
│   └── data/
│       └── mock.ts                # All mock data — projects, sponsors, reviews, etc.
├── global.css                     # NativeWind base styles
├── tailwind.config.js
└── tsconfig.json
```

---

## 🚀 Getting Started

### Prerequisites

- [Node.js](https://nodejs.org/) 18 or higher
- [Expo CLI](https://docs.expo.dev/get-started/installation/) — `npm install -g expo-cli`
- [Expo Go](https://expo.dev/go) app on your Android device, **or** an Android emulator

### Installation

```bash
# Clone the repository
git clone https://github.com/ZenMaestro/DevBridge.git
cd DevBridge

# Install dependencies
npm install

# Start the development server
npm run start
```

Then scan the QR code with Expo Go on your Android device, or press `a` to open in an Android emulator.

### Run on Android directly

```bash
npm run android
```

---

## 🗺 Navigation Flow

```
Splash
  └── Onboarding (3-step walkthrough)
        └── Welcome
              ├── Login ──────────────────────────┐
              └── Register ───────────────────────┤
                                                  ↓
                                            Main (Bottom Tabs)
                                            ├── Home
                                            │     ├── ProjectDetails
                                            │     │     ├── Reviews
                                            │     │     ├── Collaboration
                                            │     │     └── SponsorConnection
                                            │     ├── Messaging
                                            │     └── AdminDashboard
                                            ├── Upload Project
                                            ├── Notifications
                                            └── Profile
                                                  └── AdminDashboard
```

---

## 🧩 Components

| Component | Description |
|---|---|
| `GlassCard` | Blurred glassmorphism surface using `expo-blur`, adapts to light/dark theme |
| `GradientBackground` | Deep purple gradient base with ambient glow orbs |
| `PrimaryButton` | Solid violet primary button and ghost outline variant |
| `ProjectCard` | Full project card with gradient header, tags, author, and metric label |
| `AnimatedPressable` | Wraps any content with a subtle scale-down press animation via Reanimated |
| `AnimatedTabBarButton` | Tab bar button with lift + highlight animation on active state |
| `Screen` | SafeAreaView + optional ScrollView wrapper with consistent background |
| `ScreenHeader` | Reusable header with title, subtitle, optional back button and right icon |
| `SearchBar` | Styled search input with icon |
| `SectionHeader` | Section label with optional "See All" action |
| `ThemeToggle` | Cycles between Auto, Dark, and Light modes |

---

## 🌗 Theme Support

DevBridge supports three theme modes toggled from the Profile screen:

- **Auto** — follows the device system setting
- **Dark** — deep navy and violet dark theme
- **Light** — clean light surfaces

The theme context is provided at the root level via `ThemeContext.tsx` and consumed by `GlassCard` and `GradientBackground`.

```
Profile → Theme → tap to cycle: Auto → Dark → Light
```

![Theme Toggle Demo](assets/demo-theme-toggle.gif)

---

## ⚠️ Known Limitations

- **Frontend only** — no backend or database. All data is mocked in `src/data/mock.ts`.
- Authentication does not validate credentials — any input navigates to the main app.
- Messaging state resets on screen unmount (no persistence layer yet).
- Project upload form captures input but does not submit anywhere.

---

## 🗓 Roadmap

Future versions could include:

- [ ] Node.js + Express REST API backend
- [ ] MongoDB database for users, projects, and messages
- [ ] JWT-based authentication
- [ ] Real-time messaging with Socket.io
- [ ] Push notifications via Expo Notifications
- [ ] Cloud image uploads via Cloudinary
- [ ] GitHub OAuth integration
- [ ] Project search with filters and sorting

---

## 👨‍💻 Author

Built as a college project to demonstrate full-featured mobile UI development with React Native.

**Tech used:** React Native · Expo · TypeScript · NativeWind · Reanimated · React Navigation

---

<div align="center">

Made with 💜 using React Native + Expo

</div>
