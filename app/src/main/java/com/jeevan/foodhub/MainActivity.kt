package com.jeevan.foodhub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.jeevan.foodhub.navigation.NavGraph
import com.jeevan.foodhub.ui.theme.FoodhubTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            FoodhubTheme {
                NavGraph()
            }
        }
    }
}