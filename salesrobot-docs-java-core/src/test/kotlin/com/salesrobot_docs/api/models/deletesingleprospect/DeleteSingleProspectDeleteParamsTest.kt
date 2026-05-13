// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.deletesingleprospect

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeleteSingleProspectDeleteParamsTest {

    @Test
    fun create() {
        DeleteSingleProspectDeleteParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .prospectUuid("prospectUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            DeleteSingleProspectDeleteParams.builder()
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
