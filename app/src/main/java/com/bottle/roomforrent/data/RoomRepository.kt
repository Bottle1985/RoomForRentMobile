package com.bottle.roomforrent.data

import android.content.Context
import com.bottle.roomforrent.data.local.RoomDatabaseHelper
import com.bottle.roomforrent.model.Room

class RoomRepository(context: Context) {

    private val dbHelper = RoomDatabaseHelper.getInstance(context)

    val districts: List<String> = listOf(
        com.bottle.roomforrent.model.ALL_DISTRICTS,
        "Bình Thạnh",
        "Quận 1",
        "TP. Thủ Đức",
        "Quận 7",
        "Tân Bình",
        "Quận 3",
        "Gò Vấp"
    )

    fun getRooms(): List<Room> {
        return dbHelper.getAllRooms()
    }

    fun toggleFavorite(roomId: String) {
        val room = dbHelper.getRoomById(roomId)
        if (room != null) {
            dbHelper.updateFavorite(roomId, !room.isFavorite)
        }
    }

    fun addRoom(room: Room) {
        dbHelper.addRoom(room)
    }

    fun getRoomById(roomId: String): Room? {
        return dbHelper.getRoomById(roomId)
    }
}
