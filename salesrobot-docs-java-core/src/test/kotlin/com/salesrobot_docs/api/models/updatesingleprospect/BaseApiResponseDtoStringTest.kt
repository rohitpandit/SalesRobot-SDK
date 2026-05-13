// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.updatesingleprospect

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BaseApiResponseDtoStringTest {

    @Test
    fun create() {
        val baseApiResponseDtoString =
            BaseApiResponseDtoString.builder().data("data").message("message").success(true).build()

        assertThat(baseApiResponseDtoString.data()).contains("data")
        assertThat(baseApiResponseDtoString.message()).contains("message")
        assertThat(baseApiResponseDtoString.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val baseApiResponseDtoString =
            BaseApiResponseDtoString.builder().data("data").message("message").success(true).build()

        val roundtrippedBaseApiResponseDtoString =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(baseApiResponseDtoString),
                jacksonTypeRef<BaseApiResponseDtoString>(),
            )

        assertThat(roundtrippedBaseApiResponseDtoString).isEqualTo(baseApiResponseDtoString)
    }
}
