// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinListPostsParamsTest {

    @Test
    fun create() {
        LinkedinListPostsParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .cursor("cursor")
            .identifier("identifier")
            .isCompany(true)
            .profileUrl("profileUrl")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            LinkedinListPostsParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .cursor("cursor")
                .identifier("identifier")
                .isCompany(true)
                .profileUrl("profileUrl")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("cursor", "cursor")
                    .put("identifier", "identifier")
                    .put("isCompany", "true")
                    .put("profileUrl", "profileUrl")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            LinkedinListPostsParams.builder().linkedinAccountUuid("linkedinAccountUuid").build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }
}
