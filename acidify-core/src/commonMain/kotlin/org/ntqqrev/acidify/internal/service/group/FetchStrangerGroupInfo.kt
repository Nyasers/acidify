package org.ntqqrev.acidify.internal.service.group

import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.oidb.FetchStrangerGroupInfoReq
import org.ntqqrev.acidify.internal.proto.oidb.FetchStrangerGroupInfoResp
import org.ntqqrev.acidify.internal.service.OidbService
import org.ntqqrev.acidify.internal.util.checkRetCode
import org.ntqqrev.acidify.internal.util.pbDecode
import org.ntqqrev.acidify.internal.util.pbEncode
import org.ntqqrev.acidify.struct.BotStrangerGroupInfo
import kotlin.random.Random

internal object FetchStrangerGroupInfo : OidbService<Long, BotStrangerGroupInfo>(0x88d, 110) {
    override fun buildOidb(client: AbstractClient, payload: Long): ByteArray = FetchStrangerGroupInfoReq(
        random = Random.nextInt(),
        groups = listOf(
            FetchStrangerGroupInfoReq.Group(
                groupUin = payload,
                // 参考实现也填一份全零的空壳 GroupInfo
                info = FetchStrangerGroupInfoReq.Group.Info(),
            )
        )
    ).pbEncode()

    override fun parseOidb(client: AbstractClient, payload: ByteArray): BotStrangerGroupInfo {
        val resp = payload.pbDecode<FetchStrangerGroupInfoResp>()
        val group = resp.groups.firstOrNull()
            ?: throw IllegalStateException(
                "服务端没有返回群信息" + if (resp.errorInfo.isEmpty()) "" else "：${resp.errorInfo}"
            )
        checkRetCode(group.resultCode, resp.errorInfo)

        val info = group.info
        return BotStrangerGroupInfo(
            groupUin = group.groupUin,
            name = info.name,
            memo = info.memo,
            memberCount = info.memberCount,
            maxMemberCount = info.maxMemberCount,
            createTime = info.createTime,
            ownerUin = info.ownerUin,
        )
    }
}
