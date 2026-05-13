// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivideopersonalization

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVideoPersonalizationCreateVideoAvatarResponseTest {

    @Test
    fun create() {
        val aiVideoPersonalizationCreateVideoAvatarResponse =
            AiVideoPersonalizationCreateVideoAvatarResponse.builder()
                .data(
                    AiVideoPersonalizationCreateVideoAvatarResponse.Data.builder()
                        .videoAvatarStatus(
                            AiVideoPersonalizationCreateVideoAvatarResponse.Data.VideoAvatarStatus
                                .INITIALIZED
                        )
                        .videoAvatarUuid("videoAvatarUuid")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(aiVideoPersonalizationCreateVideoAvatarResponse.data())
            .contains(
                AiVideoPersonalizationCreateVideoAvatarResponse.Data.builder()
                    .videoAvatarStatus(
                        AiVideoPersonalizationCreateVideoAvatarResponse.Data.VideoAvatarStatus
                            .INITIALIZED
                    )
                    .videoAvatarUuid("videoAvatarUuid")
                    .build()
            )
        assertThat(aiVideoPersonalizationCreateVideoAvatarResponse.message()).contains("message")
        assertThat(aiVideoPersonalizationCreateVideoAvatarResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val aiVideoPersonalizationCreateVideoAvatarResponse =
            AiVideoPersonalizationCreateVideoAvatarResponse.builder()
                .data(
                    AiVideoPersonalizationCreateVideoAvatarResponse.Data.builder()
                        .videoAvatarStatus(
                            AiVideoPersonalizationCreateVideoAvatarResponse.Data.VideoAvatarStatus
                                .INITIALIZED
                        )
                        .videoAvatarUuid("videoAvatarUuid")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedAiVideoPersonalizationCreateVideoAvatarResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(aiVideoPersonalizationCreateVideoAvatarResponse),
                jacksonTypeRef<AiVideoPersonalizationCreateVideoAvatarResponse>(),
            )

        assertThat(roundtrippedAiVideoPersonalizationCreateVideoAvatarResponse)
            .isEqualTo(aiVideoPersonalizationCreateVideoAvatarResponse)
    }
}
