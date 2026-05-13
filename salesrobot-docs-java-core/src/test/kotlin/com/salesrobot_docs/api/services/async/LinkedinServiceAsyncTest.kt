// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.linkedin.LinkedinListPostsParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrievePostParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrieveProfileParams
import com.salesrobot_docs.api.models.linkedin.LinkedinSendConnectionRequestParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class LinkedinServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun listPosts() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val linkedinServiceAsync = client.linkedin()

        val responseFuture =
            linkedinServiceAsync.listPosts(
                LinkedinListPostsParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .cursor("cursor")
                    .identifier("identifier")
                    .isCompany(true)
                    .profileUrl("profileUrl")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrievePost() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val linkedinServiceAsync = client.linkedin()

        val responseFuture =
            linkedinServiceAsync.retrievePost(
                LinkedinRetrievePostParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .postUrl("postUrl")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveProfile() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val linkedinServiceAsync = client.linkedin()

        val responseFuture =
            linkedinServiceAsync.retrieveProfile(
                LinkedinRetrieveProfileParams.builder()
                    .identifier("identifier")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendConnectionRequest() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val linkedinServiceAsync = client.linkedin()

        val responseFuture =
            linkedinServiceAsync.sendConnectionRequest(
                LinkedinSendConnectionRequestParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .linkedinProfileUrl("linkedinProfileUrl")
                    .message("message")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
