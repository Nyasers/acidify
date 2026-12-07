package org.ntqqrev.acidify.internal.service.file

import org.ntqqrev.acidify.internal.AbstractClient
import org.ntqqrev.acidify.internal.proto.oidb.GroupFileInfoQueryBody
import org.ntqqrev.acidify.internal.proto.oidb.GroupFileInfoQueryReq
import org.ntqqrev.acidify.internal.proto.oidb.GroupFileInfoQueryResp
import org.ntqqrev.acidify.internal.service.OidbService
import org.ntqqrev.acidify.internal.util.pbDecode
import org.ntqqrev.acidify.internal.util.pbEncode
import org.ntqqrev.acidify.struct.BotGroupFileEntry

/**
 * 查询单个群文件详情（0x6d8_1 的 fileInfo 分支）。
 *
 * 这个分支未在真机验证过，所以任何解析异常都退化成 `null`，不把异常抛给调用方。
 */
internal object GetGroupFileInfo : OidbService<GetGroupFileInfo.Req, BotGroupFileEntry?>(0x6d8, 1, true) {
    class Req(
        val groupUin: Long,
        val fileId: String
    )

    override fun buildOidb(client: AbstractClient, payload: Req): ByteArray = GroupFileInfoQueryReq(
        fileInfo = GroupFileInfoQueryBody(
            groupUin = payload.groupUin,
            appId = 7,
            busId = 102,
            fileId = payload.fileId,
            field5 = 0xffffff,
        )
    ).pbEncode()

    override fun parseOidb(client: AbstractClient, payload: ByteArray): BotGroupFileEntry? = runCatching {
        val result = payload.pbDecode<GroupFileInfoQueryResp>().result
        if (result.retCode != 0) return@runCatching null
        val fileInfo = result.fileInfo ?: return@runCatching null
        if (fileInfo.fileId.isEmpty()) return@runCatching null
        BotGroupFileEntry(
            fileId = fileInfo.fileId,
            fileName = fileInfo.fileName,
            parentFolderId = fileInfo.parentDirectory,
            fileSize = fileInfo.fileSize,
            expireTime = fileInfo.expireTime,
            modifiedTime = fileInfo.modifiedTime,
            uploaderUin = fileInfo.uploaderUin,
            uploadedTime = fileInfo.uploadedTime,
            downloadedTimes = fileInfo.downloadedTimes
        )
    }.getOrNull()
}
