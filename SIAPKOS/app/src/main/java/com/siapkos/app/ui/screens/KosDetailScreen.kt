package com.siapkos.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.siapkos.app.data.model.KosEntity
import com.siapkos.app.ui.theme.*

@Composable
fun KosDetailScreen(
    kos: KosEntity,
    onBack: () -> Unit,
    onToggleFavorite: (KosEntity) -> Unit,
    onBookNow: (KosEntity) -> Unit
) {
    var expandedDesc by remember { mutableStateOf(false) }

    Scaffold(
        bottomBar = {
            Surface(
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = SurfaceLight,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .size(50.dp)
                            .clickable { onToggleFavorite(kos) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (kos.isFavorite) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Favorite",
                                tint = if (kos.isFavorite) Color.Red else DarkCharcoal
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Button(
                        onClick = { onBookNow(kos) },
                        colors = ButtonDefaults.buttonColors(containerColor = DarkCharcoal),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                    ) {
                        Icon(Icons.Outlined.EventAvailable, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Booking Sekarang",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = Color.White
                        )
                    }
                }
            }
        },
        containerColor = Color.White
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(290.dp)
            ) {
                AsyncImage(
                    model = kos.imageUrl,
                    contentDescription = kos.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        color = DarkCharcoal.copy(alpha = 0.7f),
                        shape = CircleShape,
                        modifier = Modifier
                            .size(38.dp)
                            .clickable { onBack() }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                    }

                    Surface(
                        color = DarkCharcoal.copy(alpha = 0.7f),
                        shape = CircleShape,
                        modifier = Modifier
                            .size(38.dp)
                            .clickable { onToggleFavorite(kos) }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (kos.isFavorite) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Fav",
                                tint = if (kos.isFavorite) Color.Red else Color.White
                            )
                        }
                    }
                }

                Surface(
                    color = DarkCharcoal.copy(alpha = 0.75f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(14.dp)
                ) {
                    Text(
                        text = "Sisa ${kos.availableRooms} kamar",
                        color = Color.White,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    kos.name,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = AccentGold,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        "${kos.rating}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                    Text(
                        " (${kos.reviewCount} ulasan)",
                        color = TextSecondary,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        formatRupiah(kos.pricePerMonth),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary
                    )
                    Text(
                        " /bulan",
                        fontSize = 13.sp,
                        color = TextSecondary
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        kos.address,
                        fontSize = 13.sp,
                        color = TextSecondary
                    )
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 18.dp),
                    color = DividerGray
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    FacilityItem(Icons.Default.Wifi, "WiFi")
                    FacilityItem(Icons.Default.AcUnit, "AC")
                    FacilityItem(Icons.Outlined.Bathtub, "Kamar Mandi\nDalam")
                    FacilityItem(Icons.Default.TwoWheeler, "Parkir\nMotor")
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 18.dp),
                    color = DividerGray
                )

                Text(
                    "Deskripsi",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = kos.description,
                    fontSize = 13.sp,
                    color = TextSecondary,
                    lineHeight = 20.sp,
                    maxLines = if (expandedDesc) 10 else 3
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (expandedDesc) "Sembunyikan ^" else "Selengkapnya v",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .clickable {
                            expandedDesc = !expandedDesc
                        }
                )
            }
        }
    }
}

@Composable
fun FacilityItem(icon: ImageVector, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            icon,
            contentDescription = label,
            tint = DarkCharcoal,
            modifier = Modifier.size(26.dp)
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            label,
            fontSize = 11.sp,
            color = TextPrimary,
            lineHeight = 14.sp
        )
    }
}
