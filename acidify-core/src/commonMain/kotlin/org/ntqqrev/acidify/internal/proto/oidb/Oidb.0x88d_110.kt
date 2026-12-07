package org.ntqqrev.acidify.internal.proto.oidb

import kotlinx.serialization.Serializable
import kotlinx.serialization.protobuf.ProtoNumber

@Serializable
internal class FetchStrangerGroupInfoReq(
    @ProtoNumber(1) val random: Int = 0,
    @ProtoNumber(2) val groups: List<Group> = emptyList(),
) {
    @Serializable
    class Group(
        @ProtoNumber(1) val groupUin: Long = 0L,
        // 参考实现填的是一份全零的空壳 GroupInfo，这里用可空字段保证它一定会被写出
        @ProtoNumber(2) val info: Info? = null,
    ) {
        @Serializable
        class Info(
            @ProtoNumber(1) val field1: Int = 0,
            @ProtoNumber(2) val field2: Int = 0,
            @ProtoNumber(3) val field3: Int = 0,
            @ProtoNumber(4) val field4: String = "",
            @ProtoNumber(5) val field5: Int = 0,
        )
    }
}

@Serializable
internal class FetchStrangerGroupInfoResp(
    @ProtoNumber(1) val groups: List<Group> = emptyList(),
    @ProtoNumber(2) val errorInfo: String = "",
) {
    @Serializable
    class Group(
        @ProtoNumber(1) val groupUin: Long = 0L,
        @ProtoNumber(2) val resultCode: Int = 0,
        @ProtoNumber(3) val info: Info = Info(),
    ) {
        @Serializable
        class Info(
            @ProtoNumber(1) val ownerUin: Long = 0L,
            @ProtoNumber(2) val createTime: Long = 0L,
            @ProtoNumber(5) val maxMemberCount: Int = 0,
            @ProtoNumber(6) val memberCount: Int = 0,
            @ProtoNumber(15) val name: String = "",
            @ProtoNumber(16) val memo: String = "",
        )
    }
}
