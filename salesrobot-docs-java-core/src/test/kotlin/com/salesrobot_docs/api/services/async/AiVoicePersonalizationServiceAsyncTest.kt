// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AiVoicePersonalizationServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun createVoiceClone() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val aiVoicePersonalizationServiceAsync = client.aiVoicePersonalization()

        val responseFuture =
            aiVoicePersonalizationServiceAsync.createVoiceClone(
                AiVoicePersonalizationCreateVoiceCloneParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .audioData("audioData")
                    .description("description")
                    .removeBackgroundNoise(true)
                    .voiceName("voiceName")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteVoiceClone() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val aiVoicePersonalizationServiceAsync = client.aiVoicePersonalization()

        val responseFuture =
            aiVoicePersonalizationServiceAsync.deleteVoiceClone(
                AiVoicePersonalizationDeleteVoiceCloneParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun generateTestVoiceMessage() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val aiVoicePersonalizationServiceAsync = client.aiVoicePersonalization()

        val responseFuture =
            aiVoicePersonalizationServiceAsync.generateTestVoiceMessage(
                AiVoicePersonalizationGenerateTestVoiceMessageParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .text("text")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
