// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.syncedmessages

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PageableTest {

    @Test
    fun create() {
        val pageable = Pageable.builder().page(0).size(1).addSort("string").build()

        assertThat(pageable.page()).contains(0)
        assertThat(pageable.size()).contains(1)
        assertThat(pageable.sort().getOrNull()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pageable = Pageable.builder().page(0).size(1).addSort("string").build()

        val roundtrippedPageable =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pageable),
                jacksonTypeRef<Pageable>(),
            )

        assertThat(roundtrippedPageable).isEqualTo(pageable)
    }
}
