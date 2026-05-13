// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.start.StartCreateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class StartServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val startServiceAsync = client.start()

        val baseApiResponseDtoStringFuture =
            startServiceAsync.create(
                StartCreateParams.builder()
                    .campaignUuid("campaignUuid")
                    .hasInviteMessage(true)
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
