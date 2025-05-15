package com.mudit20.a34cointrcakerapp.data.respository

import android.util.Log.e
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.isSystemInDarkTheme
import com.mudit20.a34cointrcakerapp.data.mapper.toCoinList
import com.mudit20.a34cointrcakerapp.domain.model.Coin
import com.mudit20.a34cointrcakerapp.domain.model.ListofCoin
import com.mudit20.a34cointrcakerapp.domain.model.repository.CoinRepository
import com.mudit20.a34cointrcakerapp.remote.api.CoinApi
import com.mudit20.a34cointrcakerapp.utils.NetworkResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.lang.Exception
import javax.inject.Inject

class CoinRepositoryimp @Inject constructor (val api: CoinApi): CoinRepository {
    override suspend fun getCoinLIst(): NetworkResult<Flow<ListofCoin>> {
        return try{
            NetworkResult.Loading
            val CoinListFlow=flow{
                val coinlist=api.getCoinList().toCoinList()
                emit(coinlist)
            }
            NetworkResult.Success(CoinListFlow)

        }catch (e: Exception){
            NetworkResult.Error(e.message)

        }

    }
}