// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivoicepersonalization

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVoicePersonalizationCreateVoiceCloneResponseTest {

    @Test
    fun create() {
        val aiVoicePersonalizationCreateVoiceCloneResponse =
            AiVoicePersonalizationCreateVoiceCloneResponse.builder()
                .data(
                    AiVoicePersonalizationCreateVoiceCloneResponse.Data.builder()
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .lastUpdated(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .requiresVerification(true)
                        .sampleVoiceMessageUrl("sampleVoiceMessageURL")
                        .status("status")
                        .voiceName("voiceName")
                        .voiceUuid("voiceUuid")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(aiVoicePersonalizationCreateVoiceCloneResponse.data())
            .contains(
                AiVoicePersonalizationCreateVoiceCloneResponse.Data.builder()
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .description("description")
                    .lastUpdated(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .requiresVerification(true)
                    .sampleVoiceMessageUrl("sampleVoiceMessageURL")
                    .status("status")
                    .voiceName("voiceName")
                    .voiceUuid("voiceUuid")
                    .build()
            )
        assertThat(aiVoicePersonalizationCreateVoiceCloneResponse.message()).contains("message")
        assertThat(aiVoicePersonalizationCreateVoiceCloneResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val aiVoicePersonalizationCreateVoiceCloneResponse =
            AiVoicePersonalizationCreateVoiceCloneResponse.builder()
                .data(
                    AiVoicePersonalizationCreateVoiceCloneResponse.Data.builder()
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .lastUpdated(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .requiresVerification(true)
                        .sampleVoiceMessageUrl("sampleVoiceMessageURL")
                        .status("status")
                        .voiceName("voiceName")
                        .voiceUuid("voiceUuid")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedAiVoicePersonalizationCreateVoiceCloneResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(aiVoicePersonalizationCreateVoiceCloneResponse),
                jacksonTypeRef<AiVoicePersonalizationCreateVoiceCloneResponse>(),
            )

        assertThat(roundtrippedAiVoicePersonalizationCreateVoiceCloneResponse)
            .isEqualTo(aiVoicePersonalizationCreateVoiceCloneResponse)
    }
}
