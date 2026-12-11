package com.siapkos.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.siapkos.app.data.model.*
import com.siapkos.app.ui.theme.*

// =========================================================================
// 1. ADMIN DASHBOARD SCREEN (Statistik & Ringkasan Bisnis)
// =========================================================================
@Composable
fun AdminDashboardScreen(
    kosList: List<KosEntity>,
    bookings: List<BookingEntity>,
    users: List<UserEntity>,
    onExitAdminMode: () -> Unit,
    onNavigateTab: (String) -> Unit
) {
    val totalRevenue = bookings.filter { it.status == "Aktif" || it.status == "Selesai" }.sumOf { it.totalPrice }
    val pendingCount = bookings.count { it.status == "Menunggu Pembayaran" }
    val activeCount = bookings.count { it.status == "Aktif" }
    val totalRooms = kosList.sumOf { it.availableRooms }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceLight),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Dark Header Admin
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = DarkCharcoal,
                        shape = RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp)
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.AdminPanelSettings, contentDescription = null, tint = AccentGold, modifier = Modifier.size(22.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("ADMIN SIAPKOS", color = AccentGold, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Dashboard Pengelola", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        }

                        Surface(
                            color = Color.White.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.clickable { onExitAdminMode() }
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Mode User", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // Revenue Summary Card
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = DeepSlate),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Total Pendapatan Terkonfirmasi", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(formatRupiah(totalRevenue), color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text("• $activeCount Sewa Aktif", color = StatusSuccessText, fontSize = 12.sp)
                                Text("• $pendingCount Menunggu Verifikasi", color = AccentGold, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }

        // 2x2 KPI Grid
        item {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Ringkasan Operasional", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AdminStatCard("Total Properti", "${kosList.size} Kos", Icons.Default.Apartment, Modifier.weight(1f)) {
                        onNavigateTab("admin_kos")
                    }
                    AdminStatCard("Kamar Tersedia", "$totalRooms Kamar", Icons.Default.MeetingRoom, Modifier.weight(1f)) {
                        onNavigateTab("admin_kos")
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    AdminStatCard("Perlu Verifikasi", "$pendingCount Pesanan", Icons.Default.PendingActions, Modifier.weight(1f)) {
                        onNavigateTab("admin_bookings")
                    }
                    AdminStatCard("Total Pengguna", "${users.size} Akun", Icons.Default.Group, Modifier.weight(1f)) {
                        onNavigateTab("admin_users")
                    }
                }
            }
        }

        // Antrean Verifikasi Terbaru
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Pesanan Perlu Konfirmasi", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(
                    "Semua →",
                    fontSize = 13.sp,
                    color = TextSecondary,
                    modifier = Modifier.clickable { onNavigateTab("admin_bookings") }
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        val pendingList = bookings.filter { it.status == "Menunggu Pembayaran" }
        if (pendingList.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Text(
                        "Semua pesanan sudah diverifikasi!",
                        color = TextSecondary,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        } else {
            items(pendingList) { booking ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 6.dp)
                        .clickable { onNavigateTab("admin_bookings") }
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("${booking.kosName} (${booking.durationMonths} Bln)", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                            Text("Penyewa: ${booking.tenantName} • ${formatRupiah(booking.totalPrice)}", fontSize = 12.sp, color = TextSecondary)
                        }
                        Surface(color = StatusWarningBg, shape = RoundedCornerShape(8.dp)) {
                            Text(
                                "Cek",
                                color = StatusWarningText,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier.clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Surface(color = SurfaceLight, shape = CircleShape, modifier = Modifier.size(36.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = DarkCharcoal, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(value, fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, color = TextPrimary)
            Text(title, fontSize = 12.sp, color = TextSecondary)
        }
    }
}

// =========================================================================
// 2. ADMIN KELOLA KOS (CRUD: Tambah, Edit, Hapus Properti Kos)
// =========================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminManageKosScreen(
    kosList: List<KosEntity>,
    onSaveKos: (KosEntity) -> Unit,
    onDeleteKos: (KosEntity) -> Unit
) {
    var editingKos by remember { mutableStateOf<KosEntity?>(null) }
    var showFormDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Kelola Data Kos (${kosList.size})", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = SurfaceLight)
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    editingKos = null
                    showFormDialog = true
                },
                containerColor = DarkCharcoal,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Kos")
            }
        },
        containerColor = SurfaceLight
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(kosList) { kos ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = kos.imageUrl,
                            contentDescription = kos.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(76.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(kos.name, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("${kos.category} • Sisa ${kos.availableRooms} kamar", fontSize = 12.sp, color = TextSecondary)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("${formatRupiah(kos.pricePerMonth)}/bln", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                        }
                        IconButton(onClick = {
                            editingKos = kos
                            showFormDialog = true
                        }) {
                            Icon(Icons.Outlined.Edit, contentDescription = "Edit", tint = DarkCharcoal)
                        }
                        IconButton(onClick = { onDeleteKos(kos) }) {
                            Icon(Icons.Outlined.Delete, contentDescription = "Hapus", tint = StatusDangerText)
                        }
                    }
                }
            }
        }

        if (showFormDialog) {
            KosFormDialog(
                initialKos = editingKos,
                onDismiss = { showFormDialog = false },
                onSave = {
                    onSaveKos(it)
                    showFormDialog = false
                }
            )
        }
    }
}

