package org.ntqqrev.acidify.struct

import kotlin.js.JsExport

/**
 * 陌生人视角的群信息
 * @property groupUin 群号
 * @property name 群名称，服务端未下发时为空串
 * @property memo 群简介，服务端未下发时为空串
 * @property memberCount 群成员数量
 * @property maxMemberCount 群成员上限
 * @property createTime 群创建时间（Unix 时间戳，秒）
 * @property ownerUin 群主 QQ 号
 */
@JsExport
data class BotStrangerGroupInfo internal constructor(
    val groupUin: Long,
    val name: String,
    val memo: String,
    val memberCount: Int,
    val maxMemberCount: Int,
    val createTime: Long,
    val ownerUin: Long,
)
