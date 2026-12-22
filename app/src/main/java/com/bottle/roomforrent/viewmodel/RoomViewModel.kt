package com.bottle.roomforrent.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.bottle.roomforrent.data.RoomRepository
import com.bottle.roomforrent.model.DefaultAmenities
import com.bottle.roomforrent.model.FilterState
import com.bottle.roomforrent.model.Room
import com.bottle.roomforrent.model.RoomCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

sealed class Screen {
    object Home : Screen()
    object Favorites : Screen()
    object PostRoom : Screen()
    object Profile : Screen()
    data class RoomDetail(val roomId: String) : Screen()
}

private fun filterRoomList(roomList: List<Room>, filter: FilterState): List<Room> {
    return roomList.filter { room ->
        val matchesQuery = filter.searchQuery.isBlank() ||
                room.title.contains(filter.searchQuery, ignoreCase = true) ||
                room.address.contains(filter.searchQuery, ignoreCase = true) ||
                room.district.contains(filter.searchQuery, ignoreCase = true)

        val matchesCategory = filter.selectedCategory == RoomCategory.ALL ||
                room.category == filter.selectedCategory

        val matchesDistrict = filter.selectedDistrict == com.bottle.roomforrent.model.ALL_DISTRICTS ||
                room.district.equals(filter.selectedDistrict, ignoreCase = true)

        val matchesPrice = room.price <= filter.maxPrice

        val matchesVerified = !filter.onlyVerified || room.isVerified

        val matchesAmenities = filter.selectedAmenities.isEmpty() ||
                filter.selectedAmenities.all { amenityId ->
                    room.amenities.any { it.id == amenityId }
                }

        matchesQuery && matchesCategory && matchesDistrict && matchesPrice && matchesVerified && matchesAmenities
    }
}

class RoomViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: RoomRepository = RoomRepository(application)

    private val _currentScreen = MutableStateFlow<Screen>(Screen.Home)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _filterState = MutableStateFlow(FilterState())
    val filterState: StateFlow<FilterState> = _filterState.asStateFlow()

    val districts: List<String> = repository.districts

    private val _rooms = MutableStateFlow<List<Room>>(repository.getRooms())

    private val _filteredRooms = MutableStateFlow<List<Room>>(
        filterRoomList(_rooms.value, FilterState())
    )
    val filteredRooms: StateFlow<List<Room>> = _filteredRooms.asStateFlow()

    private val _favoriteRooms = MutableStateFlow<List<Room>>(
        _rooms.value.filter { it.isFavorite }
    )
    val favoriteRooms: StateFlow<List<Room>> = _favoriteRooms.asStateFlow()

    init {
        viewModelScope.launch {
            combine(_rooms, _filterState) { roomList, filter ->
                filterRoomList(roomList, filter)
            }.collect { filtered ->
                _filteredRooms.value = filtered
            }
        }
    }

    private fun refreshRooms() {
        val latest = repository.getRooms()
        _rooms.value = latest
        _favoriteRooms.value = latest.filter { it.isFavorite }
    }

    fun navigateTo(screen: Screen) {
        if (screen is Screen.Home || screen is Screen.Favorites) {
            refreshRooms()
        }
        _currentScreen.value = screen
    }

    fun toggleFavorite(roomId: String) {
        repository.toggleFavorite(roomId)
        refreshRooms()
    }

    fun updateSearchQuery(query: String) {
        _filterState.update { it.copy(searchQuery = query) }
    }

    fun selectCategory(category: RoomCategory) {
        _filterState.update { it.copy(selectedCategory = category) }
    }

    fun selectDistrict(district: String) {
        _filterState.update { it.copy(selectedDistrict = district) }
    }

    fun updateMaxPrice(maxPrice: Double) {
        _filterState.update { it.copy(maxPrice = maxPrice) }
    }

    fun toggleAmenityFilter(amenityId: String) {
        _filterState.update { current ->
            val newSet = if (current.selectedAmenities.contains(amenityId)) {
                current.selectedAmenities - amenityId
            } else {
                current.selectedAmenities + amenityId
            }
            current.copy(selectedAmenities = newSet)
        }
    }

    fun resetFilters() {
        _filterState.value = FilterState()
    }

    fun getRoom(roomId: String): Room? {
        return repository.getRoomById(roomId)
    }

    fun createAndPostRoom(
        title: String,
        price: Double,
        deposit: Double,
        area: Double,
        address: String,
        district: String,
        category: RoomCategory,
        description: String,
        landlordName: String,
        landlordPhone: String,
        selectedAmenityIds: List<String>
    ): Boolean {
        if (title.isBlank() || address.isBlank() || landlordPhone.isBlank()) return false

        val amenities = DefaultAmenities.filter { selectedAmenityIds.contains(it.id) }
        val newRoom = Room(
            id = "room_${UUID.randomUUID()}",
            title = title,
            price = price,
            deposit = deposit,
            area = area,
            address = address,
            district = district,
            category = category,
            description = description,
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?auto=format&fit=crop&w=800&q=80",
                "https://images.unsplash.com/photo-1502672260266-1c1ef2d93688?auto=format&fit=crop&w=800&q=80"
            ),
            landlordName = landlordName.ifBlank { "Chủ nhà" },
            landlordPhone = landlordPhone,
            isVerified = true,
            amenities = amenities,
            createdDate = "Vừa xong"
        )
        repository.addRoom(newRoom)
        refreshRooms()
        _currentScreen.value = Screen.Home
        return true
    }
}
