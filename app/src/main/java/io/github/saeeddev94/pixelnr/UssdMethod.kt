package io.github.saeeddev94.pixelnr

import androidx.annotation.StringRes

enum class UssdMethod(
    val value: Int,
    @param:StringRes val title: Int,
    @param:StringRes val description: Int,
) {
    CS_PREFERRED(
        value = 0,
        title = R.string.imsUssdCsPreferred,
        description = R.string.imsUssdCsPreferredDesc,
    ),
    IMS_PREFERRED(
        value = 1,
        title = R.string.imsUssdImsPreferred,
        description = R.string.imsUssdImsPreferredDesc,
    ),
    CS_ONLY(
        value = 2,
        title = R.string.imsUssdCsOnly,
        description = R.string.imsUssdCsOnlyDesc,
    ),
    IMS_ONLY(
        value = 3,
        title = R.string.imsUssdImsOnly,
        description = R.string.imsUssdImsOnlyDesc,
    );

    companion object {
        fun fromValue(value: Int): UssdMethod =
            entries.firstOrNull { it.value == value } ?: CS_PREFERRED
    }
}
