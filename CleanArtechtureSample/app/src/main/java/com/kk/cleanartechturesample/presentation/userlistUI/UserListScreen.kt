package com.kk.cleanartechturesample.presentation.userlistUI

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kk.cleanartechturesample.domain.model.User

@Composable
fun UserListScreen(state: UserListState, onRefresh: () -> Unit) {
    when (state) {
        is UserListState.Idle, is UserListState.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is UserListState.Error -> {
            Column(
                modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Error: ${state.message}")
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onRefresh) {
                    Text("Retry")
                }
            }
        }

        is UserListState.Success -> {
            UsersList(users = state.users, onRefresh = onRefresh)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsersList(users: List<User>, onRefresh: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("Users (${users.size})") },
            actions = {
                IconButton(onClick = onRefresh) {
                    Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                }
            }
        )
        LazyColumn(
            modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp)
        ) {
            items(users) { user ->
                UserRow(user)
            }
        }
    }
}

@Composable
fun UserRow(user: User) {
    Card(
        modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = user.name, style = typography.bodyMedium)
            user.company?.let { Text(text = it, style = MaterialTheme.typography.bodyMedium) }
            user.email?.let { Text(text = it, style = MaterialTheme.typography.bodySmall) }
        }
    }
}