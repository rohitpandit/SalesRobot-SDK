// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.sendamessage

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SendAMessageSendResponseTest {

    @Test
    fun create() {
        val sendAMessageSendResponse =
            SendAMessageSendResponse.builder()
                .data(
                    SendAMessageSendResponse.Data.builder()
                        .id(0L)
                        .addAttachment(
                            SendAMessageSendResponse.Data.Attachment.builder()
                                .id("id")
                                .duration(0L)
                                .fileName("file_name")
                                .fileSize(0L)
                                .type("type")
                                .unavailable(true)
                                .url("url")
                                .voiceNote(true)
                                .build()
                        )
                        .messageFailed(true)
                        .messageId("messageId")
                        .messageOrdinal(0)
                        .messageSentByMe(true)
                        .messageText("messageText")
                        .sender("sender")
                        .sendingMessage(true)
                        .sentDateTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .sentTime("sentTime")
                        .sentTimeSendzilla(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .subjectText("subjectText")
                        .timeHeader("timeHeader")
                        .uuid("uuid")
                        .videoMessageUrl("videoMessageURL")
                        .voiceMessageUrl("voiceMessageURL")
                        .webHookSent(true)
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(sendAMessageSendResponse.data())
            .contains(
                SendAMessageSendResponse.Data.builder()
                    .id(0L)
                    .addAttachment(
                        SendAMessageSendResponse.Data.Attachment.builder()
                            .id("id")
                            .duration(0L)
                            .fileName("file_name")
                            .fileSize(0L)
                            .type("type")
                            .unavailable(true)
                            .url("url")
                            .voiceNote(true)
                            .build()
                    )
                    .messageFailed(true)
                    .messageId("messageId")
                    .messageOrdinal(0)
                    .messageSentByMe(true)
                    .messageText("messageText")
                    .sender("sender")
                    .sendingMessage(true)
                    .sentDateTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sentTime("sentTime")
                    .sentTimeSendzilla(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .subjectText("subjectText")
                    .timeHeader("timeHeader")
                    .uuid("uuid")
                    .videoMessageUrl("videoMessageURL")
                    .voiceMessageUrl("voiceMessageURL")
                    .webHookSent(true)
                    .build()
            )
        assertThat(sendAMessageSendResponse.message()).contains("message")
        assertThat(sendAMessageSendResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sendAMessageSendResponse =
            SendAMessageSendResponse.builder()
                .data(
                    SendAMessageSendResponse.Data.builder()
                        .id(0L)
                        .addAttachment(
                            SendAMessageSendResponse.Data.Attachment.builder()
                                .id("id")
                                .duration(0L)
                                .fileName("file_name")
                                .fileSize(0L)
                                .type("type")
                                .unavailable(true)
                                .url("url")
                                .voiceNote(true)
                                .build()
                        )
                        .messageFailed(true)
                        .messageId("messageId")
                        .messageOrdinal(0)
                        .messageSentByMe(true)
                        .messageText("messageText")
                        .sender("sender")
                        .sendingMessage(true)
                        .sentDateTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .sentTime("sentTime")
                        .sentTimeSendzilla(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .subjectText("subjectText")
                        .timeHeader("timeHeader")
                        .uuid("uuid")
                        .videoMessageUrl("videoMessageURL")
                        .voiceMessageUrl("voiceMessageURL")
                        .webHookSent(true)
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedSendAMessageSendResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sendAMessageSendResponse),
                jacksonTypeRef<SendAMessageSendResponse>(),
            )

        assertThat(roundtrippedSendAMessageSendResponse).isEqualTo(sendAMessageSendResponse)
    }
}
