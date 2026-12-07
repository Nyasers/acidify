package org.ntqqrev.acidify.internal.proto.system

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
internal class SetOnlineStatusReq(
    @ProtoNumber(1) val status: Int = 0,
    @ProtoNumber(2) val extStatus: Int = 0,
    @ProtoNumber(3) val batteryStatus: Int = 0,
    @ProtoNumber(4) val custom: Custom? = null,
) {
    @Serializable
    class Custom(
        @ProtoNumber(1) val faceId: Int = 0,
        @ProtoNumber(2) val wording: String = "",
        @ProtoNumber(3) val faceType: Int = 0,
    )
}

@Serializable
internal class SetOnlineStatusResp(
    @ProtoNumber(1) val errCode: Int = 0,
    @ProtoNumber(2) val errMsg: String = "",
)
