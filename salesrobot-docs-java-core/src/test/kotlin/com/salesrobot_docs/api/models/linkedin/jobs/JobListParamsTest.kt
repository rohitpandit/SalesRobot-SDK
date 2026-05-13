// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class JobListParamsTest {

    @Test
    fun create() {
        JobListParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .category("category")
            .cursor("cursor")
            .limit(0)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            JobListParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .category("category")
                .cursor("cursor")
                .limit(0)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("category", "category")
                    .put("cursor", "cursor")
                    .put("limit", "0")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params = JobListParams.builder().linkedinAccountUuid("linkedinAccountUuid").build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }
}
