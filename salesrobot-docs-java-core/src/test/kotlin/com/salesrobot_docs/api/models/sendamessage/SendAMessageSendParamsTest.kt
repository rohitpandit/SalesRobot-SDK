// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.sendamessage

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SendAMessageSendParamsTest {

    @Test
    fun create() {
        SendAMessageSendParams.builder()
            .attachmentFileName("attachmentFileName")
            .attachmentUrl("attachmentUrl")
            .linkedinAccountUuid("linkedinAccountUuid")
            .messageToSend("messageToSend")
            .prospectUuid("prospectUuid")
            .sentTimeSendzilla("sentTimeSendzilla")
            .threadId("threadId")
            .unipileChatId("unipileChatId")
            .unipileSalesNavChatId("unipileSalesNavChatId")
            .build()
    }

    @Test
    fun body() {
        val params =
            SendAMessageSendParams.builder()
                .attachmentFileName("attachmentFileName")
                .attachmentUrl("attachmentUrl")
                .linkedinAccountUuid("linkedinAccountUuid")
                .messageToSend("messageToSend")
                .prospectUuid("prospectUuid")
                .sentTimeSendzilla("sentTimeSendzilla")
                .threadId("threadId")
                .unipileChatId("unipileChatId")
                .unipileSalesNavChatId("unipileSalesNavChatId")
                .build()

        val body = params._body()

        assertThat(body.attachmentFileName()).contains("attachmentFileName")
        assertThat(body.attachmentUrl()).contains("attachmentUrl")
        assertThat(body.linkedinAccountUuid()).contains("linkedinAccountUuid")
        assertThat(body.messageToSend()).contains("messageToSend")
        assertThat(body.prospectUuid()).contains("prospectUuid")
        assertThat(body.sentTimeSendzilla()).contains("sentTimeSendzilla")
        assertThat(body.threadId()).contains("threadId")
        assertThat(body.unipileChatId()).contains("unipileChatId")
        assertThat(body.unipileSalesNavChatId()).contains("unipileSalesNavChatId")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = SendAMessageSendParams.builder().build()

        val body = params._body()
    }
}
