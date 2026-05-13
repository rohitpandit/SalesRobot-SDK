// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinAccountCheckEmailResponseTest {

    @Test
    fun create() {
        val linkedinAccountCheckEmailResponse =
            LinkedinAccountCheckEmailResponse.builder()
                .data(
                    LinkedinAccountCheckEmailResponse.Data.builder()
                        .accountUuid("accountUuid")
                        .error("error")
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(linkedinAccountCheckEmailResponse.data())
            .contains(
                LinkedinAccountCheckEmailResponse.Data.builder()
                    .accountUuid("accountUuid")
                    .error("error")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )
        assertThat(linkedinAccountCheckEmailResponse.message()).contains("message")
        assertThat(linkedinAccountCheckEmailResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val linkedinAccountCheckEmailResponse =
            LinkedinAccountCheckEmailResponse.builder()
                .data(
                    LinkedinAccountCheckEmailResponse.Data.builder()
                        .accountUuid("accountUuid")
                        .error("error")
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedLinkedinAccountCheckEmailResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(linkedinAccountCheckEmailResponse),
                jacksonTypeRef<LinkedinAccountCheckEmailResponse>(),
            )

        assertThat(roundtrippedLinkedinAccountCheckEmailResponse)
            .isEqualTo(linkedinAccountCheckEmailResponse)
    }
}
