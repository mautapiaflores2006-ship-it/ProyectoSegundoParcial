package com.upb.explorador

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.upb.explorador.ui.ExploradorApp
import com.upb.explorador.ui.theme.ExploradorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExploradorTheme {
                ExploradorApp()
            }
        }
    }
}
