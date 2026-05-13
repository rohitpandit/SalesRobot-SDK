// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.messagetags.MessageTagCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class MessageTagServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val messageTagService = client.messageTags()

        val baseApiResponseDtoString =
            messageTagService.create(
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

        baseApiResponseDtoString.validate()
    }
}
