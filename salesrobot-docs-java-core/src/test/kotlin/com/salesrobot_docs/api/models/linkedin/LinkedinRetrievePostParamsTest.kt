// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinRetrievePostParamsTest {

    @Test
    fun create() {
        LinkedinRetrievePostParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .postUrl("postUrl")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            LinkedinRetrievePostParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .postUrl("postUrl")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("postUrl", "postUrl")
                    .build()
            )
    }
}
