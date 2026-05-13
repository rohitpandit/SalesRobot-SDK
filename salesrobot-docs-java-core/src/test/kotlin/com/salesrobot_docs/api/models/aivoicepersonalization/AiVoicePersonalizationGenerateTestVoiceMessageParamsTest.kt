// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivoicepersonalization

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVoicePersonalizationGenerateTestVoiceMessageParamsTest {

    @Test
    fun create() {
        AiVoicePersonalizationGenerateTestVoiceMessageParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .text("text")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AiVoicePersonalizationGenerateTestVoiceMessageParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .text("text")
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
            AiVoicePersonalizationGenerateTestVoiceMessageParams.builder()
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
            AiVoicePersonalizationGenerateTestVoiceMessageParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .text("text")
                .build()

        val body = params._body()

        assertThat(body.text()).contains("text")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AiVoicePersonalizationGenerateTestVoiceMessageParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val body = params._body()
    }
}
