package org.ntqqrev.acidify.struct

import kotlin.js.JsExport

/**
 * 群 @全体 剩余次数
 * @property canAtAll 当前是否还能 @全体
 * @property remainForUin 自己本周剩余的 @全体 次数
 * @property remainForGroup 本群本周剩余的 @全体 次数
 * @property prompt 服务端返回的提示文案
 */
@JsExport
data class GroupAtAllRemain internal constructor(
    val canAtAll: Boolean,
    val remainForUin: Int,
    val remainForGroup: Int,
    val prompt: String,
)
