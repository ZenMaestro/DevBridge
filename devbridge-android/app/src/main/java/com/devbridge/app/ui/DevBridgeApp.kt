package com.devbridge.app.ui

import android.net.Uri
import com.devbridge.app.ui.theme.DevBridgeTheme
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import com.google.accompanist.navigation.animation.AnimatedNavHost
import com.google.accompanist.navigation.animation.composable
import com.google.accompanist.navigation.animation.rememberAnimatedNavController
import com.devbridge.app.ui.screens.AdminDashboardScreen
import com.devbridge.app.ui.screens.DetailsScreen
import com.devbridge.app.ui.screens.HomeScreen
import com.devbridge.app.ui.screens.LoginScreen
import com.devbridge.app.ui.screens.ProfileScreen
import com.devbridge.app.ui.screens.RegisterScreen
import com.devbridge.app.ui.screens.SplashScreen
import com.devbridge.app.ui.screens.NotificationsScreen
import com.devbridge.app.ui.screens.CollaboratorsScreen
import com.devbridge.app.ui.screens.UploadScreen
import com.devbridge.app.ui.screens.ProjectsScreen
import com.devbridge.app.ui.screens.MessagesScreen
import com.devbridge.app.ui.screens.MessageThreadScreen
import com.devbridge.app.ui.screens.NotificationDetailScreen

@Composable
@OptIn(ExperimentalAnimationApi::class)
fun DevBridgeApp() {
    val navController = rememberAnimatedNavController()
    DevBridgeTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            AnimatedNavHost(
                navController = navController,
                startDestination = "splash",
                enterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { it },
                    ) + fadeIn()
                },
                exitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { -it / 3 },
                    ) + fadeOut()
                },
                popEnterTransition = {
                    slideInHorizontally(
                        initialOffsetX = { -it / 3 },
                    ) + fadeIn()
                },
                popExitTransition = {
                    slideOutHorizontally(
                        targetOffsetX = { it },
                    ) + fadeOut()
                }
            ) {
                composable("splash") { SplashScreen(onContinue = { navController.navigate("login") }) }
                composable("login") {
                    LoginScreen(
                        onLogin = {
                            navController.navigate("home") {
                                popUpTo("login") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onRegister = { navController.navigate("register") }
                    )
                }
                composable("register") { RegisterScreen(onBack = { navController.popBackStack() }) }
                composable("home") {
                    HomeScreen(
                        onOpenDetails = { navController.navigate("details") },
                        onUpload = { navController.navigate("upload") },
                        onOpenProjects = {
                            navController.navigate("projects") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenMessages = {
                            navController.navigate("messages") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenProfile = {
                            navController.navigate("profile") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenNotifications = {
                            navController.navigate("notifications") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        }
                    )
                }
                composable("upload") {
                    UploadScreen(
                        onBack = { navController.popBackStack() },
                        onDone = { navController.popBackStack() }
                    )
                }
                composable("details") {
                    DetailsScreen(
                        onBack = { navController.popBackStack() },
                        onOpenHome = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onOpenProjects = {
                            navController.navigate("projects") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenMessages = {
                            navController.navigate("messages") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenProfile = {
                            navController.navigate("profile") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenCreate = { navController.navigate("upload") }
                    )
                }
                composable("projects") {
                    ProjectsScreen(
                        onOpenDetails = { navController.navigate("details") },
                        onOpenMessages = {
                            navController.navigate("messages") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenProfile = {
                            navController.navigate("profile") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenHome = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onOpenCreate = { navController.navigate("upload") }
                    )
                }
                composable("messages") {
                    MessagesScreen(
                        onOpenThread = { title -> navController.navigate("messageThread/${Uri.encode(title)}") },
                        onOpenProjects = {
                            navController.navigate("projects") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenProfile = {
                            navController.navigate("profile") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenHome = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onOpenCreate = { navController.navigate("upload") }
                    )
                }
                composable("messageThread/{title}") { backStackEntry ->
                    MessageThreadScreen(
                        title = backStackEntry.arguments?.getString("title").orEmpty(),
                        onBack = { navController.popBackStack() }
                    )
                }
                composable("collaborators") {
                    CollaboratorsScreen(
                        onBack = { navController.popBackStack() },
                        onOpenHome = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onOpenProjects = {
                            navController.navigate("projects") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenMessages = {
                            navController.navigate("messages") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenProfile = {
                            navController.navigate("profile") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenCreate = { navController.navigate("upload") }
                    )
                }
                composable("notifications") {
                    NotificationsScreen(
                        onBack = { navController.popBackStack() },
                        onOpenNotificationDetail = { title -> navController.navigate("notificationDetail/${Uri.encode(title)}") },
                        onOpenHome = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onOpenProjects = {
                            navController.navigate("projects") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenMessages = {
                            navController.navigate("messages") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenProfile = {
                            navController.navigate("profile") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenCreate = { navController.navigate("upload") }
                    )
                }
                composable("notificationDetail/{title}") { backStackEntry ->
                    NotificationDetailScreen(
                        title = backStackEntry.arguments?.getString("title").orEmpty(),
                        onBack = { navController.popBackStack() },
                        onOpenProject = { navController.navigate("details") }
                    )
                }
                composable("profile") {
                    ProfileScreen(
                        onEdit = { navController.navigate("collaborators") },
                        onOpenHome = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onOpenProjects = {
                            navController.navigate("projects") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenMessages = {
                            navController.navigate("messages") {
                                popUpTo("home") { inclusive = false }
                                launchSingleTop = true
                            }
                        },
                        onOpenCreate = { navController.navigate("upload") }
                    )
                }
                composable("admin") {
                    AdminDashboardScreen(
                        onOpenHome = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onOpenCreate = { navController.navigate("upload") }
                    )
                }
            }
        }
    }
}
