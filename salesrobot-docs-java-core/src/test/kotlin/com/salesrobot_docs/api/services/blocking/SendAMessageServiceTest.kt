// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.sendamessage.SendAMessageSendParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SendAMessageServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun send() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val sendAMessageService = client.sendAMessage()

        val response =
            sendAMessageService.send(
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
            )

        response.validate()
    }
}
