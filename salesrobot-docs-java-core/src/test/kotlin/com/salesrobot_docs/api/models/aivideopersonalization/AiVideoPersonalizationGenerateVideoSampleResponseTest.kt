// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivideopersonalization

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVideoPersonalizationGenerateVideoSampleResponseTest {

    @Test
    fun create() {
        val aiVideoPersonalizationGenerateVideoSampleResponse =
            AiVideoPersonalizationGenerateVideoSampleResponse.builder()
                .data(
                    AiVideoPersonalizationGenerateVideoSampleResponse.Data.builder()
                        .status(
                            AiVideoPersonalizationGenerateVideoSampleResponse.Data.Status
                                .INITIALIZED
                        )
                        .videoId("videoId")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(aiVideoPersonalizationGenerateVideoSampleResponse.data())
            .contains(
                AiVideoPersonalizationGenerateVideoSampleResponse.Data.builder()
                    .status(
                        AiVideoPersonalizationGenerateVideoSampleResponse.Data.Status.INITIALIZED
                    )
                    .videoId("videoId")
                    .build()
            )
        assertThat(aiVideoPersonalizationGenerateVideoSampleResponse.message()).contains("message")
        assertThat(aiVideoPersonalizationGenerateVideoSampleResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val aiVideoPersonalizationGenerateVideoSampleResponse =
            AiVideoPersonalizationGenerateVideoSampleResponse.builder()
                .data(
                    AiVideoPersonalizationGenerateVideoSampleResponse.Data.builder()
                        .status(
                            AiVideoPersonalizationGenerateVideoSampleResponse.Data.Status
                                .INITIALIZED
                        )
                        .videoId("videoId")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedAiVideoPersonalizationGenerateVideoSampleResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(aiVideoPersonalizationGenerateVideoSampleResponse),
                jacksonTypeRef<AiVideoPersonalizationGenerateVideoSampleResponse>(),
            )

        assertThat(roundtrippedAiVideoPersonalizationGenerateVideoSampleResponse)
            .isEqualTo(aiVideoPersonalizationGenerateVideoSampleResponse)
    }
}
