package org.ntqqrev.acidify.struct

import kotlin.js.JsExport

/**
 * 群打卡结果
 * @property title 打卡卡片标题
 * @property keepDayText 连续打卡天数文案
 * @property groupRankText 群内排名文案
 * @property clockInAt 打卡时间（Unix 时间戳，秒），服务端未返回时为 `0`
 * @property detailUrl 打卡详情链接
 */
@JsExport
data class GroupClockInResult internal constructor(
    val title: String,
    val keepDayText: String,
    val groupRankText: String,
    val clockInAt: Long,
    val detailUrl: String,
)
