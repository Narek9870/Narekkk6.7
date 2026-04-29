package com.example.narekkk67

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.narekkk67.presentation.BleScreen
import com.example.narekkk67.ui.theme.Narekkk67Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Narekkk67Theme {
                BleScreen()
            }
        }
    }
}