package org.ntqqrev.acidify.internal.service.group

import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.oidb.GroupClockInReq
import org.ntqqrev.acidify.internal.proto.oidb.GroupClockInResp
import org.ntqqrev.acidify.internal.service.OidbService
import org.ntqqrev.acidify.internal.util.checkRetCode
import org.ntqqrev.acidify.internal.util.pbDecode
import org.ntqqrev.acidify.internal.util.pbEncode
import org.ntqqrev.acidify.struct.GroupClockInResult

internal object SendGroupSign : OidbService<SendGroupSign.Req, GroupClockInResult>(0xeb7, 1) {
    class Req(
        val groupUin: Long
    )

    override fun buildOidb(client: AbstractClient, payload: Req): ByteArray = GroupClockInReq(
        body = GroupClockInReq.Body(
            // 请求里两个号码都是字符串形态，不是 uid
            selfUin = client.uin.toString(),
            groupUin = payload.groupUin.toString(),
            clientVersion = client.currentVersion,
        )
    ).pbEncode()

    override fun parseOidb(client: AbstractClient, payload: ByteArray): GroupClockInResult {
        val body = payload.pbDecode<GroupClockInResp>().body
        checkRetCode(body.ret.retCode, body.ret.msg)

        val info = body.info
        // words[0] 是群内排名文案，words[1] 是打卡时间戳字符串
        return GroupClockInResult(
            title = info.title,
            keepDayText = info.keepDayText,
            groupRankText = info.words.getOrNull(0) ?: "",
            clockInAt = info.words.getOrNull(1)?.toLongOrNull() ?: 0L,
            detailUrl = info.detailUrl,
        )
    }
}