@Composable
fun KosFormDialog(
    initialKos: KosEntity?,
    onDismiss: () -> Unit,
    onSave: (KosEntity) -> Unit
) {
    var name by remember { mutableStateOf(initialKos?.name ?: "") }
    var city by remember { mutableStateOf(initialKos?.city ?: "Sukabumi, Jawa Barat") }
    var address by remember { mutableStateOf(initialKos?.address ?: "") }
    var price by remember { mutableStateOf(initialKos?.pricePerMonth?.toString() ?: "750000") }
    var category by remember { mutableStateOf(initialKos?.category ?: "Campur") }
    var rooms by remember { mutableStateOf(initialKos?.availableRooms?.toString() ?: "5") }
    var imageUrl by remember {
        mutableStateOf(initialKos?.imageUrl ?: "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800&q=80")
    }
    var description by remember {
        mutableStateOf(initialKos?.description ?: "Kos modern dengan fasilitas lengkap, nyaman, dan aman.")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialKos == null) "Tambah Kos Baru" else "Edit Data Kos", fontWeight = FontWeight.Bold) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nama Kos") }, singleLine = true)
                OutlinedTextField(value = city, onValueChange = { city = it }, label = { Text("Kota") }, singleLine = true)
                OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Alamat Lengkap") })
                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = { Text("Harga per Bulan (Rp)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                OutlinedTextField(
                    value = rooms,
                    onValueChange = { rooms = it },
                    label = { Text("Jumlah Kamar Tersedia") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("Putra", "Putri", "Campur").forEach { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat, fontSize = 12.sp) }
                        )
                    }
                }
                OutlinedTextField(value = imageUrl, onValueChange = { imageUrl = it }, label = { Text("URL Foto Kos") }, singleLine = true)
                OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Deskripsi") })
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (name.isNotBlank()) {
                        onSave(
                            KosEntity(
                                id = initialKos?.id ?: 0,
                                name = name,
                                city = city,
                                address = address.ifBlank { city },
                                pricePerMonth = price.toIntOrNull() ?: 750000,
                                rating = initialKos?.rating ?: 4.8,
                                reviewCount = initialKos?.reviewCount ?: 12,
                                category = category,
                                availableRooms = rooms.toIntOrNull() ?: 5,
                                distanceKm = initialKos?.distanceKm ?: 1.0,
                                latitude = initialKos?.latitude ?: -6.9175,
                                longitude = initialKos?.longitude ?: 106.9271,
                                imageUrl = imageUrl,
                                description = description,
                                facilities = initialKos?.facilities ?: "WiFi,AC,Kamar Mandi Dalam,Parkir Motor",
                                isFavorite = initialKos?.isFavorite ?: false
                            )
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = DarkCharcoal)
            ) {
                Text("Simpan", color = Color.White)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Batal") }
        }
    )
}

