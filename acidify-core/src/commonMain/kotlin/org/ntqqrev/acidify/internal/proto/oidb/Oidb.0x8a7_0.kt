package org.ntqqrev.acidify.internal.proto.oidb

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
internal class FetchGroupAtAllRemainReq(
    @ProtoNumber(1) val subCommand: Int = 0,
    @ProtoNumber(2) val limitTypeForUin: Int = 0,
    @ProtoNumber(3) val limitTypeForGroup: Int = 0,
    @ProtoNumber(4) val selfUin: Long = 0L,
    @ProtoNumber(5) val groupUin: Long = 0L,
)

@Serializable
internal class FetchGroupAtAllRemainResp(
    @ProtoNumber(1) val canAtAll: Int = 0,
    @ProtoNumber(2) val remainForUin: Int = 0,
    @ProtoNumber(3) val remainForGroup: Int = 0,
    @ProtoNumber(4) val prompt: String = "",
    @ProtoNumber(5) val promptAlt: String = "",
)
