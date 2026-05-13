// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class JobCreateResponseTest {

    @Test
    fun create() {
        val jobCreateResponse =
            JobCreateResponse.builder()
                .data(
                    JobCreateResponse.Data.builder()
                        .jobId("jobId")
                        .message("message")
                        .projectId("projectId")
                        .publishOptions(
                            JobCreateResponse.Data.PublishOptions.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .status("status")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(jobCreateResponse.data())
            .contains(
                JobCreateResponse.Data.builder()
                    .jobId("jobId")
                    .message("message")
                    .projectId("projectId")
                    .publishOptions(
                        JobCreateResponse.Data.PublishOptions.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .status("status")
                    .build()
            )
        assertThat(jobCreateResponse.message()).contains("message")
        assertThat(jobCreateResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val jobCreateResponse =
            JobCreateResponse.builder()
                .data(
                    JobCreateResponse.Data.builder()
                        .jobId("jobId")
                        .message("message")
                        .projectId("projectId")
                        .publishOptions(
                            JobCreateResponse.Data.PublishOptions.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .status("status")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedJobCreateResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(jobCreateResponse),
                jacksonTypeRef<JobCreateResponse>(),
            )

        assertThat(roundtrippedJobCreateResponse).isEqualTo(jobCreateResponse)
    }
}
