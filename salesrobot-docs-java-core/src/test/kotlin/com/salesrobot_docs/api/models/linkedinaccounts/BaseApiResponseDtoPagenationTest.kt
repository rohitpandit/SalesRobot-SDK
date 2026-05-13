// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BaseApiResponseDtoPagenationTest {

    @Test
    fun create() {
        val baseApiResponseDtoPagenation =
            BaseApiResponseDtoPagenation.builder()
                .data(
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
                )
                .message("message")
                .success(true)
                .build()

        assertThat(baseApiResponseDtoPagenation.data())
            .contains(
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
            )
        assertThat(baseApiResponseDtoPagenation.message()).contains("message")
        assertThat(baseApiResponseDtoPagenation.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val baseApiResponseDtoPagenation =
            BaseApiResponseDtoPagenation.builder()
                .data(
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
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedBaseApiResponseDtoPagenation =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(baseApiResponseDtoPagenation),
                jacksonTypeRef<BaseApiResponseDtoPagenation>(),
            )

        assertThat(roundtrippedBaseApiResponseDtoPagenation).isEqualTo(baseApiResponseDtoPagenation)
    }
}
