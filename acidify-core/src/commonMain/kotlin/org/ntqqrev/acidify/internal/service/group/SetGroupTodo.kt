package org.ntqqrev.acidify.internal.service.group

import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.oidb.GroupTodoReq
import org.ntqqrev.acidify.internal.service.NoOutputOidbService
import org.ntqqrev.acidify.internal.util.pbEncode

internal object SetGroupTodo : NoOutputOidbService<SetGroupTodo.Req>(0xf90, 1) {
    class Req(
        val groupUin: Long,
        val sequence: Long
    )

    override fun buildOidb(client: AbstractClient, payload: Req): ByteArray = GroupTodoReq(
        groupUin = payload.groupUin,
        sequence = payload.sequence,
    ).pbEncode()
}

internal object FinishGroupTodo : NoOutputOidbService<Long>(0xf90, 2) {
    override fun buildOidb(client: AbstractClient, payload: Long): ByteArray = GroupTodoReq(
        groupUin = payload
    ).pbEncode()
}

internal object RemoveGroupTodo : NoOutputOidbService<Long>(0xf90, 3) {
    override fun buildOidb(client: AbstractClient, payload: Long): ByteArray = GroupTodoReq(
        groupUin = payload
    ).pbEncode()
}
