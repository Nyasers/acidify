package org.ntqqrev.acidify.internal.proto.oidb

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
internal class TransferGroupReq(
    @ProtoNumber(1) val groupUin: Long = 0L,
    @ProtoNumber(2) val oldOwnerUin: Long = 0L,
    @ProtoNumber(3) val newOwnerUin: Long = 0L,
)

@Serializable
internal class TransferGroupResp(
    @ProtoNumber(4) val resultCode: Int = 0,
    @ProtoNumber(5) val message: String = "",
)
