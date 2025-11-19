package com.tencent.aipinyin.runtime.api

import com.tencent.aipinyin.core.http.MutableOkHttp

/**
 * Created by SuperMonster003 on Jul 7, 2024.
 */
class Http {

    val okhttp = MutableOkHttp()

    fun client() = okhttp.client()

}
