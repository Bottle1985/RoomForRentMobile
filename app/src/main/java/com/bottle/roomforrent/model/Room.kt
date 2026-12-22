package com.bottle.roomforrent.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Balcony
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Kitchen
import androidx.compose.material.icons.filled.LocalLaundryService
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Wifi
import androidx.compose.ui.graphics.vector.ImageVector

const val ALL_DISTRICTS = "Tất cả"

enum class RoomCategory(val displayName: String) {
    ALL("Tất cả"),
    PHONG_TRO("Phòng trọ"),
    CAN_HO_MINI("Căn hộ mini"),
    NHA_NGUYEN_CAN("Nhà nguyên căn"),
    O_GHEP("Ở ghép")
}

data class Amenity(
    val id: String,
    val name: String,
    val icon: ImageVector
)

val DefaultAmenities = listOf(
    Amenity("wifi", "Wifi miễn phí", Icons.Default.Wifi),
    Amenity("ac", "Máy lạnh", Icons.Default.AcUnit),
    Amenity("fridge", "Tủ lạnh", Icons.Default.Kitchen),
    Amenity("washing", "Máy giặt", Icons.Default.LocalLaundryService),
    Amenity("loft", "Có gác xép", Icons.Default.Bed),
    Amenity("balcony", "Ban công thoáng", Icons.Default.Balcony),
    Amenity("parking", "Chỗ để xe rộng", Icons.Default.DirectionsCar),
    Amenity("kitchen", "Bếp riêng", Icons.Default.Restaurant),
    Amenity("security", "Bảo vệ 24/7", Icons.Default.Security),
    Amenity("time", "Tự do giờ giấc", Icons.Default.Lock)
)

data class Room(
    val id: String,
    val title: String,
    val price: Double, // Triệu VNĐ / tháng
    val deposit: Double = price, // Tiền cọc
    val area: Double, // m²
    val address: String,
    val district: String,
    val city: String = "TP. Hồ Chí Minh",
    val category: RoomCategory,
    val description: String,
    val imageUrls: List<String>,
    val landlordName: String,
    val landlordPhone: String,
    val landlordAvatar: String = "",
    val landlordRating: Float = 4.8f,
    val isAvailable: Boolean = true,
    val isVerified: Boolean = true,
    val isFavorite: Boolean = false,
    val amenities: List<Amenity> = emptyList(),
    val createdDate: String = "Hôm nay",
    val electricityPrice: String = "3.500đ / kWh",
    val waterPrice: String = "100.000đ / người / tháng"
)

data class FilterState(
    val searchQuery: String = "",
    val selectedCategory: RoomCategory = RoomCategory.ALL,
    val selectedDistrict: String = ALL_DISTRICTS,
    val maxPrice: Double = 15.0, // Triệu VNĐ
    val selectedAmenities: Set<String> = emptySet(),
    val onlyVerified: Boolean = false
)
