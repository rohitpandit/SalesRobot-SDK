// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class JobUpdateResponseTest {

    @Test
    fun create() {
        val jobUpdateResponse =
            JobUpdateResponse.builder()
                .data(JobUpdateResponse.Data.builder().jobId("jobId").message("message").build())
                .message("message")
                .success(true)
                .build()

        assertThat(jobUpdateResponse.data())
            .contains(JobUpdateResponse.Data.builder().jobId("jobId").message("message").build())
        assertThat(jobUpdateResponse.message()).contains("message")
        assertThat(jobUpdateResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val jobUpdateResponse =
            JobUpdateResponse.builder()
                .data(JobUpdateResponse.Data.builder().jobId("jobId").message("message").build())
                .message("message")
                .success(true)
                .build()

        val roundtrippedJobUpdateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(jobUpdateResponse),
                jacksonTypeRef<JobUpdateResponse>(),
            )

        assertThat(roundtrippedJobUpdateResponse).isEqualTo(jobUpdateResponse)
    }
}
