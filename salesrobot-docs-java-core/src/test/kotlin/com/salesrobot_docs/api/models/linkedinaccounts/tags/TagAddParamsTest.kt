// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts.tags

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TagAddParamsTest {

    @Test
    fun create() {
        TagAddParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .nylasAccountUuid("nylasAccountUuid")
            .addTag("string")
            .build()
    }

    @Test
    fun body() {
        val params =
            TagAddParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .nylasAccountUuid("nylasAccountUuid")
                .addTag("string")
                .build()

        val body = params._body()

        assertThat(body.linkedinAccountUuid()).contains("linkedinAccountUuid")
        assertThat(body.nylasAccountUuid()).contains("nylasAccountUuid")
        assertThat(body.tags().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = TagAddParams.builder().build()

        val body = params._body()
    }
}
