// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.sendamessage.SendAMessageSendParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SendAMessageServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun send() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sendAMessageServiceAsync = client.sendAMessage()

        val responseFuture =
            sendAMessageServiceAsync.send(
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

        val response = responseFuture.get()
        response.validate()
    }
}
