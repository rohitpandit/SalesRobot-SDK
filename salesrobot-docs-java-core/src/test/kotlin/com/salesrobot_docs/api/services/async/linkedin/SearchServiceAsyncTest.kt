// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.linkedin

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.linkedin.search.SearchGetParametersParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SearchServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun getParameters() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val searchServiceAsync = client.linkedin().search()

        val responseFuture =
            searchServiceAsync.getParameters(
                SearchGetParametersParams.builder()
                    .keywords("keywords")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .type("type")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
