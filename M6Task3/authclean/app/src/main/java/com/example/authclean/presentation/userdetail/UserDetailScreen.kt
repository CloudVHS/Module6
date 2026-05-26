package com.example.authclean.presentation.userdetail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.rememberAsyncImagePainter

@Composable
fun UserDetailScreen(
    userId: Int,
    onLogout: () -> Unit,
    viewModel: UserDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(userId) {
        viewModel.loadUser(userId)
    }

    LaunchedEffect(state.isLoggedOut) {
        if (state.isLoggedOut) {
            viewModel.resetLogout()
            onLogout()
        }
    }

    when {
        state.isLoading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        state.error != null -> {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(text = state.error ?: "Ошибка")
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = { viewModel.loadUser(userId) }) {
                    Text("Повторить")
                }
            }
        }
//        else -> {
//            state.user?.let { user ->
//                Column(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .padding(16.dp),
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    Image(
//                        painter = rememberAsyncImagePainter(user.image),
//                        contentDescription = "Avatar",
//                        modifier = Modifier.size(150.dp)
//                    )
//                    Spacer(modifier = Modifier.height(16.dp))
//                    Text(
//                        text = "${user.firstName} ${user.lastName}",
//                        style = MaterialTheme.typography.headlineMedium
//                    )
//                    Spacer(modifier = Modifier.height(8.dp))
//                    Text(
//                        text = user.email,
//                        style = MaterialTheme.typography.bodyLarge
//                    )
//                    Spacer(modifier = Modifier.height(24.dp))
//                    Button(
//                        onClick = viewModel::logout,
//                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
//                    ) {
//                        Text("Выйти")
//                    }
//                }
//            }
//        }

        else -> {
            state.user?.let { user ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (user.avatarUrl != null) {
                        Image(
                            painter = rememberAsyncImagePainter(user.avatarUrl),
                            contentDescription = "Avatar",
                            modifier = Modifier.size(150.dp)
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .size(150.dp)
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("👤", fontSize = MaterialTheme.typography.displayMedium.fontSize)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = user.username,
                        style = MaterialTheme.typography.headlineMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = user.email,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Level: ${user.currentHskLevel}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = viewModel::logout,
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    ) {
                        Text("Выйти")
                    }
                }
            }
        }
    }
}