package com.bottle.roomforrent.data.local

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.bottle.roomforrent.model.DefaultAmenities
import com.bottle.roomforrent.model.Room
import com.bottle.roomforrent.model.RoomCategory

class RoomDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "room_for_rent.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_ROOMS = "rooms"

        @Volatile
        private var INSTANCE: RoomDatabaseHelper? = null

        fun getInstance(context: Context): RoomDatabaseHelper {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: RoomDatabaseHelper(context.applicationContext).also { INSTANCE = it }
            }
        }
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE_ROOMS (
                id TEXT PRIMARY KEY,
                title TEXT,
                price REAL,
                deposit REAL,
                area REAL,
                address TEXT,
                district TEXT,
                city TEXT,
                category TEXT,
                description TEXT,
                imageUrlsString TEXT,
                landlordName TEXT,
                landlordPhone TEXT,
                landlordAvatar TEXT,
                landlordRating REAL,
                isAvailable INTEGER,
                isVerified INTEGER,
                isFavorite INTEGER,
                amenityIdsString TEXT,
                createdDate TEXT,
                electricityPrice TEXT,
                waterPrice TEXT
            )
            """
        )
        insertInitialData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_ROOMS")
        onCreate(db)
    }

    private fun insertInitialData(db: SQLiteDatabase) {
        val sampleRooms = listOf(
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

        for (room in sampleRooms) {
            insertRoom(db, room)
        }
    }

    fun insertRoom(db: SQLiteDatabase, room: Room) {
        val values = ContentValues().apply {
            put("id", room.id)
            put("title", room.title)
            put("price", room.price)
            put("deposit", room.deposit)
            put("area", room.area)
            put("address", room.address)
            put("district", room.district)
            put("city", room.city)
            put("category", room.category.name)
            put("description", room.description)
            put("imageUrlsString", room.imageUrls.joinToString(","))
            put("landlordName", room.landlordName)
            put("landlordPhone", room.landlordPhone)
            put("landlordAvatar", room.landlordAvatar)
            put("landlordRating", room.landlordRating)
            put("isAvailable", if (room.isAvailable) 1 else 0)
            put("isVerified", if (room.isVerified) 1 else 0)
            put("isFavorite", if (room.isFavorite) 1 else 0)
            put("amenityIdsString", room.amenities.joinToString(",") { it.id })
            put("createdDate", room.createdDate)
            put("electricityPrice", room.electricityPrice)
            put("waterPrice", room.waterPrice)
        }
        db.insert(TABLE_ROOMS, null, values)
    }

    fun getAllRooms(): List<Room> {
        val rooms = mutableListOf<Room>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_ROOMS", null)
        cursor.use {
            while (it.moveToNext()) {
                rooms.add(cursorToRoom(it))
            }
        }
        return rooms
    }

    fun getRoomById(roomId: String): Room? {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_ROOMS WHERE id = ?", arrayOf(roomId))
        cursor.use {
            if (it.moveToFirst()) {
                return cursorToRoom(it)
            }
        }
        return null
    }

    fun updateFavorite(roomId: String, isFavorite: Boolean) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("isFavorite", if (isFavorite) 1 else 0)
        }
        db.update(TABLE_ROOMS, values, "id = ?", arrayOf(roomId))
    }

    fun addRoom(room: Room) {
        val db = writableDatabase
        insertRoom(db, room)
    }

    private fun cursorToRoom(cursor: Cursor): Room {
        val id = cursor.getString(cursor.getColumnIndexOrThrow("id"))
        val title = cursor.getString(cursor.getColumnIndexOrThrow("title"))
        val price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"))
        val deposit = cursor.getDouble(cursor.getColumnIndexOrThrow("deposit"))
        val area = cursor.getDouble(cursor.getColumnIndexOrThrow("area"))
        val address = cursor.getString(cursor.getColumnIndexOrThrow("address"))
        val district = cursor.getString(cursor.getColumnIndexOrThrow("district"))
        val city = cursor.getString(cursor.getColumnIndexOrThrow("city"))
        val categoryStr = cursor.getString(cursor.getColumnIndexOrThrow("category"))
        val description = cursor.getString(cursor.getColumnIndexOrThrow("description"))
        val imageUrlsString = cursor.getString(cursor.getColumnIndexOrThrow("imageUrlsString"))
        val landlordName = cursor.getString(cursor.getColumnIndexOrThrow("landlordName"))
        val landlordPhone = cursor.getString(cursor.getColumnIndexOrThrow("landlordPhone"))
        val landlordAvatar = cursor.getString(cursor.getColumnIndexOrThrow("landlordAvatar"))
        val landlordRating = cursor.getFloat(cursor.getColumnIndexOrThrow("landlordRating"))
        val isAvailable = cursor.getInt(cursor.getColumnIndexOrThrow("isAvailable")) == 1
        val isVerified = cursor.getInt(cursor.getColumnIndexOrThrow("isVerified")) == 1
        val isFavorite = cursor.getInt(cursor.getColumnIndexOrThrow("isFavorite")) == 1
        val amenityIdsString = cursor.getString(cursor.getColumnIndexOrThrow("amenityIdsString"))
        val createdDate = cursor.getString(cursor.getColumnIndexOrThrow("createdDate"))
        val electricityPrice = cursor.getString(cursor.getColumnIndexOrThrow("electricityPrice"))
        val waterPrice = cursor.getString(cursor.getColumnIndexOrThrow("waterPrice"))

        val category = try {
            RoomCategory.valueOf(categoryStr)
        } catch (e: Exception) {
            RoomCategory.PHONG_TRO
        }

        val imageUrls = if (imageUrlsString.isNullOrBlank()) emptyList() else imageUrlsString.split(",")
        val amenityIds = if (amenityIdsString.isNullOrBlank()) emptyList() else amenityIdsString.split(",")
        val amenities = DefaultAmenities.filter { amenityIds.contains(it.id) }

        return Room(
            id = id,
            title = title,
            price = price,
            deposit = deposit,
            area = area,
            address = address,
            district = district,
            city = city,
            category = category,
            description = description,
            imageUrls = imageUrls,
            landlordName = landlordName,
            landlordPhone = landlordPhone,
            landlordAvatar = landlordAvatar,
            landlordRating = landlordRating,
            isAvailable = isAvailable,
            isVerified = isVerified,
            isFavorite = isFavorite,
            amenities = amenities,
            createdDate = createdDate,
            electricityPrice = electricityPrice,
            waterPrice = waterPrice
        )
    }
}
