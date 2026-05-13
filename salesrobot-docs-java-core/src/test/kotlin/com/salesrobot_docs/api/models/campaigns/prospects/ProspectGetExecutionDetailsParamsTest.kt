// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns.prospects

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProspectGetExecutionDetailsParamsTest {

    @Test
    fun create() {
        ProspectGetExecutionDetailsParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .prospectUuid("prospectUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            ProspectGetExecutionDetailsParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .prospectUuid("prospectUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("prospectUuid", "prospectUuid")
                    .build()
            )
    }
}
