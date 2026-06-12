/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ["./App.tsx", "./src/**/*.{ts,tsx}"],
  presets: [require("nativewind/preset")],
  theme: {
    extend: {
      colors: {
        bridge: {
          50: "#f5f0ff",
          100: "#e7ddff",
          200: "#ccb8ff",
          300: "#af8bff",
          400: "#9257ff",
          500: "#7c3aed",
          600: "#6630c5",
          700: "#5325a1",
          800: "#3f1b79",
          900: "#2a114f",
          950: "#12081f",
        },
      },
      boxShadow: {
        glow: "0 18px 50px rgba(124, 58, 237, 0.35)",
      },
    },
  },
  plugins: [],
};
