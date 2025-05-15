package com.mudit20.a34cointrcakerapp.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mudit20.a34cointrcakerapp.domain.model.ListofCoin
import com.mudit20.a34cointrcakerapp.domain.usecase.CoinUseCase
import com.mudit20.a34cointrcakerapp.utils.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CoinViewModel @Inject constructor(val coinusecase: CoinUseCase): ViewModel() {
    private var _coinListstate= MutableStateFlow(ListofCoin(emptyList(),0))
    val coinliststate=_coinListstate

    private val _loadingstate= MutableStateFlow(false)
    val loadingstate=_loadingstate

    fun calGetCoinList()=viewModelScope.launch{
        _loadingstate.value=true
        when(val result=coinusecase.invoke()){
            is NetworkResult.Success->{
                _loadingstate.value=false
                result.data?.collect{
                    _coinListstate.value=it
                }
            }

            is NetworkResult.Error->{
                _loadingstate.value=false
            }
            else->{
                _loadingstate.value=false
            }
        }
    }
}