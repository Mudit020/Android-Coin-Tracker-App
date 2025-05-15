package com.mudit20.a34cointrcakerapp.presentation.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.mudit20.a34cointrcakerapp.ViewModel.CoinViewModel
import com.mudit20.a34cointrcakerapp.presentation.composable.CoinItem
import com.mudit20.a34cointrcakerapp.presentation.model.toCoinUi

@Composable
fun Coinlistscreen(
    modifier: Modifier = Modifier,
    viewModel: CoinViewModel= hiltViewModel()
){
    val coinliststate by viewModel.coinliststate.collectAsState()
    val loadingstate by viewModel.loadingstate.collectAsState()
    LaunchedEffect(Unit) {// we use when data value is change it get decompose so we don't want to call agian n agian
        viewModel.calGetCoinList()
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (loadingstate){
            CircularProgressIndicator()
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()){
                items(coinliststate.data.size){
                    CoinItem(coin=coinliststate.data[it].toCoinUi())
                }
            }
        }
    }
}