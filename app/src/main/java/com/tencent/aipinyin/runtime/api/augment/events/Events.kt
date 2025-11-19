package com.tencent.aipinyin.runtime.api.augment.events

import com.tencent.aipinyin.annotation.RhinoRuntimeFunctionInterface
import com.tencent.aipinyin.core.eventloop.EventEmitter
import com.tencent.aipinyin.core.looper.MainThreadProxy
import com.tencent.aipinyin.extension.AnyExtensions.isJsNullish
import com.tencent.aipinyin.extension.AnyExtensions.jsSpecies
import com.tencent.aipinyin.extension.FlexibleArray
import com.tencent.aipinyin.extension.ScriptableExtensions.defineProp
import com.tencent.aipinyin.extension.ScriptableExtensions.hasProp
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.runtime.api.augment.Augmentable
import com.tencent.aipinyin.runtime.exception.WrappedIllegalArgumentException
import com.tencent.aipinyin.util.RhinoUtils.NOT_CONSTRUCTABLE
import com.tencent.aipinyin.util.RhinoUtils.callFunction
import com.tencent.aipinyin.util.RhinoUtils.newBaseFunction
import com.tencent.aipinyin.util.RhinoUtils.newNativeObject
import org.mozilla.javascript.Context
import org.mozilla.javascript.NativeJavaMethod
import org.mozilla.javascript.Scriptable
import org.mozilla.javascript.ScriptableObject
import java.lang.reflect.Modifier

class Events(scriptRuntime: ScriptRuntime) : Augmentable(scriptRuntime) {

    override val selfAssignmentFunctions = listOf(
        ::__asEmitter__.name,
    )

    companion object : FlexibleArray() {

        @JvmStatic
        @Suppress("FunctionName")
        @RhinoRuntimeFunctionInterface
        fun __asEmitter__(scriptRuntime: ScriptRuntime, args: Array<out Any?>): ScriptableObject = ensureArgumentsAtMost(args, 2) { arguments ->
            var (obj, thread) = arguments
            if (obj.isJsNullish()) {
                obj = newNativeObject()
            }
            require(obj is ScriptableObject) { "Argument obj for events.__asEmitter__ must be a ScriptableObject" }
            val emitter: EventEmitter = when {
                thread.isJsNullish() -> scriptRuntime.events.emitter()
                thread is MainThreadProxy -> scriptRuntime.events.emitter(thread)
                thread is Thread -> scriptRuntime.events.emitter(thread)
                else -> throw WrappedIllegalArgumentException("Argument thread for events.__asEmitter__ must be a MainThreadProxy or Thread instead of ${thread.jsSpecies()}")
            }
            val scope = scriptRuntime.topLevelScope
            emitter.javaClass.declaredMethods.filter {
                !obj.hasProp(it.name) && it.name.matches(Regex("\\w+")) && Modifier.isPublic(it.modifiers)
            }.forEach { method ->
                obj.defineProp(method.name, newBaseFunction(method.name, { argList ->
                    val thisObj = Context.javaToJS(emitter, scope) as Scriptable
                    callFunction(scriptRuntime, NativeJavaMethod(method, method.name), scope, thisObj, arrayOf(*argList))
                }, NOT_CONSTRUCTABLE))
            }
            obj
        }

    }

}