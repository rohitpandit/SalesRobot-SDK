// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.linkedin.LinkedinListPostsParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrievePostParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrieveProfileParams
import com.salesrobot_docs.api.models.linkedin.LinkedinSendConnectionRequestParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class LinkedinServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun listPosts() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val linkedinService = client.linkedin()

        val response =
            linkedinService.listPosts(
                LinkedinListPostsParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .cursor("cursor")
                    .identifier("identifier")
                    .isCompany(true)
                    .profileUrl("profileUrl")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrievePost() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val linkedinService = client.linkedin()

        val response =
            linkedinService.retrievePost(
                LinkedinRetrievePostParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .postUrl("postUrl")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveProfile() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val linkedinService = client.linkedin()

        val response =
            linkedinService.retrieveProfile(
                LinkedinRetrieveProfileParams.builder()
                    .identifier("identifier")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun sendConnectionRequest() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val linkedinService = client.linkedin()

        val response =
            linkedinService.sendConnectionRequest(
                LinkedinSendConnectionRequestParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .linkedinProfileUrl("linkedinProfileUrl")
                    .message("message")
                    .build()
            )

        response.validate()
    }
}
