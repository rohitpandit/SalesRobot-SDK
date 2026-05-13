// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.sequence

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SequenceCreateAiVariableParamsTest {

    @Test
    fun create() {
        SequenceCreateAiVariableParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .makePublic(true)
            .name("name")
            .text("text")
            .updateAiVariableId(0L)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            SequenceCreateAiVariableParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .makePublic(true)
                .name("name")
                .text("text")
                .updateAiVariableId(0L)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            SequenceCreateAiVariableParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun body() {
        val params =
            SequenceCreateAiVariableParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .makePublic(true)
                .name("name")
                .text("text")
                .updateAiVariableId(0L)
                .build()

        val body = params._body()

        assertThat(body.makePublic()).contains(true)
        assertThat(body.name()).contains("name")
        assertThat(body.text()).contains("text")
        assertThat(body.updateAiVariableId()).contains(0L)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SequenceCreateAiVariableParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val body = params._body()
    }
}
