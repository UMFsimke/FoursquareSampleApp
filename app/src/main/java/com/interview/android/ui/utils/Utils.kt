package com.interview.android.ui.utils

import android.content.Context
import com.interview.android.R
import com.interview.android.data.network.model.HttpException
import java.net.UnknownHostException

interface Utils {

    companion object {

        @JvmStatic
        fun parseErrorMessage(context: dagger.Lazy<Context>, exception: Exception): String {
            val errorMessage = when (exception) {
                is HttpException -> exception.message

                is UnknownHostException -> context.get()
                    .getString(R.string.no_internet_connection_error)

                else -> exception.message
            }

            return errorMessage ?: context.get().getString(R.string.generic_error_message)
        }
    }
}