// =========================================================================
// 3. ADMIN KELOLA BOOKING (Verifikasi Pembayaran, Tolak, Selesaikan Sewa)
// =========================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminManageBookingsScreen(
    bookings: List<BookingEntity>,
    onUpdateStatus: (Int, String) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Verifikasi & Pesanan", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = SurfaceLight)
            )
        },
        containerColor = SurfaceLight
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(bookings) { booking ->
                val (bgCol, txtCol) = when (booking.status) {
                    "Aktif" -> StatusSuccessBg to StatusSuccessText
                    "Ditolak" -> StatusDangerBg to StatusDangerText
                    "Selesai" -> DividerGray to TextSecondary
                    else -> StatusWarningBg to StatusWarningText
                }

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(booking.kosName, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                            Surface(color = bgCol, shape = RoundedCornerShape(6.dp)) {
                                Text(
                                    booking.status,
                                    color = txtCol,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Penyewa: ${booking.tenantName} (${booking.tenantPhone})", fontSize = 12.sp, color = TextSecondary)
                        Text("Durasi: ${booking.durationMonths} Bulan • Mulai: ${booking.startDate}", fontSize = 12.sp, color = TextSecondary)
                        Text("Metode: ${booking.paymentMethod}", fontSize = 12.sp, color = TextSecondary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Total Tagihan: ${formatRupiah(booking.totalPrice)}", fontWeight = FontWeight.ExtraBold, fontSize = 15.sp)

                        if (booking.status == "Menunggu Pembayaran") {
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                OutlinedButton(
                                    onClick = { onUpdateStatus(booking.id, "Ditolak") },
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Tolak", color = StatusDangerText, fontWeight = FontWeight.Bold)
                                }
                                Button(
                                    onClick = { onUpdateStatus(booking.id, "Aktif") },
                                    colors = ButtonDefaults.buttonColors(containerColor = DarkCharcoal),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text("Terima Bayar", color = Color.White, fontWeight = FontWeight.Bold)
                                }
                            }
                        } else if (booking.status == "Aktif") {
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedButton(
                                onClick = { onUpdateStatus(booking.id, "Selesai") },
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Tandai Sewa Selesai", color = TextPrimary)
                            }
                        }
                    }
                }
            }
        }
    }
}

// =========================================================================
// 4. ADMIN KELOLA PENGGUNA (Blokir / Aktifkan Akun User)
// =========================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminManageUsersScreen(
    users: List<UserEntity>,
    onToggleUserStatus: (UserEntity) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Kelola Pengguna (${users.size})", fontWeight = FontWeight.Bold, fontSize = 18.sp) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = SurfaceLight)
            )
        },
        containerColor = SurfaceLight
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(users) { user ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(color = DarkCharcoal, shape = CircleShape, modifier = Modifier.size(44.dp)) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Default.Person, contentDescription = null, tint = Color.White)
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(user.fullName, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                                Spacer(modifier = Modifier.width(6.dp))
                                Surface(
                                    color = if (user.role == "ADMIN") AccentGold.copy(alpha = 0.25f) else SurfaceLight,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        user.role,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Text("${user.email} • ${user.phoneNumber}", fontSize = 12.sp, color = TextSecondary)
                        }
                        if (user.role != "ADMIN") {
                            Switch(
                                checked = user.isActive,
                                onCheckedChange = { onToggleUserStatus(user) }
                            )
                        }
                    }
                }
            }
        }
    }
}
