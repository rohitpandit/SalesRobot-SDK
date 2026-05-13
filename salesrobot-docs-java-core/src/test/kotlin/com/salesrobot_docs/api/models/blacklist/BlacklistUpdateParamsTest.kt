// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.blacklist

import com.salesrobot_docs.api.core.http.QueryParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BlacklistUpdateParamsTest {

    @Test
    fun create() {
        BlacklistUpdateParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .addCompanyName("string")
            .addEmail("string")
            .addProfileUrl("string")
            .addRemovedEmail("string")
            .tag("tag")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            BlacklistUpdateParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .addCompanyName("string")
                .addEmail("string")
                .addProfileUrl("string")
                .addRemovedEmail("string")
                .tag("tag")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            BlacklistUpdateParams.builder().linkedinAccountUuid("linkedinAccountUuid").build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun body() {
        val params =
            BlacklistUpdateParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .addCompanyName("string")
                .addEmail("string")
                .addProfileUrl("string")
                .addRemovedEmail("string")
                .tag("tag")
                .build()

        val body = params._body()

        assertThat(body.companyNames().getOrNull()).containsExactly("string")
        assertThat(body.emails().getOrNull()).containsExactly("string")
        assertThat(body.profileUrls().getOrNull()).containsExactly("string")
        assertThat(body.removedEmails().getOrNull()).containsExactly("string")
        assertThat(body.tag()).contains("tag")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BlacklistUpdateParams.builder().linkedinAccountUuid("linkedinAccountUuid").build()

        val body = params._body()
    }
}
