package com.mudit20.a34cointrcakerapp.presentation.composable

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mudit20.a34cointrcakerapp.domain.model.Coin
import com.mudit20.a34cointrcakerapp.presentation.model.CoinUi
import com.mudit20.a34cointrcakerapp.presentation.model.toCoinUi
import com.mudit20.a34cointrcakerapp.presentation.utils.getdrawableforCoin
import com.mudit20.a34cointrcakerapp.ui.theme._34CoinTrcakerAppTheme

@Composable
fun CoinItem(modifier: Modifier = Modifier, coin: CoinUi) {

    val contentTextColor = if (isSystemInDarkTheme()) Color.White else Color.Black

    Card(
        modifier = modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSystemInDarkTheme()) Color(0xFF424242) else Color(0xFFFAFAFA)
        )
    ) {
        Row(
            modifier = Modifier.padding(15.dp), 
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            
            Icon(
                painter = painterResource(id = getdrawableforCoin(coin.symbol)),//yaha me vector resources nhi le rha tha ilsiye yeh wla use kiye vector ke liye vector chaiyeh
                contentDescription = coin.name,
                tint = Color.Unspecified, // Use original colors from the vector drawable
                modifier = Modifier.size(80.dp)
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(text = coin.name, color = contentTextColor, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = coin.symbol, color = contentTextColor, fontSize = 16.sp, fontWeight = FontWeight.Thin)
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(text = coin.priceusd.formattedValue, color = contentTextColor, fontSize = 20.sp)
                Text(
                    text = coin.changePercent24Hr.formattedValue,
                    color = if (coin.changePercent24Hr.value >= 0) Color.Green else Color.Red,
                    fontSize = 16.sp
                )
            }
        }
    }
}


@PreviewLightDark()
@Composable
fun CoinItemScreenPreview() {
    _34CoinTrcakerAppTheme {
        CoinItem(coin = previewCoin)
    }
}

internal val previewCoin = Coin(
    id = "1",
    rank = "1",
    name = "Bitcoin",
    symbol = "BTC",
    marketcapusd = 123.45,
    priceusd = 345.67,
    changePercent24Hr = 1.2
).toCoinUi()