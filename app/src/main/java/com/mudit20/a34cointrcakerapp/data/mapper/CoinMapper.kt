package com.mudit20.a34cointrcakerapp.data.mapper

import com.mudit20.a34cointrcakerapp.domain.model.Coin
import com.mudit20.a34cointrcakerapp.domain.model.ListofCoin
import com.mudit20.a34cointrcakerapp.remote.model.response.CoinDataResponse
import com.mudit20.a34cointrcakerapp.remote.model.response.CoinListResponse

fun CoinListResponse.toCoinList(): ListofCoin{
    return ListofCoin(
        data=data?.mapNotNull { it.toCoin() }?:emptyList(),
        timestamp=timestamp?:0
    )

}
fun CoinDataResponse.toCoin():Coin?{
    val id=id?:return  null
    val rank=rank?: return null
    val name=name?:return null
    val symbol=symbol?:return null
    val priceUsd=priceUsd?:return null
    val changePercent24Hr=changePercent24Hr?:return null
    val marketCapUsd=marketCapUsd?:return null
    return Coin(
        id=id,
        rank=rank,
        name=name,
        symbol=symbol,
        priceusd=priceUsd.toDouble(),
        changePercent24Hr=changePercent24Hr.toDouble(),
        marketcapusd=marketCapUsd.toDouble()
    )
}