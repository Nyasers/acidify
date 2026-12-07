package org.ntqqrev.acidify.struct

import kotlin.js.JsExport

/**
 * 群附加信息
 * @property groupUin 群号
 * @property latestMessageSeq 最新消息序列号
 * @property msgMask 群消息屏蔽设置
 */
@JsExport
data class BotGroupExtra internal constructor(
    val groupUin: Long,
    val latestMessageSeq: Long,
    val msgMask: GroupMsgMask,
)
