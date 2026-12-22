package com.bottle.roomforrent.data

import com.bottle.roomforrent.model.DefaultAmenities
import com.bottle.roomforrent.model.FilterState
import com.bottle.roomforrent.model.Room
import com.bottle.roomforrent.model.RoomCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RoomRepository {

    private val sampleRooms = listOf(
        Room(
            id = "room_1",
            title = "Phòng trọ cao cấp có gác đúc, ban công thoáng mát",
            price = 3.8,
            deposit = 3.8,
            area = 25.0,
            address = "128/15 Điện Biên Phủ, Phường 15",
            district = "Bình Thạnh",
            city = "TP. Hồ Chí Minh",
            category = RoomCategory.PHONG_TRO,
            description = "Phòng trọ mới xây 100%, thiết kế hiện đại có gác lửng đúc chắc chắn, vệ sinh khép kín, ban công đón nắng. Khu vực an ninh, sát đại học HUTECH, UEF, Giao Thông Vận Tải.",
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?auto=format&fit=crop&w=800&q=80"
            ),
            landlordName = "Chú Minh (Chủ nhà)",
            landlordPhone = "0908123456",
            landlordRating = 4.9f,
            isVerified = true,
            isFavorite = true,
            amenities = DefaultAmenities.take(8),
            electricityPrice = "3.800đ / kWh",
            waterPrice = "100.000đ / người"
        ),
        Room(
            id = "room_2",
            title = "Căn hộ Studio mini full nội thất gần Landmark 81",
            price = 5.5,
            deposit = 5.5,
            area = 32.0,
            address = "45 Nguyễn Hữu Cảnh, Phường 22",
            district = "Bình Thạnh",
            city = "TP. Hồ Chí Minh",
            category = RoomCategory.CAN_HO_MINI,
            description = "Căn hộ mini thiết kế dạng studio hiện đại, trang bị đầy đủ máy lạnh, tủ lạnh, giường nệm, tủ quần áo, bếp từ. Giờ giấc tự do, vân tay ra vào, thang máy cao cấp.",
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&w=800&q=80"
            ),
            landlordName = "Chị Thu Thảo",
            landlordPhone = "0912987654",
            landlordRating = 4.8f,
            isVerified = true,
            isFavorite = false,
            amenities = DefaultAmenities,
            electricityPrice = "4.000đ / kWh",
            waterPrice = "120.000đ / người"
        ),
        Room(
            id = "room_3",
            title = "Phòng trọ giá sinh viên gần Làng Đại Học",
            price = 2.2,
            deposit = 2.2,
            area = 18.0,
            address = "Khu phố 6, Phường Linh Trung",
            district = "TP. Thủ Đức",
            city = "TP. Hồ Chí Minh",
            category = RoomCategory.PHONG_TRO,
            description = "Phòng trọ sạch sẽ, mát mẻ, lối đi riêng không chung chủ. Gần trường ĐH Bách Khoa, KTX Khu A. Wifi tốc độ cao, camera an ninh 24/24.",
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1598928506311-c55ded91a20c?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&w=800&q=80"
            ),
            landlordName = "Cô Lan",
            landlordPhone = "0934567890",
            landlordRating = 4.7f,
            isVerified = true,
            isFavorite = false,
            amenities = listOf(DefaultAmenities[0], DefaultAmenities[1], DefaultAmenities[4], DefaultAmenities[6], DefaultAmenities[9]),
            electricityPrice = "3.500đ / kWh",
            waterPrice = "80.000đ / người"
        ),
        Room(
            id = "room_4",
            title = "Tìm bạn nữ ở ghép căn hộ 2 phòng ngủ Vinhomes",
            price = 2.8,
            deposit = 2.8,
            area = 68.0,
            address = "720A Điện Biên Phủ, Phường 22",
            district = "Bình Thạnh",
            city = "TP. Hồ Chí Minh",
            category = RoomCategory.O_GHEP,
            description = "Cần 1 bạn nữ ở ghép căn hộ chung cư cao cấp. Căn hộ 2PN 2WC đầy đủ tiện nghi, hồ bơi, phòng gym sử dụng miễn phí. Yêu cầu sạch sẽ, gọn gàng, hòa đồng.",
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?auto=format&fit=crop&w=800&q=80"
            ),
            landlordName = "Phương Anh",
            landlordPhone = "0977112233",
            landlordRating = 5.0f,
            isVerified = true,
            isFavorite = false,
            amenities = DefaultAmenities,
            electricityPrice = "Giá nhà nước",
            waterPrice = "Giá nhà nước"
        ),
        Room(
            id = "room_5",
            title = "Nhà nguyên căn 1 trệt 1 lầu hẻm xe hơi trung tâm Quận 1",
            price = 9.5,
            deposit = 9.5,
            area = 55.0,
            address = "36/12 Trần Quang Khải, Phường Tân Định",
            district = "Quận 1",
            city = "TP. Hồ Chí Minh",
            category = RoomCategory.NHA_NGUYEN_CAN,
            description = "Cho thuê nhà nguyên căn 1 trệt 1 lầu, 2 phòng ngủ, 2WC. Thích hợp gia đình ở hoặc làm văn phòng online, kinh doanh nhỏ. Khu vực trung tâm đi lại thuận tiện.",
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1512917774080-9991f1c4c750?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&w=800&q=80"
            ),
            landlordName = "Anh Tuấn",
            landlordPhone = "0903889900",
            landlordRating = 4.9f,
            isVerified = true,
            isFavorite = false,
            amenities = DefaultAmenities.take(7),
            electricityPrice = "Giá đồng hồ nhà nước",
            waterPrice = "Giá đồng hồ nhà nước"
        ),
        Room(
            id = "room_6",
            title = "Phòng trọ ban công rộng, view đẹp gần ĐH Tôn Đức Thắng",
            price = 4.2,
            deposit = 4.2,
            area = 28.0,
            address = "19/8 Nguyễn Hữu Thọ, Phường Tân Hưng",
            district = "Quận 7",
            city = "TP. Hồ Chí Minh",
            category = RoomCategory.PHONG_TRO,
            description = "Phòng mới thoáng mát có ban công trồng cây, cửa sổ lớn. Có sẵn máy lạnh, nước nóng năng lượng mặt trời. Cách ĐH RMIT 5 phút, ĐH Tôn Đức Thắng 3 phút.",
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1598928506311-c55ded91a20c?auto=format&fit=crop&w=800&q=80"
            ),
            landlordName = "Chú Hùng",
            landlordPhone = "0988665544",
            landlordRating = 4.8f,
            isVerified = true,
            isFavorite = true,
            amenities = DefaultAmenities.take(9),
            electricityPrice = "3.700đ / kWh",
            waterPrice = "100.000đ / người"
        ),
        Room(
            id = "room_7",
            title = "Căn hộ Mini 1PN riêng biệt gần sân bay Tân Sơn Nhất",
            price = 6.0,
            deposit = 6.0,
            area = 35.0,
            address = "54 Hồng Hà, Phường 2",
            district = "Tân Bình",
            city = "TP. Hồ Chí Minh",
            category = RoomCategory.CAN_HO_MINI,
            description = "Căn hộ mini 1 phòng ngủ tách biệt phòng khách. Nội thất sang trọng: Sofa, TV, tủ lạnh, lò vi sóng, giường nệm cao cấp. Thích hợp cho nhân viên văn phòng, phi công, tiếp viên.",
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1560448204-e02f11c3d0e2?auto=format&fit=crop&w=800&q=80"
            ),
            landlordName = "Chị Mai Hương",
            landlordPhone = "0909112244",
            landlordRating = 4.9f,
            isVerified = true,
            isFavorite = false,
            amenities = DefaultAmenities,
            electricityPrice = "4.000đ / kWh",
            waterPrice = "110.000đ / người"
        )
    )

    private val _rooms = MutableStateFlow<List<Room>>(sampleRooms)
    val rooms: StateFlow<List<Room>> = _rooms.asStateFlow()

    private val _districts = listOf(com.bottle.roomforrent.model.ALL_DISTRICTS, "Bình Thạnh", "Quận 1", "TP. Thủ Đức", "Quận 7", "Tân Bình", "Quận 3", "Gò Vấp")
    val districts: List<String> get() = _districts

    fun toggleFavorite(roomId: String) {
        _rooms.update { currentRooms ->
            currentRooms.map { room ->
                if (room.id == roomId) {
                    room.copy(isFavorite = !room.isFavorite)
                } else {
                    room
                }
            }
        }
    }

    fun addRoom(room: Room) {
        _rooms.update { currentRooms ->
            listOf(room) + currentRooms
        }
    }

    fun getRoomById(roomId: String): Room? {
        return _rooms.value.find { it.id == roomId }
    }
}
