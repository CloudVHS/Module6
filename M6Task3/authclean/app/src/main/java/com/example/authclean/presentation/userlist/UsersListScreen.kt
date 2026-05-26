package com.example.authclean.presentation.userlist

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.rememberAsyncImagePainter
import com.example.authclean.data.remote.dto.UserDto

@Composable
fun UsersListScreen(
    onUserClick: (Int) -> Unit,
    viewModel: UsersListViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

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
                Button(onClick = viewModel::loadUsers) {
                    Text("Повторить")
                }
            }
        }

        else -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 30.dp, bottom = 16.dp),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.users) { user ->
                    UserCard(user = user, onClick = { onUserClick(user.id) })
                }
            }
        }
    }
}

//@Composable
//fun UserCard(user: UserDto, onClick: () -> Unit) {
//    Card(
//        modifier = Modifier
//            .fillMaxWidth()
//            .clickable { onClick() }
//    ) {
//        Row(
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(12.dp)
//        ) {
//            Image(
//                painter = rememberAsyncImagePainter(user.image),
//                contentDescription = "Avatar",
//                modifier = Modifier.size(50.dp)
//            )
//            Spacer(modifier = Modifier.width(12.dp))
//            Column {
//                Text(text = "${user.firstName} ${user.lastName}", style = MaterialTheme.typography.titleMedium)
//                Text(text = user.username, style = MaterialTheme.typography.bodyMedium)
//                Text(text = user.email, style = MaterialTheme.typography.bodySmall)
//            }
//        }
//    }
//}

@Composable
fun UserCard(user: UserDto, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            if (user.avatarUrl != null) {
                Image(
                    painter = rememberAsyncImagePainter(user.avatarUrl),
                    contentDescription = "Avatar",
                    modifier = Modifier.size(50.dp)
                )
            } else {
                Box(modifier = Modifier.size(50.dp), contentAlignment = Alignment.Center) {
                    Text("👤")
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = user.username, style = MaterialTheme.typography.titleMedium)
                Text(text = user.email, style = MaterialTheme.typography.bodySmall)
                Text(text = "Level: ${user.currentHskLevel}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}