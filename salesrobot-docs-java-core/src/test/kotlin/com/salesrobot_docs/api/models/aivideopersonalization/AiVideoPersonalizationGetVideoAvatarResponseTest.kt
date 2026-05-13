// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivideopersonalization

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVideoPersonalizationGetVideoAvatarResponseTest {

    @Test
    fun create() {
        val aiVideoPersonalizationGetVideoAvatarResponse =
            AiVideoPersonalizationGetVideoAvatarResponse.builder()
                .data(
                    AiVideoPersonalizationGetVideoAvatarResponse.Data.builder()
                        .avatarId("avatarId")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .name("name")
                        .sampleVideoMessageUrl("sampleVideoMessageURL")
                        .sampleVideoResultStatus(
                            AiVideoPersonalizationGetVideoAvatarResponse.Data
                                .SampleVideoResultStatus
                                .INITIALIZED
                        )
                        .status("status")
                        .uuid("uuid")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(aiVideoPersonalizationGetVideoAvatarResponse.data())
            .contains(
                AiVideoPersonalizationGetVideoAvatarResponse.Data.builder()
                    .avatarId("avatarId")
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .description("description")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .name("name")
                    .sampleVideoMessageUrl("sampleVideoMessageURL")
                    .sampleVideoResultStatus(
                        AiVideoPersonalizationGetVideoAvatarResponse.Data.SampleVideoResultStatus
                            .INITIALIZED
                    )
                    .status("status")
                    .uuid("uuid")
                    .build()
            )
        assertThat(aiVideoPersonalizationGetVideoAvatarResponse.message()).contains("message")
        assertThat(aiVideoPersonalizationGetVideoAvatarResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val aiVideoPersonalizationGetVideoAvatarResponse =
            AiVideoPersonalizationGetVideoAvatarResponse.builder()
                .data(
                    AiVideoPersonalizationGetVideoAvatarResponse.Data.builder()
                        .avatarId("avatarId")
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .description("description")
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .name("name")
                        .sampleVideoMessageUrl("sampleVideoMessageURL")
                        .sampleVideoResultStatus(
                            AiVideoPersonalizationGetVideoAvatarResponse.Data
                                .SampleVideoResultStatus
                                .INITIALIZED
                        )
                        .status("status")
                        .uuid("uuid")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedAiVideoPersonalizationGetVideoAvatarResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(aiVideoPersonalizationGetVideoAvatarResponse),
                jacksonTypeRef<AiVideoPersonalizationGetVideoAvatarResponse>(),
            )

        assertThat(roundtrippedAiVideoPersonalizationGetVideoAvatarResponse)
            .isEqualTo(aiVideoPersonalizationGetVideoAvatarResponse)
    }
}
