package org.ntqqrev.acidify.internal.proto.oidb

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
internal class GroupTodoReq(
    @ProtoNumber(1) val groupUin: Long = 0L,
    @ProtoNumber(2) val sequence: Long = 0L,
)
