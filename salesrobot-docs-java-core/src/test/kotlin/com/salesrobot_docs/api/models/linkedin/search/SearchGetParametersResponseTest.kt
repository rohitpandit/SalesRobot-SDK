// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.search

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SearchGetParametersResponseTest {

    @Test
    fun create() {
        val searchGetParametersResponse =
            SearchGetParametersResponse.builder()
                .addData(SearchGetParametersResponse.Data.builder().id("id").title("title").build())
                .message("message")
                .success(true)
                .build()

        assertThat(searchGetParametersResponse.data().getOrNull())
            .containsExactly(
                SearchGetParametersResponse.Data.builder().id("id").title("title").build()
            )
        assertThat(searchGetParametersResponse.message()).contains("message")
        assertThat(searchGetParametersResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val searchGetParametersResponse =
            SearchGetParametersResponse.builder()
                .addData(SearchGetParametersResponse.Data.builder().id("id").title("title").build())
                .message("message")
                .success(true)
                .build()

        val roundtrippedSearchGetParametersResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(searchGetParametersResponse),
                jacksonTypeRef<SearchGetParametersResponse>(),
            )

        assertThat(roundtrippedSearchGetParametersResponse).isEqualTo(searchGetParametersResponse)
    }
}
