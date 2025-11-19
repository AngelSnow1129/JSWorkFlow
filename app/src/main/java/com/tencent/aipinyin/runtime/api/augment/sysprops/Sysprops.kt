package com.tencent.aipinyin.runtime.api.augment.sysprops

import com.tencent.aipinyin.annotation.RhinoRuntimeFunctionInterface
import com.tencent.aipinyin.extension.AnyExtensions.isJsNullish
import com.tencent.aipinyin.extension.ArrayExtensions.toNativeObject
import com.tencent.aipinyin.extension.ScriptableExtensions.prop
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.api.augment.Augmentable
import com.tencent.aipinyin.runtime.api.augment.Invokable
import com.tencent.aipinyin.runtime.exception.ShouldNeverHappenException
import com.tencent.aipinyin.util.AndroidUtils.SystemProperties
import com.tencent.aipinyin.util.RhinoUtils.coerceBoolean
import com.tencent.aipinyin.util.RhinoUtils.coerceIntNumber
import com.tencent.aipinyin.util.RhinoUtils.coerceString
import com.tencent.aipinyin.util.StringUtils.convertRegex
import org.mozilla.javascript.NativeObject
import org.mozilla.javascript.regexp.NativeRegExp

@Suppress("UNUSED_PARAMETER")
class SysProps(scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime), Invokable {

    override val key = super.key.lowercase()

    override val selfAssignmentFunctions = listOf(
        ::get.name,
        ::getInt.name,
        ::getBoolean.name,
        ::getAll.name,
    )

    companion object {

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun get(scriptRuntime: ScriptRuntime, args: Array<out Any?>): String? = ensureArgumentsLengthInRange(args, 1..2) { argList ->
            val (propName, defaultValue) = argList
            SystemProperties.get(coerceString(propName), if (defaultValue.isJsNullish()) null else coerceString(defaultValue))
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun getInt(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Int = ensureArgumentsLengthInRange(args, 1..2) { argList ->
            val (propName, defaultValue) = argList
            SystemProperties.getInt(coerceString(propName), if (defaultValue.isJsNullish()) null else coerceIntNumber(defaultValue))
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun getBoolean(scriptRuntime: ScriptRuntime, args: Array<out Any?>): Boolean = ensureArgumentsLengthInRange(args, 1..2) { argList ->
            val (propName, defaultValue) = argList
            SystemProperties.getBoolean(coerceString(propName), if (defaultValue.isJsNullish()) null else coerceBoolean(defaultValue))
        }

        @JvmStatic
        @RhinoRuntimeFunctionInterface
        fun getAll(scriptRuntime: ScriptRuntime, args: Array<out Any?>): NativeObject = ensureArgumentsAtMost(args, 2) { argList ->
            val all = SystemProperties.getAll()
            when (argList.size) {
                2 -> {
                    val (keyFilter, valueFilter) = argList
                    all.filter {
                        matchFilter(it.key, keyFilter) && matchFilter(it.value, valueFilter)
                    }.toNativeObject()
                }
                1 -> {
                    val (arg) = argList
                    val keyFilter: Any?
                    val valueFilter: Any?
                    when (arg) {
                        is NativeObject -> {
                            keyFilter = arg.prop("key") ?: arg.prop("keys")
                            valueFilter = arg.prop("value") ?: arg.prop("values")
                        }
                        else -> {
                            keyFilter = arg
                            valueFilter = null
                        }
                    }
                    getAll(scriptRuntime, arrayOf(keyFilter, valueFilter))
                }
                0 -> all.toNativeObject()
                else -> throw ShouldNeverHappenException()
            }
        }

        private fun matchFilter(input: String, filter: Any?) = when {
            filter.isJsNullish() -> true
            filter is NativeRegExp -> Regex(convertRegex(filter.toString())).containsMatchIn(input)
            else -> input.contains(coerceString(filter))
        }

    }

}
