package org.ntqqrev.acidify.internal.service.system

import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.system.SetOnlineStatusReq
import org.ntqqrev.acidify.internal.proto.system.SetOnlineStatusResp
import org.ntqqrev.acidify.internal.service.Service
import org.ntqqrev.acidify.internal.util.checkRetCode
import org.ntqqrev.acidify.internal.util.pbDecode
import org.ntqqrev.acidify.internal.util.pbEncode

internal object SetOnlineStatus :
    Service<SetOnlineStatus.Req, Unit>("trpc.qq_new_tech.status_svc.StatusService.SetStatus") {
    class Req(
        val status: Int,
        val extStatus: Int,
        val batteryStatus: Int,
        val customFaceId: Int,
        val customWording: String,
        val customFaceType: Int
    )

    override fun build(client: AbstractClient, payload: Req): ByteArray = SetOnlineStatusReq(
        status = payload.status,
        // 0 即不写该字段（ProtoBuf 默认不编码默认值）
        extStatus = payload.extStatus,
        batteryStatus = payload.batteryStatus,
        custom = if (payload.customFaceId != 0 || payload.customWording.isNotEmpty()) {
            SetOnlineStatusReq.Custom(
                faceId = payload.customFaceId,
                wording = payload.customWording,
                faceType = payload.customFaceType,
            )
        } else {
            null
        },
    ).pbEncode()

    override fun parse(client: AbstractClient, payload: ByteArray) {
        // 空响应按成功处理
        if (payload.isEmpty()) return
        val resp = payload.pbDecode<SetOnlineStatusResp>()
        checkRetCode(resp.errCode, resp.errMsg)
    }
}
