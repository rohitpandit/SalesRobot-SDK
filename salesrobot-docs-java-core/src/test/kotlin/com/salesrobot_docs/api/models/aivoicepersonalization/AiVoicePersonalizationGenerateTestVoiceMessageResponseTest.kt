// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivoicepersonalization

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVoicePersonalizationGenerateTestVoiceMessageResponseTest {

    @Test
    fun create() {
        val aiVoicePersonalizationGenerateTestVoiceMessageResponse =
            AiVoicePersonalizationGenerateTestVoiceMessageResponse.builder()
                .data(
                    AiVoicePersonalizationGenerateTestVoiceMessageResponse.Data.builder()
                        .message("message")
                        .sampleVoiceMessageUrl("sampleVoiceMessageURL")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(aiVoicePersonalizationGenerateTestVoiceMessageResponse.data())
            .contains(
                AiVoicePersonalizationGenerateTestVoiceMessageResponse.Data.builder()
                    .message("message")
                    .sampleVoiceMessageUrl("sampleVoiceMessageURL")
                    .build()
            )
        assertThat(aiVoicePersonalizationGenerateTestVoiceMessageResponse.message())
            .contains("message")
        assertThat(aiVoicePersonalizationGenerateTestVoiceMessageResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val aiVoicePersonalizationGenerateTestVoiceMessageResponse =
            AiVoicePersonalizationGenerateTestVoiceMessageResponse.builder()
                .data(
                    AiVoicePersonalizationGenerateTestVoiceMessageResponse.Data.builder()
                        .message("message")
                        .sampleVoiceMessageUrl("sampleVoiceMessageURL")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedAiVoicePersonalizationGenerateTestVoiceMessageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    aiVoicePersonalizationGenerateTestVoiceMessageResponse
                ),
                jacksonTypeRef<AiVoicePersonalizationGenerateTestVoiceMessageResponse>(),
            )

        assertThat(roundtrippedAiVoicePersonalizationGenerateTestVoiceMessageResponse)
            .isEqualTo(aiVoicePersonalizationGenerateTestVoiceMessageResponse)
    }
}
