// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationCreateVideoAvatarParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGenerateVideoSampleParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGetVideoAvatarParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AiVideoPersonalizationServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun createVideoAvatar() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val aiVideoPersonalizationService = client.aiVideoPersonalization()

        val response =
            aiVideoPersonalizationService.createVideoAvatar(
                AiVideoPersonalizationCreateVideoAvatarParams.builder()
                    .description("description")
                    .gender("gender")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .name("name")
                    .video("Example data")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun generateVideoSample() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val aiVideoPersonalizationService = client.aiVideoPersonalization()

        val response =
            aiVideoPersonalizationService.generateVideoSample(
                AiVideoPersonalizationGenerateVideoSampleParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .text("text")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun getVideoAvatar() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val aiVideoPersonalizationService = client.aiVideoPersonalization()

        val response =
            aiVideoPersonalizationService.getVideoAvatar(
                AiVideoPersonalizationGetVideoAvatarParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        response.validate()
    }
}
