package com.tencent.aipinyin.ui.main.drawer

interface IPermissionAdbItem : IPermissionItem {

    fun requestWithAdb(): Boolean

    fun revokeWithAdb(): Boolean

}
