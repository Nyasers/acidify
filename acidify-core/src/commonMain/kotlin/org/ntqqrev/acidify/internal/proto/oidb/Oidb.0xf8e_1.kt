package org.ntqqrev.acidify.internal.proto.oidb

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
internal class GetGroupTodoReq(
    @ProtoNumber(1) val groupUin: Long = 0L,
)

@Serializable
internal class GetGroupTodoResp(
    @ProtoNumber(1) val info: Info = Info(),
) {
    @Serializable
    class Info(
        @ProtoNumber(1) val groupUin: Long = 0L,
        @ProtoNumber(2) val sequence: Long = 0L,
        @ProtoNumber(4) val creatorUin: Long = 0L,
        @ProtoNumber(5) val creatorNickname: String = "",
        @ProtoNumber(6) val title: String = "",
        @ProtoNumber(7) val jumpUrl: String = "",
        @ProtoNumber(8) val iconUrl: String = "",
        @ProtoNumber(9) val createTime: Long = 0L,
        @ProtoNumber(10) val appName: String = "",
    )
}
