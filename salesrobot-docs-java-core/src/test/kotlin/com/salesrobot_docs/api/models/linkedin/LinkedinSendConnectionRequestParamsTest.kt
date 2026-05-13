// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinSendConnectionRequestParamsTest {

    @Test
    fun create() {
        LinkedinSendConnectionRequestParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .linkedinProfileUrl("linkedinProfileUrl")
            .message("message")
            .build()
    }

    @Test
    fun body() {
        val params =
            LinkedinSendConnectionRequestParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .linkedinProfileUrl("linkedinProfileUrl")
                .message("message")
                .build()

        val body = params._body()

        assertThat(body.linkedinAccountUuid()).contains("linkedinAccountUuid")
        assertThat(body.linkedinProfileUrl()).contains("linkedinProfileUrl")
        assertThat(body.message()).contains("message")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = LinkedinSendConnectionRequestParams.builder().build()

        val body = params._body()
    }
}
