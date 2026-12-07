package org.ntqqrev.acidify.struct

import kotlin.js.JsExport

/**
 * 群待办
 * @property groupUin 群号
 * @property sequence 待办对应的消息序列号，完成与删除时都要带上
 * @property title 待办标题
 * @property creatorUin 创建者 QQ 号
 * @property creatorNickname 创建者昵称
 * @property createTime 创建时间（Unix 时间戳，秒）
 * @property appName 小程序来源名称
 * @property jumpUrl 跳转链接
 * @property iconUrl 图标链接
 */
@JsExport
data class BotGroupTodo internal constructor(
    val groupUin: Long,
    val sequence: Long,
    val title: String,
    val creatorUin: Long,
    val creatorNickname: String,
    val createTime: Long,
    val appName: String,
    val jumpUrl: String,
    val iconUrl: String,
)
