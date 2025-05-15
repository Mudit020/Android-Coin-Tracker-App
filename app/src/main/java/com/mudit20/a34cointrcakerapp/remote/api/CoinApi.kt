package com.mudit20.a34cointrcakerapp.remote.api

import com.mudit20.a34cointrcakerapp.remote.model.response.CoinListResponse
import retrofit2.http.GET

interface CoinApi {
    @GET("v3/assets")
    suspend fun getCoinList(): CoinListResponse
}