package org.ntqqrev.acidify.internal.proto.oidb

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
internal class GroupClockInReq(
    @ProtoNumber(2) val body: Body = Body(),
) {
    @Serializable
    class Body(
        @ProtoNumber(1) val selfUin: String = "",
        @ProtoNumber(2) val groupUin: String = "",
        @ProtoNumber(3) val clientVersion: String = "",
    )
}

@Serializable
internal class GroupClockInResp(
    @ProtoNumber(2) val body: Body = Body(),
) {
    @Serializable
    class Body(
        @ProtoNumber(1) val ret: Ret = Ret(),
        @ProtoNumber(2) val info: Info = Info(),
    ) {
        @Serializable
        class Ret(
            @ProtoNumber(1) val retCode: Int = 0,
            @ProtoNumber(2) val msg: String = "",
        )

        @Serializable
        class Info(
            @ProtoNumber(1) val title: String = "",
            @ProtoNumber(2) val keepDayText: String = "",
            @ProtoNumber(3) val words: List<String> = emptyList(),
            @ProtoNumber(4) val detailUrl: String = "",
        )
    }
}
