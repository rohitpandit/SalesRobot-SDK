// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.messagetags.MessageTagCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MessageTagServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val messageTagServiceAsync = client.messageTags()

        val baseApiResponseDtoStringFuture =
            messageTagServiceAsync.create(
                MessageTagCreateParams.builder()
                    .queryLinkedinAccountUuid("linkedinAccountUuid")
                    .inboxType("inboxType")
                    .bodyLinkedinAccountUuid("linkedinAccountUuid")
                    .linkedinProspectUuid("linkedinProspectUuid")
                    .nylasAccountUuid("nylasAccountUuid")
                    .smartleadAccountId("smartleadAccountId")
                    .addTag("string")
                    .threadId("threadId")
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
