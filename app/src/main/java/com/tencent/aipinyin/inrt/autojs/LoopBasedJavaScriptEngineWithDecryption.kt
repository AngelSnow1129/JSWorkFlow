package com.tencent.aipinyin.inrt.autojs

import android.content.Context
import com.tencent.aipinyin.engine.LoopBasedJavaScriptEngine
import com.tencent.aipinyin.engine.encryption.ScriptEncryption
import com.tencent.aipinyin.pio.PFiles
import com.tencent.aipinyin.runtime.ScriptRuntime
import com.tencent.aipinyin.script.EncryptedScriptFileHeader
import com.tencent.aipinyin.script.EncryptedScriptFileHeader.BLOCK_SIZE
import com.tencent.aipinyin.script.JavaScriptFileSource
import com.tencent.aipinyin.script.ScriptSource
import com.tencent.aipinyin.script.StringScriptSource

class LoopBasedJavaScriptEngineWithDecryption(scriptRuntime: ScriptRuntime, context: Context) : LoopBasedJavaScriptEngine(scriptRuntime, context) {

    override fun execute(source: ScriptSource?, callback: ExecuteCallback?) {
        if (source is JavaScriptFileSource) {
            try {
                val file = source.file
                val bytes = PFiles.readBytes(file.path)
                if (EncryptedScriptFileHeader.isValidFile(bytes)) {
                    super.execute(StringScriptSource(file.name, String(ScriptEncryption.decrypt(bytes, BLOCK_SIZE))), callback)
                } else {
                    super.execute(source, callback)
                }
            } catch (e: Throwable) {
                e.printStackTrace()
            }
        } else {
            super.execute(source, callback)
        }
    }

}