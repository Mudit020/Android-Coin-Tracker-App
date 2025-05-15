package com.mudit20.a34cointrcakerapp.domain.model.repository

import com.mudit20.a34cointrcakerapp.domain.model.Coin
import com.mudit20.a34cointrcakerapp.domain.model.ListofCoin
import com.mudit20.a34cointrcakerapp.utils.NetworkResult
import kotlinx.coroutines.flow.Flow

interface CoinRepository {
    suspend fun getCoinLIst(): NetworkResult<Flow<ListofCoin>>
}