// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.linkedinaccounts

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.linkedinaccounts.tags.TagAddParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TagServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun add() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val tagServiceAsync = client.linkedinAccounts().tags()

        val responseFuture =
            tagServiceAsync.add(
                TagAddParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .nylasAccountUuid("nylasAccountUuid")
                    .addTag("string")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
