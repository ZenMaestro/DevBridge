# DevBridge

DevBridge is a premium mobile frontend built with React Native Expo, TypeScript, NativeWind, React Navigation, Expo Vector Icons, and React Native Reanimated.

## What’s Included

- Splash, welcome, login, and registration flows
- Bottom tab navigation plus stack navigation for detail screens
- 13 polished UI screens built with mock data only
- Glassmorphism cards, purple gradients, rounded surfaces, and dark-friendly styling
- Reusable UI components for cards, buttons, headers, and search

## Stack

- Expo
- TypeScript
- NativeWind
- React Navigation
- Expo Linear Gradient
- Expo Blur
- Expo Vector Icons
- React Native Reanimated
- Kotlin

## Run It

```bash
npm install
npm run start
```

Then open the app in Expo Go, an emulator, or a simulator.

## Theme

- DevBridge supports Auto / Light / Dark modes. Toggle the UI theme from the profile screen: open `Profile` -> `Theme` and tap the control to cycle between `Auto`, `Dark`, and `Light`.
- The app respects system color scheme when `Auto` is selected.

Demo (placeholder):

![Theme Toggle Demo](assets/demo-theme-toggle.gif)

## Project Structure

- `App.tsx` app entry and navigation container
- `src/navigation` stack and tab navigators
- `src/screens` full screen implementations
- `src/components` reusable UI primitives
- `src/data/mock.ts` static UI content and mock records

## Notes

- Frontend only. No backend or database.
- All content is mocked and safe to replace later with real services.

## Polishing Notes

- Completed: animated splash, theme context, profile theme toggle, animated tab transitions, and a 3-step onboarding walkthrough.
- Current flow: `Splash` -> `Onboarding` -> `Welcome`.
