package com.mudit20.a34cointrcakerapp.domain.usecase

import com.mudit20.a34cointrcakerapp.domain.model.repository.CoinRepository
import javax.inject.Inject

class CoinUseCase @Inject constructor(val repository: CoinRepository) {
    suspend operator fun invoke() = repository.getCoinLIst()

}