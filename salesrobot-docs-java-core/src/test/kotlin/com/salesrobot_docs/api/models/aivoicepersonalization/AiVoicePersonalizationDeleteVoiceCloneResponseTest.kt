// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivoicepersonalization

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVoicePersonalizationDeleteVoiceCloneResponseTest {

    @Test
    fun create() {
        val aiVoicePersonalizationDeleteVoiceCloneResponse =
            AiVoicePersonalizationDeleteVoiceCloneResponse.builder()
                .data(
                    AiVoicePersonalizationDeleteVoiceCloneResponse.Data.builder()
                        .message("message")
                        .success(true)
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(aiVoicePersonalizationDeleteVoiceCloneResponse.data())
            .contains(
                AiVoicePersonalizationDeleteVoiceCloneResponse.Data.builder()
                    .message("message")
                    .success(true)
                    .build()
            )
        assertThat(aiVoicePersonalizationDeleteVoiceCloneResponse.message()).contains("message")
        assertThat(aiVoicePersonalizationDeleteVoiceCloneResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val aiVoicePersonalizationDeleteVoiceCloneResponse =
            AiVoicePersonalizationDeleteVoiceCloneResponse.builder()
                .data(
                    AiVoicePersonalizationDeleteVoiceCloneResponse.Data.builder()
                        .message("message")
                        .success(true)
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedAiVoicePersonalizationDeleteVoiceCloneResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(aiVoicePersonalizationDeleteVoiceCloneResponse),
                jacksonTypeRef<AiVoicePersonalizationDeleteVoiceCloneResponse>(),
            )

        assertThat(roundtrippedAiVoicePersonalizationDeleteVoiceCloneResponse)
            .isEqualTo(aiVoicePersonalizationDeleteVoiceCloneResponse)
    }
}
