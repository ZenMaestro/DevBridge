export type Project = {
  id: string;
  name: string;
  category: string;
  author: string;
  tagline: string;
  description: string;
  stars: string;
  metricLabel: string;
  icon: string;
  accent: [string, string, string];
  tags: string[];
};

export const featuredProject: Project = {
  id: "1",
  name: "MediConnect",
  category: "Healthcare",
  author: "Ananya Sharma",
  tagline: "Patient-first telehealth workflows",
  description:
    "A polished healthcare collaboration platform that helps clinics triage cases, schedule calls, and share records in one focused workflow.",
  stars: "4.8",
  metricLabel: "128 reviews",
  icon: "medical-outline",
  accent: ["#8b5cf6", "#4c1d95", "#111827"],
  tags: ["Flutter", "Firebase", "Dart", "AI-assisted"],
};

export const trendingProjects: Project[] = [
  {
    id: "2",
    name: "AI Study Buddy",
    category: "AI / Learning",
    author: "Rohan Verma",
    tagline: "Smart study plans with daily momentum",
    description:
      "An AI-powered companion that creates personalized study tracks, summarizes notes, and keeps learners on schedule.",
    stars: "4.8",
    metricLabel: "239 likes",
    icon: "school-outline",
    accent: ["#7c3aed", "#4338ca", "#111827"],
    tags: ["React Native", "OpenAI", "Productivity", "Mobile"],
  },
  {
    id: "3",
    name: "CodeNotes",
    category: "Developer Tools",
    author: "Priya Mehta",
    tagline: "Capture decisions, not just code",
    description:
      "A premium note-taking product for developers to store snippets, architecture decisions, and team context with clarity.",
    stars: "4.6",
    metricLabel: "92 reviews",
    icon: "code-slash-outline",
    accent: ["#1d4ed8", "#5b21b6", "#111827"],
    tags: ["TypeScript", "GitHub", "Docs", "Teams"],
  },
  {
    id: "4",
    name: "Travel Buddy",
    category: "Travel",
    author: "Karan Mehta",
    tagline: "Plan trips without the chaos",
    description:
      "A social travel planning tool with itinerary sharing, sponsor offers, and map-first discovery for modern explorers.",
    stars: "4.5",
    metricLabel: "81 saves",
    icon: "airplane-outline",
    accent: ["#0ea5e9", "#7c3aed", "#111827"],
    tags: ["Maps", "Bookings", "Community", "Offers"],
  },
];

export const reviews = [
  {
    id: "r1",
    name: "Priya Mehta",
    role: "UI Designer",
    rating: 5,
    time: "2 days ago",
    comment: "Great idea. The UI is clean and easy to use. Some more features can make it even better.",
  },
  {
    id: "r2",
    name: "Arjun Singh",
    role: "Backend Engineer",
    rating: 5,
    time: "5 days ago",
    comment: "Really useful app. Works smoothly and feels polished for a demo concept.",
  },
  {
    id: "r3",
    name: "Nisha Kapoor",
    role: "Founder",
    rating: 4,
    time: "1 week ago",
    comment: "Strong positioning and a convincing startup-style presentation. Great foundation.",
  },
];

export const collaborationRequests = [
  {
    id: "c1",
    name: "Ritik Verma",
    role: "Flutter Developer",
    project: "AI Study Buddy",
    avatar: "RV",
    message: "Looking for a product designer and API partner to improve onboarding.",
  },
  {
    id: "c2",
    name: "Neha Kumari",
    role: "UX Designer",
    project: "MediConnect",
    avatar: "NK",
    message: "Can help refine the medical dashboard and appointment scheduling experience.",
  },
  {
    id: "c3",
    name: "Mayank Jain",
    role: "Backend Developer",
    project: "CodeNotes",
    avatar: "MJ",
    message: "Open to collaborate on sync, auth, and team permissions for the MVP.",
  },
];

export const sponsors = [
  {
    id: "s1",
    name: "TechVision Ventures",
    type: "Venture Capital",
    description: "Prefers early-stage products with strong founder narrative and solid retention.",
    label: "View Profile",
  },
  {
    id: "s2",
    name: "InnoFund Capital",
    type: "Angel Investor",
    description: "Invests in polished demos with a clear market wedge and premium execution.",
    label: "View Profile",
  },
  {
    id: "s3",
    name: "GrowMore Labs",
    type: "Startup Accelerator",
    description: "Supports growth-stage founders with mentorship, office hours, and launch visibility.",
    label: "View Profile",
  },
  {
    id: "s4",
    name: "Future Angels",
    type: "Seed Investor",
    description: "Looks for design-forward startup teams that can execute quickly.",
    label: "View Profile",
  },
];

export const notifications = [
  {
    id: "n1",
    title: "New review on your project",
    subtitle: "AI Study Buddy received a fresh 5-star review.",
    time: "2m ago",
    icon: "star",
  },
  {
    id: "n2",
    title: "Ritik Verma sent a collaboration request",
    subtitle: "He wants to join the build with frontend support.",
    time: "10m ago",
    icon: "people",
  },
  {
    id: "n3",
    title: "TechVision Ventures viewed your project",
    subtitle: "They spent time on the sponsor connection page.",
    time: "1h ago",
    icon: "briefcase",
  },
  {
    id: "n4",
    title: "Your project MediConnect received a rating",
    subtitle: "The latest feedback score increased your visibility.",
    time: "2h ago",
    icon: "heart",
  },
  {
    id: "n5",
    title: "Admin approval completed",
    subtitle: "Project details were reviewed and approved for listing.",
    time: "5h ago",
    icon: "shield-checkmark",
  },
];

export const dashboardStats = [
  { label: "Total Users", value: "1,245" },
  { label: "Total Projects", value: "534" },
  { label: "Total Sponsors", value: "89" },
  { label: "Reports", value: "12" },
];

export const adminProjects = [
  { name: "SmartNote", author: "By Rahul Sharma" },
  { name: "HealthCare+", author: "By Ananya Sharma" },
  { name: "Travel Buddy", author: "By Karan Mehta" },
];
