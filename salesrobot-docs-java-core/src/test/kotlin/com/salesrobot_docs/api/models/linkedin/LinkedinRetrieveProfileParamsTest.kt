// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinRetrieveProfileParamsTest {

    @Test
    fun create() {
        LinkedinRetrieveProfileParams.builder()
            .identifier("identifier")
            .linkedinAccountUuid("linkedinAccountUuid")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            LinkedinRetrieveProfileParams.builder()
                .identifier("identifier")
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("identifier")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun queryParams() {
        val params =
            LinkedinRetrieveProfileParams.builder()
                .identifier("identifier")
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }
}
