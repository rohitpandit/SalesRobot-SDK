// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class JobRetrieveApplicantsResponseTest {

    @Test
    fun create() {
        val jobRetrieveApplicantsResponse =
            JobRetrieveApplicantsResponse.builder()
                .data(
                    JobRetrieveApplicantsResponse.Data.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(jobRetrieveApplicantsResponse.data())
            .contains(
                JobRetrieveApplicantsResponse.Data.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(jobRetrieveApplicantsResponse.message()).contains("message")
        assertThat(jobRetrieveApplicantsResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val jobRetrieveApplicantsResponse =
            JobRetrieveApplicantsResponse.builder()
                .data(
                    JobRetrieveApplicantsResponse.Data.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedJobRetrieveApplicantsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(jobRetrieveApplicantsResponse),
                jacksonTypeRef<JobRetrieveApplicantsResponse>(),
            )

        assertThat(roundtrippedJobRetrieveApplicantsResponse)
            .isEqualTo(jobRetrieveApplicantsResponse)
    }
}
