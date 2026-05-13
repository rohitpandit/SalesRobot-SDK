// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AiVoicePersonalizationServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun createVoiceClone() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val aiVoicePersonalizationService = client.aiVoicePersonalization()

        val response =
            aiVoicePersonalizationService.createVoiceClone(
                AiVoicePersonalizationCreateVoiceCloneParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .audioData("audioData")
                    .description("description")
                    .removeBackgroundNoise(true)
                    .voiceName("voiceName")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteVoiceClone() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val aiVoicePersonalizationService = client.aiVoicePersonalization()

        val response =
            aiVoicePersonalizationService.deleteVoiceClone(
                AiVoicePersonalizationDeleteVoiceCloneParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun generateTestVoiceMessage() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val aiVoicePersonalizationService = client.aiVoicePersonalization()

        val response =
            aiVoicePersonalizationService.generateTestVoiceMessage(
                AiVoicePersonalizationGenerateTestVoiceMessageParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .text("text")
                    .build()
            )

        response.validate()
    }
}
