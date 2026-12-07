package org.ntqqrev.acidify.internal.service.group

import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.oidb.SetGroupRemarkReq
import org.ntqqrev.acidify.internal.service.NoOutputOidbService
import org.ntqqrev.acidify.internal.util.pbEncode

internal object SetGroupRemark : NoOutputOidbService<SetGroupRemark.Req>(0xf16, 1) {
    class Req(
        val groupUin: Long,
        val remark: String
    )

    override fun buildOidb(client: AbstractClient, payload: Req): ByteArray = SetGroupRemarkReq(
        body = SetGroupRemarkReq.Body(
            groupUin = payload.groupUin,
            remark = payload.remark,
        )
    ).pbEncode()
}
