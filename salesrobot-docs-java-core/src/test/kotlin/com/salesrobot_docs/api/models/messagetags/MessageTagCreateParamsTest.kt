// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.messagetags

import com.salesrobot_docs.api.core.http.QueryParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MessageTagCreateParamsTest {

    @Test
    fun create() {
        MessageTagCreateParams.builder()
            .queryLinkedinAccountUuid("linkedinAccountUuid")
            .inboxType("inboxType")
            .bodyLinkedinAccountUuid("linkedinAccountUuid")
            .linkedinProspectUuid("linkedinProspectUuid")
            .nylasAccountUuid("nylasAccountUuid")
            .smartleadAccountId("smartleadAccountId")
            .addTag("string")
            .threadId("threadId")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            MessageTagCreateParams.builder()
                .queryLinkedinAccountUuid("linkedinAccountUuid")
                .inboxType("inboxType")
                .bodyLinkedinAccountUuid("linkedinAccountUuid")
                .linkedinProspectUuid("linkedinProspectUuid")
                .nylasAccountUuid("nylasAccountUuid")
                .smartleadAccountId("smartleadAccountId")
                .addTag("string")
                .threadId("threadId")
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
            MessageTagCreateParams.builder().queryLinkedinAccountUuid("linkedinAccountUuid").build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun body() {
        val params =
            MessageTagCreateParams.builder()
                .queryLinkedinAccountUuid("linkedinAccountUuid")
                .inboxType("inboxType")
                .bodyLinkedinAccountUuid("linkedinAccountUuid")
                .linkedinProspectUuid("linkedinProspectUuid")
                .nylasAccountUuid("nylasAccountUuid")
                .smartleadAccountId("smartleadAccountId")
                .addTag("string")
                .threadId("threadId")
                .build()

        val body = params._body()

        assertThat(body.inboxType()).contains("inboxType")
        assertThat(body.bodyLinkedinAccountUuid()).contains("linkedinAccountUuid")
        assertThat(body.linkedinProspectUuid()).contains("linkedinProspectUuid")
        assertThat(body.nylasAccountUuid()).contains("nylasAccountUuid")
        assertThat(body.smartleadAccountId()).contains("smartleadAccountId")
        assertThat(body.tags().getOrNull()).containsExactly("string")
        assertThat(body.threadId()).contains("threadId")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            MessageTagCreateParams.builder().queryLinkedinAccountUuid("linkedinAccountUuid").build()

        val body = params._body()
    }
}
