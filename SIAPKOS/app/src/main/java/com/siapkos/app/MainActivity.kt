package com.siapkos.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.siapkos.app.data.model.KosEntity
import com.siapkos.app.ui.SiapkosViewModel
import com.siapkos.app.ui.screens.*
import com.siapkos.app.ui.theme.DarkCharcoal
import com.siapkos.app.ui.theme.DustyRose
import com.siapkos.app.ui.theme.CardWhite
import com.siapkos.app.ui.theme.SiapkosTheme
import com.siapkos.app.ui.theme.TextSecondary

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SiapkosTheme {
                SiapkosApp()
            }
        }
    }
}

@Composable
fun SiapkosApp(viewModel: SiapkosViewModel = viewModel()) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val allKos by viewModel.allKos.collectAsState()
    val favoriteKos by viewModel.favoriteKos.collectAsState()
    val bookings by viewModel.bookings.collectAsState()
    val users by viewModel.users.collectAsState()
    val chatMessages by viewModel.chatMessages.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()

    var selectedKos by remember { mutableStateOf<KosEntity?>(null) }

    val userBottomRoutes = listOf("home", "map", "favorites", "bookings", "profile")
    val adminBottomRoutes = listOf("admin_dashboard", "admin_kos", "admin_bookings", "admin_users", "admin_chat")

    Scaffold(
        bottomBar = {
            if (currentRoute in userBottomRoutes) {
                NavigationBar(containerColor = CardWhite, tonalElevation = 3.dp) {
                    val items = listOf(
                        Triple("home", "Beranda", Icons.Filled.Home to Icons.Outlined.Home),
                        Triple("map", "Peta", Icons.Filled.Map to Icons.Outlined.Map),
                        Triple("favorites", "Favorit", Icons.Filled.Favorite to Icons.Outlined.FavoriteBorder),
                        Triple("bookings", "Pesanan", Icons.Filled.ReceiptLong to Icons.Outlined.ReceiptLong),
                        Triple("profile", "Profile", Icons.Filled.Person to Icons.Outlined.Person)
                    )
                    items.forEach { (route, label, icons) ->
                        val selected = currentRoute == route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(route) {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(if (selected) icons.first else icons.second, contentDescription = label) },
                            label = { Text(label, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = DustyRose,
                                selectedTextColor = DustyRose,
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary,
                                indicatorColor = Color.Transparent
                            )
                        )
                    }
                }
            } else if (currentRoute in adminBottomRoutes) {
                NavigationBar(containerColor = CardWhite, tonalElevation = 3.dp) {
                    val adminItems = listOf(
                        Triple("admin_dashboard", "Dashboard", Icons.Filled.Dashboard to Icons.Outlined.Dashboard),
                        Triple("admin_kos", "Data Kos", Icons.Filled.Apartment to Icons.Outlined.Apartment),
                        Triple("admin_bookings", "Verifikasi", Icons.Filled.FactCheck to Icons.Outlined.FactCheck),
                        Triple("admin_users", "Pengguna", Icons.Filled.Group to Icons.Outlined.Group),
                        Triple("admin_chat", "Chat", Icons.Filled.Chat to Icons.Outlined.Chat)
                    )
                    adminItems.forEach { (route, label, icons) ->
                        val selected = currentRoute == route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(route) {
                                    popUpTo("admin_dashboard") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(if (selected) icons.first else icons.second, contentDescription = label) },
                            label = { Text(label, fontSize = 11.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = DustyRose,
                                selectedTextColor = DustyRose,
                                unselectedIconColor = TextSecondary,
                                unselectedTextColor = TextSecondary,
                                indicatorColor = Color.Transparent
                            )
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(padding)
        ) {
            composable("splash") {
                SplashScreen(onNavigateToHome = {
                    navController.navigate("home") {
                        popUpTo("splash") { inclusive = true }
                    }
                })
            }
            composable("home") {
                HomeScreen(
                    kosList = allKos,
                    searchQuery = searchQuery,
                    onSearchChange = viewModel::updateSearchQuery,
                    onNavigateToList = { navController.navigate("list") },
                    onNavigateToMap = { navController.navigate("map") },
                    onNavigateToFavorites = { navController.navigate("favorites") },
                    onNavigateToBookings = { navController.navigate("bookings") },
                    onNavigateToAdmin = {
                        viewModel.setAdminMode(true)
                        navController.navigate("admin_dashboard")
                    },
                    onSelectKos = { kos ->
                        selectedKos = kos
                        navController.navigate("detail")
                    },
                    onToggleFavorite = viewModel::toggleFavorite
                )
            }
            composable("list") {
                KosListScreen(
                    title = "Daftar Kos",
                    kosList = allKos,
                    selectedCategory = selectedCategory,
                    onSelectCategory = viewModel::selectCategory,
                    showCategoryFilter = true,
                    onBack = { navController.popBackStack() },
                    onSelectKos = { kos ->
                        selectedKos = kos
                        navController.navigate("detail")
                    },
                    onToggleFavorite = viewModel::toggleFavorite
                )
            }
            composable("map") {
                MapScreen(
                    kosList = allKos,
                    onBack = { navController.popBackStack() },
                    onSelectKos = { kos ->
                        selectedKos = kos
                        navController.navigate("detail")
                    }
                )
            }
            composable("favorites") {
                KosListScreen(
                    title = "Favorit Saya",
                    kosList = favoriteKos,
                    selectedCategory = "Semua",
                    onSelectCategory = {},
                    showCategoryFilter = false,
                    onBack = { navController.popBackStack() },
                    onSelectKos = { kos ->
                        selectedKos = kos
                        navController.navigate("detail")
                    },
                    onToggleFavorite = viewModel::toggleFavorite
                )
            }
            composable("detail") {
                val activeKos = allKos.find { it.id == selectedKos?.id } ?: selectedKos
                activeKos?.let { kos ->
                    KosDetailScreen(
                        kos = kos,
                        onBack = { navController.popBackStack() },
                        onToggleFavorite = viewModel::toggleFavorite,
                        onBookNow = {
                            selectedKos = it
                            navController.navigate("booking")
                        }
                    )
                }
            }
            composable("booking") {
                selectedKos?.let { kos ->
                    BookingScreen(
                        kos = kos,
                        onBack = { navController.popBackStack() },
                        onConfirmBooking = { duration, startDate, payment ->
                            viewModel.createBooking(kos, duration, startDate, payment)
                            navController.navigate("bookings") {
                                popUpTo("home")
                            }
                        }
                    )
                }
            }
            composable("bookings") {
                MyBookingsScreen(
                    bookings = bookings,
                    onBack = { navController.popBackStack() }
                )
            }
            composable("profile") {
                ProfileScreen(
                    onBack = { navController.popBackStack() },
                    onNavigateToBookings = { navController.navigate("bookings") },
                    onNavigateToFavorites = { navController.navigate("favorites") },
                    onNavigateToChat = { navController.navigate("user_chat") },
                    onNavigateToAdmin = {
                        viewModel.setAdminMode(true)
                        navController.navigate("admin_dashboard")
                    }
                )
            }
            composable("user_chat") {
                ChatScreen(
                    title = "Chat Admin SIAPKOS",
                    currentRole = "USER",
                    messages = chatMessages,
                    onSendMessage = { viewModel.sendChatMessage("USER", "User", it) },
                    onBack = { navController.popBackStack() }
                )
            }

            // ================= ADMIN ROUTES =================
            composable("admin_dashboard") {
                AdminDashboardScreen(
                    kosList = allKos,
                    bookings = bookings,
                    users = users,
                    onExitAdminMode = {
                        viewModel.setAdminMode(false)
                        navController.navigate("home") {
                            popUpTo("admin_dashboard") { inclusive = true }
                        }
                    },
                    onNavigateTab = { route ->
                        navController.navigate(route) {
                            popUpTo("admin_dashboard") { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
            composable("admin_kos") {
                AdminManageKosScreen(
                    kosList = allKos,
                    onSaveKos = viewModel::saveKos,
                    onDeleteKos = viewModel::deleteKos
                )
            }
            composable("admin_bookings") {
                AdminManageBookingsScreen(
                    bookings = bookings,
                    onUpdateStatus = viewModel::updateBookingStatus
                )
            }
            composable("admin_users") {
                AdminManageUsersScreen(
                    users = users,
                    onToggleUserStatus = viewModel::toggleUserStatus
                )
            }
            composable("admin_chat") {
                ChatScreen(
                    title = "Inbox Chat Penyewa",
                    currentRole = "ADMIN",
                    messages = chatMessages,
                    onSendMessage = { viewModel.sendChatMessage("ADMIN", "Admin SIAPKOS", it) }
                )
            }
        }
    }
}
