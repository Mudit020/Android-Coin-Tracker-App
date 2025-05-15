package com.mudit20.a34cointrcakerapp.presentation.model

import androidx.annotation.DrawableRes
import com.mudit20.a34cointrcakerapp.domain.model.Coin
import com.mudit20.a34cointrcakerapp.remote.model.response.CoinDataResponse
import com.mudit20.a34cointrcakerapp.presentation.utils.getdrawableforCoin
import java.text.NumberFormat

data class CoinUi(
    val id: String,
    val rank: String,
    val name: String,
    val symbol: String,
    val marketcapusd: DisplayNumber,
    val priceusd: DisplayNumber,
    val changePercent24Hr: DisplayNumber,
    @DrawableRes val icon: Int
)

data class DisplayNumber(
    val value: Double,
    val formattedValue: String
)

fun Coin.toCoinUi(): CoinUi {
    return CoinUi(
        id = id,
        rank = rank,
        name = name,
        symbol = symbol,
        marketcapusd = marketcapusd.toDisplayNumberFormat(),
        priceusd = priceusd.toDisplayNumberFormat(),
        changePercent24Hr = changePercent24Hr.toDisplayNumberFormat(),
        icon = android.R.drawable.ic_menu_gallery
    )
}

fun Double.toDisplayNumberFormat(): DisplayNumber {
    val formatter = NumberFormat.getNumberInstance(java.util.Locale.getDefault()).apply {
        maximumFractionDigits = 2
        minimumFractionDigits = 2
    }
    return DisplayNumber(this, formatter.format(this))
}
