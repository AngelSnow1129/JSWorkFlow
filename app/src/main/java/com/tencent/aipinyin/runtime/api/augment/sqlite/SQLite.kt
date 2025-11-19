package com.tencent.aipinyin.runtime.api.augment.sqlite

import com.tencent.aipinyin.annotation.RhinoRuntimeFunctionInterface
import com.tencent.aipinyin.core.database.Database
import com.tencent.aipinyin.core.database.Database.DatabaseCallback
import com.tencent.aipinyin.extension.AnyExtensions.isJsNullish
import com.tencent.aipinyin.extension.AnyExtensions.jsBrief
import com.tencent.aipinyin.extension.AnyExtensions.jsSanitize
import com.tencent.aipinyin.extension.AnyExtensions.jsTryToJava
import com.tencent.aipinyin.extension.ScriptableObjectExtensions.inquire
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.api.SQLite.Companion.DEFAULT_READ_ONLY
import com.tencent.aipinyin.runtime.api.SQLite.Companion.DEFAULT_VERSION
import com.tencent.aipinyin.runtime.api.augment.Augmentable
import com.tencent.aipinyin.runtime.api.augment.Invokable
import com.tencent.aipinyin.util.RhinoUtils.coerceBoolean
import com.tencent.aipinyin.util.RhinoUtils.coerceIntNumber
import com.tencent.aipinyin.util.RhinoUtils.coerceString
import com.tencent.aipinyin.util.RhinoUtils.newNativeObject
import org.mozilla.javascript.NativeObject

class SQLite(private val scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Invokable {

    override val key = super.key.lowercase()

    override val selfAssignmentFunctions = listOf(
        ::open.name,
    )

    override fun invoke(vararg args: Any?): Database = ensureArgumentsLengthInRange(args, 1..3) { argList ->
        open(scriptRuntime, argList)
    }

    companion object {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun open(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Database = ensureArgumentsLengthInRange(args, 1..3) { argList ->
            val (name, options, callback) = argList

            val niceName = coerceString(name, "")
            require(niceName.isNotEmpty()) { "Argument name of sqlite.open() must not be empty" }

            val niceOptions = if (options.isJsNullish()) newNativeObject() else options
            require(niceOptions is NativeObject) { "Argument options ${options.jsBrief()} for sqlite.open() must be a JavaScript Object" }

            val niceCallback = callback.jsSanitize()?.jsTryToJava<DatabaseCallback>()
            require(niceCallback is DatabaseCallback?) { "Argument callback ${callback.jsBrief()} for sqlite.open() must be a DatabaseCallback" }

            scriptRuntime.sqlite.open(
                name = niceName,
                version = niceOptions.inquire("version", ::coerceIntNumber, DEFAULT_VERSION),
                readOnly = niceOptions.inquire("readOnly", ::coerceBoolean, DEFAULT_READ_ONLY),
                callback = niceCallback,
            )
        }

    }

}
