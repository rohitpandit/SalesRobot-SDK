// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.linkedin

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.linkedin.search.SearchGetParametersParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SearchServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun getParameters() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val searchService = client.linkedin().search()

        val response =
            searchService.getParameters(
                SearchGetParametersParams.builder()
                    .keywords("keywords")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .type("type")
                    .build()
            )

        response.validate()
    }
}
