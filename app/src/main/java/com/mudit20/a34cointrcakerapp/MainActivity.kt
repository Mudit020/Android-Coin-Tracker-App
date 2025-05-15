package com.mudit20.a34cointrcakerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.mudit20.a34cointrcakerapp.presentation.screen.Coinlistscreen
import com.mudit20.a34cointrcakerapp.ui.theme._34CoinTrcakerAppTheme
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _34CoinTrcakerAppTheme {
                Scaffold {
                    Coinlistscreen(modifier = Modifier.padding(it))
                }
            }
        }
    }
}

