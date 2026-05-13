// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.start

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class StartCreateParamsTest {

    @Test
    fun create() {
        StartCreateParams.builder()
            .campaignUuid("campaignUuid")
            .hasInviteMessage(true)
            .linkedinAccountUuid("linkedinAccountUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            StartCreateParams.builder()
                .campaignUuid("campaignUuid")
                .hasInviteMessage(true)
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("campaignUuid", "campaignUuid")
                    .put("hasInviteMessage", "true")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .build()
            )
    }
}
