// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationCreateVideoAvatarParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGenerateVideoSampleParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGetVideoAvatarParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AiVideoPersonalizationServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun createVideoAvatar() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val aiVideoPersonalizationServiceAsync = client.aiVideoPersonalization()

        val responseFuture =
            aiVideoPersonalizationServiceAsync.createVideoAvatar(
                AiVideoPersonalizationCreateVideoAvatarParams.builder()
                    .description("description")
                    .gender("gender")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .name("name")
                    .video("Example data")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun generateVideoSample() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val aiVideoPersonalizationServiceAsync = client.aiVideoPersonalization()

        val responseFuture =
            aiVideoPersonalizationServiceAsync.generateVideoSample(
                AiVideoPersonalizationGenerateVideoSampleParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .text("text")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun getVideoAvatar() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val aiVideoPersonalizationServiceAsync = client.aiVideoPersonalization()

        val responseFuture =
            aiVideoPersonalizationServiceAsync.getVideoAvatar(
                AiVideoPersonalizationGetVideoAvatarParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
