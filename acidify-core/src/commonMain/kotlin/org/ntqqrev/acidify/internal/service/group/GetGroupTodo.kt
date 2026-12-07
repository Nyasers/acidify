package org.ntqqrev.acidify.internal.service.group

import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.oidb.GetGroupTodoReq
import org.ntqqrev.acidify.internal.proto.oidb.GetGroupTodoResp
import org.ntqqrev.acidify.internal.service.OidbService
import org.ntqqrev.acidify.internal.util.pbDecode
import org.ntqqrev.acidify.internal.util.pbEncode
import org.ntqqrev.acidify.struct.BotGroupTodo

internal object GetGroupTodo : OidbService<Long, GetGroupTodo.Resp>(0xf8e, 1) {
    class Resp(
        val todo: BotGroupTodo?
    )

    override fun buildOidb(client: AbstractClient, payload: Long): ByteArray = GetGroupTodoReq(
        groupUin = payload
    ).pbEncode()

    override fun parseOidb(client: AbstractClient, payload: ByteArray): Resp {
        val info = payload.pbDecode<GetGroupTodoResp>().info
        // 群里没设待办时服务端回的是一份空壳，序号为 0
        if (info.sequence == 0L) return Resp(null)
        return Resp(
            BotGroupTodo(
                groupUin = info.groupUin,
                sequence = info.sequence,
                title = info.title,
                creatorUin = info.creatorUin,
                creatorNickname = info.creatorNickname,
                createTime = info.createTime,
                appName = info.appName,
                jumpUrl = info.jumpUrl,
                iconUrl = info.iconUrl,
            )
        )
    }
}
