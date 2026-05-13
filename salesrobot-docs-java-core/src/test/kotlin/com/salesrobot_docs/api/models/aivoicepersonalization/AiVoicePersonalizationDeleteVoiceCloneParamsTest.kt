// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivoicepersonalization

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVoicePersonalizationDeleteVoiceCloneParamsTest {

    @Test
    fun create() {
        AiVoicePersonalizationDeleteVoiceCloneParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AiVoicePersonalizationDeleteVoiceCloneParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }
}
