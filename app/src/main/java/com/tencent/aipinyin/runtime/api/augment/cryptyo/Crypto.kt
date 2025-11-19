package com.tencent.aipinyin.runtime.api.augment.cryptyo

import com.tencent.aipinyin.runtime.api.augment.Augmentable
import kotlin.reflect.KClass
import com.tencent.aipinyin.core.crypto.Crypto as CoreCrypto

object Crypto : Augmentable() {

    override val selfAssignmentJavaClasses = listOf<Pair<String, KClass<*>>>(
        "Key" to CoreCrypto.Key::class,
        "KeyPair" to CoreCrypto.KeyPair::class,
    )

}