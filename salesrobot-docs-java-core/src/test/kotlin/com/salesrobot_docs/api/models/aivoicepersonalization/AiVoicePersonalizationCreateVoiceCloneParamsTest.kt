// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivoicepersonalization

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVoicePersonalizationCreateVoiceCloneParamsTest {

    @Test
    fun create() {
        AiVoicePersonalizationCreateVoiceCloneParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .audioData("audioData")
            .description("description")
            .removeBackgroundNoise(true)
            .voiceName("voiceName")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AiVoicePersonalizationCreateVoiceCloneParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .audioData("audioData")
                .description("description")
                .removeBackgroundNoise(true)
                .voiceName("voiceName")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            AiVoicePersonalizationCreateVoiceCloneParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun body() {
        val params =
            AiVoicePersonalizationCreateVoiceCloneParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .audioData("audioData")
                .description("description")
                .removeBackgroundNoise(true)
                .voiceName("voiceName")
                .build()

        val body = params._body()

        assertThat(body.audioData()).contains("audioData")
        assertThat(body.description()).contains("description")
        assertThat(body.removeBackgroundNoise()).contains(true)
        assertThat(body.voiceName()).contains("voiceName")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AiVoicePersonalizationCreateVoiceCloneParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val body = params._body()
    }
}
