// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.search

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SearchGetParametersParamsTest {

    @Test
    fun create() {
        SearchGetParametersParams.builder()
            .keywords("keywords")
            .linkedinAccountUuid("linkedinAccountUuid")
            .type("type")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SearchGetParametersParams.builder()
                .keywords("keywords")
                .linkedinAccountUuid("linkedinAccountUuid")
                .type("type")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("keywords", "keywords")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("type", "type")
                    .build()
            )
    }
}
