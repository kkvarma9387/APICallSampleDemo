package com.kk.cleanartechturesample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kk.cleanartechturesample.presentation.userlistUI.UserListScreen
import com.kk.cleanartechturesample.presentation.viewmodel.UserListViewModel
import com.kk.cleanartechturesample.ui.theme.CleanArtechtureSampleTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val vm: UserListViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CleanArtechtureSampleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        val state by vm.state.collectAsState()
                        UserListScreen(
                            state = state,
                            onRefresh = { vm.fetchUsers() }
                        )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CleanArtechtureSampleTheme {
        Greeting("Android")
    }
}