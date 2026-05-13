// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.start.StartCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StartServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val startService = client.start()

        val baseApiResponseDtoString =
            startService.create(
                StartCreateParams.builder()
                    .campaignUuid("campaignUuid")
                    .hasInviteMessage(true)
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        baseApiResponseDtoString.validate()
    }
}
