package io.github.saeeddev94.pixelnr.ui.home

import io.github.saeeddev94.pixelnr.ImsOption
import io.github.saeeddev94.pixelnr.UssdMethod

sealed interface ImsState {
    data object Loading : ImsState
    data class Loaded(
        val values: Map<ImsOption, Boolean>,
        val ussdMethod: UssdMethod = UssdMethod.CS_PREFERRED,
    ) : ImsState
    data class Failed(val reason: String?) : ImsState
}
