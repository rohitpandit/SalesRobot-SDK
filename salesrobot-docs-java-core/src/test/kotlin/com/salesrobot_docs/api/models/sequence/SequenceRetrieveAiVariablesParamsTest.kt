// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.sequence

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SequenceRetrieveAiVariablesParamsTest {

    @Test
    fun create() {
        SequenceRetrieveAiVariablesParams.builder()
            .aiVariableType("aiVariableType")
            .linkedinAccountUuid("linkedinAccountUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SequenceRetrieveAiVariablesParams.builder()
                .aiVariableType("aiVariableType")
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("aiVariableType", "aiVariableType")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .build()
            )
    }
}
