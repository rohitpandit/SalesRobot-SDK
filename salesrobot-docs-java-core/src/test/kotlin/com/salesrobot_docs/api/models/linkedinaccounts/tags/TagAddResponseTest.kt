// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts.tags

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TagAddResponseTest {

    @Test
    fun create() {
        val tagAddResponse =
            TagAddResponse.builder().addData("string").message("message").success(true).build()

        assertThat(tagAddResponse.data().getOrNull()).containsExactly("string")
        assertThat(tagAddResponse.message()).contains("message")
        assertThat(tagAddResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val tagAddResponse =
            TagAddResponse.builder().addData("string").message("message").success(true).build()

        val roundtrippedTagAddResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(tagAddResponse),
                jacksonTypeRef<TagAddResponse>(),
            )

        assertThat(roundtrippedTagAddResponse).isEqualTo(tagAddResponse)
    }
}
