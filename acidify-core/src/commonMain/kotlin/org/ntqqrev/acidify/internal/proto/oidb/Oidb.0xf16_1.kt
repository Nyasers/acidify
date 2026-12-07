package org.ntqqrev.acidify.internal.proto.oidb

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
internal class SetGroupRemarkReq(
    @ProtoNumber(1) val body: Body = Body(),
) {
    @Serializable
    class Body(
        @ProtoNumber(1) val groupUin: Long = 0L,
        @ProtoNumber(3) val remark: String = "",
    )
}
