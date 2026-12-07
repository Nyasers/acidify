package org.ntqqrev.acidify.internal.service.group

import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.oidb.FetchGroupAtAllRemainReq
import org.ntqqrev.acidify.internal.proto.oidb.FetchGroupAtAllRemainResp
import org.ntqqrev.acidify.internal.service.OidbService
import org.ntqqrev.acidify.internal.util.pbDecode
import org.ntqqrev.acidify.internal.util.pbEncode
import org.ntqqrev.acidify.struct.GroupAtAllRemain

internal object FetchGroupAtAllRemain : OidbService<Long, GroupAtAllRemain>(0x8a7, 0) {
    override fun buildOidb(client: AbstractClient, payload: Long): ByteArray = FetchGroupAtAllRemainReq(
        subCommand = 1,
        limitTypeForUin = 2,
        limitTypeForGroup = 1,
        selfUin = client.uin,
        groupUin = payload,
    ).pbEncode()

    override fun parseOidb(client: AbstractClient, payload: ByteArray): GroupAtAllRemain {
        val resp = payload.pbDecode<FetchGroupAtAllRemainResp>()
        return GroupAtAllRemain(
            canAtAll = resp.canAtAll != 0,
            remainForUin = resp.remainForUin,
            remainForGroup = resp.remainForGroup,
            prompt = resp.prompt.ifEmpty { resp.promptAlt },
        )
    }
}
