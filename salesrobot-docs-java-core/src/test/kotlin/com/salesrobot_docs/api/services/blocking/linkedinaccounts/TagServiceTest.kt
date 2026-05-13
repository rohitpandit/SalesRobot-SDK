// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.linkedinaccounts

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.linkedinaccounts.tags.TagAddParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class TagServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun add() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val tagService = client.linkedinAccounts().tags()

        val response =
            tagService.add(
                TagAddParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .nylasAccountUuid("nylasAccountUuid")
                    .addTag("string")
                    .build()
            )

        response.validate()
    }
}
