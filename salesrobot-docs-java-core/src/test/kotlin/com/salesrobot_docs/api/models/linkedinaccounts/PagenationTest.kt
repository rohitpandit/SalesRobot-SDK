// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PagenationTest {

    @Test
    fun create() {
        val pagenation =
            Pagenation.builder()
                .currentPage(0)
                .data(
                    Pagenation.Data.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .errorMessage("errorMessage")
                .size(0)
                .success(true)
                .totalElements(0)
                .totalPages(0)
                .build()

        assertThat(pagenation.currentPage()).contains(0)
        assertThat(pagenation.data())
            .contains(
                Pagenation.Data.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(pagenation.errorMessage()).contains("errorMessage")
        assertThat(pagenation.size()).contains(0)
        assertThat(pagenation.success()).contains(true)
        assertThat(pagenation.totalElements()).contains(0)
        assertThat(pagenation.totalPages()).contains(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pagenation =
            Pagenation.builder()
                .currentPage(0)
                .data(
                    Pagenation.Data.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .errorMessage("errorMessage")
                .size(0)
                .success(true)
                .totalElements(0)
                .totalPages(0)
                .build()

        val roundtrippedPagenation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pagenation),
                jacksonTypeRef<Pagenation>(),
            )

        assertThat(roundtrippedPagenation).isEqualTo(pagenation)
    }
}
