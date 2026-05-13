// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivideopersonalization

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVideoPersonalizationGenerateVideoSampleParamsTest {

    @Test
    fun create() {
        AiVideoPersonalizationGenerateVideoSampleParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .text("text")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AiVideoPersonalizationGenerateVideoSampleParams.builder()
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
            AiVideoPersonalizationGenerateVideoSampleParams.builder()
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
            AiVideoPersonalizationGenerateVideoSampleParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .text("text")
                .build()

        val body = params._body()

        assertThat(body.text()).contains("text")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AiVideoPersonalizationGenerateVideoSampleParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val body = params._body()
    }
}
