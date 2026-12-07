package org.ntqqrev.acidify.internal.service.group

import org.ntqqrev.acidify.exception.ServiceException
import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.oidb.TransferGroupReq
import org.ntqqrev.acidify.internal.proto.oidb.TransferGroupResp
import org.ntqqrev.acidify.internal.service.OidbService
import org.ntqqrev.acidify.internal.util.pbDecode
import org.ntqqrev.acidify.internal.util.pbEncode

internal object TransferGroup : OidbService<TransferGroup.Req, Unit>(0x89e, 0, true) {
    class Req(
        val groupUin: Long,
        val oldOwnerUin: Long,
        val newOwnerUin: Long
    )

    override fun buildOidb(client: AbstractClient, payload: Req): ByteArray = TransferGroupReq(
        groupUin = payload.groupUin,
        oldOwnerUin = payload.oldOwnerUin,
        newOwnerUin = payload.newOwnerUin,
    ).pbEncode()

    override fun parseOidb(client: AbstractClient, payload: ByteArray) {
        val resp = payload.pbDecode<TransferGroupResp>()
        if (resp.resultCode != 0) {
            throw ServiceException(cmd, resp.resultCode, resp.message)
        }
    }
}
