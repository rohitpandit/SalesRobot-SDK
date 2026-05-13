// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinAccountGetAuthUrlParamsTest {

    @Test
    fun create() {
        LinkedinAccountGetAuthUrlParams.builder()
            .billAccount(true)
            .domain("domain")
            .editAccount(true)
            .emailId("emailId")
            .linkedinAccountUuid("linkedinAccountUuid")
            .path("path")
            .timeZone("timeZone")
            .build()
    }

    @Test
    fun body() {
        val params =
            LinkedinAccountGetAuthUrlParams.builder()
                .billAccount(true)
                .domain("domain")
                .editAccount(true)
                .emailId("emailId")
                .linkedinAccountUuid("linkedinAccountUuid")
                .path("path")
                .timeZone("timeZone")
                .build()

        val body = params._body()

        assertThat(body.billAccount()).contains(true)
        assertThat(body.domain()).contains("domain")
        assertThat(body.editAccount()).contains(true)
        assertThat(body.emailId()).contains("emailId")
        assertThat(body.linkedinAccountUuid()).contains("linkedinAccountUuid")
        assertThat(body.path()).contains("path")
        assertThat(body.timeZone()).contains("timeZone")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = LinkedinAccountGetAuthUrlParams.builder().build()

        val body = params._body()
    }
}
