package com.bottle.roomforrent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bottle.roomforrent.ui.components.BottomNavigationBar
import com.bottle.roomforrent.ui.screens.FavoritesScreen
import com.bottle.roomforrent.ui.screens.HomeScreen
import com.bottle.roomforrent.ui.screens.PostRoomScreen
import com.bottle.roomforrent.ui.screens.ProfileScreen
import com.bottle.roomforrent.ui.screens.RoomDetailScreen
import com.bottle.roomforrent.ui.theme.RoomForRentTheme
import com.bottle.roomforrent.viewmodel.RoomViewModel
import com.bottle.roomforrent.viewmodel.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoomForRentTheme {
                RoomForRentApp()
            }
        }
    }
}

@Composable
fun RoomForRentApp(
    viewModel: RoomViewModel = viewModel()
) {
    val currentScreen by viewModel.currentScreen.collectAsState()

    // Handle Back Button when viewing Room Detail screen
    if (currentScreen is Screen.RoomDetail) {
        BackHandler {
            viewModel.navigateTo(Screen.Home)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (currentScreen !is Screen.RoomDetail) {
                BottomNavigationBar(
                    currentScreen = currentScreen,
                    onNavigate = { screen -> viewModel.navigateTo(screen) }
                )
            }
        }
    ) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)

        when (val screen = currentScreen) {
            is Screen.Home -> {
                HomeScreen(
                    viewModel = viewModel,
                    onRoomClick = { roomId ->
                        viewModel.navigateTo(Screen.RoomDetail(roomId))
                    },
                    modifier = contentModifier
                )
            }
            is Screen.Favorites -> {
                FavoritesScreen(
                    viewModel = viewModel,
                    onRoomClick = { roomId ->
                        viewModel.navigateTo(Screen.RoomDetail(roomId))
                    },
                    onExploreClick = {
                        viewModel.navigateTo(Screen.Home)
                    },
                    modifier = contentModifier
                )
            }
            is Screen.PostRoom -> {
                PostRoomScreen(
                    viewModel = viewModel,
                    modifier = contentModifier
                )
            }
            is Screen.Profile -> {
                ProfileScreen(
                    viewModel = viewModel,
                    modifier = contentModifier
                )
            }
            is Screen.RoomDetail -> {
                RoomDetailScreen(
                    roomId = screen.roomId,
                    viewModel = viewModel,
                    onBackClick = {
                        viewModel.navigateTo(Screen.Home)
                    }
                )
            }
        }
    }
}
