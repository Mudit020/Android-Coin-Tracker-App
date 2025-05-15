package com.mudit20.a34cointrcakerapp.domain.model

import com.mudit20.a34cointrcakerapp.presentation.model.DisplayNumber
import com.mudit20.a34cointrcakerapp.remote.model.response.CoinDataResponse
import com.squareup.moshi.Json
import kotlinx.serialization.Serializable

@Serializable
data class ListofCoin(
   val data: List<Coin>,
   val timestamp: Long
)

@Serializable
 data class Coin(
    val id: String,
    val rank: String,
    val name: String,
    val symbol: String,
    val marketcapusd: Double,
    val priceusd: Double,
    val changePercent24Hr: Double
)