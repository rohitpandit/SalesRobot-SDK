// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class JobListResponseTest {

    @Test
    fun create() {
        val jobListResponse =
            JobListResponse.builder()
                .data(
                    JobListResponse.Data.builder()
                        .cursor("cursor")
                        .addItem(
                            JobListResponse.Data.Item.builder()
                                .id("id")
                                .applicantsCounter(0)
                                .applyUrl("applyUrl")
                                .closedAt(0L)
                                .company("company")
                                .companyId("companyId")
                                .cost(0.0)
                                .createdAt(0L)
                                .description("description")
                                .addFunction("string")
                                .addHiringTeam(
                                    JobListResponse.Data.Item.HiringTeam.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .addIndustry("string")
                                .location("location")
                                .publishedAt(0L)
                                .salary("salary")
                                .addScreeningQuestion(
                                    JobListResponse.Data.Item.ScreeningQuestion.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .seniority("seniority")
                                .addSkill("string")
                                .state("state")
                                .title("title")
                                .viewsCounter(0)
                                .workplace("workplace")
                                .build()
                        )
                        .paging(
                            JobListResponse.Data.Paging.builder().pageCount(0).totalCount(0).build()
                        )
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(jobListResponse.data())
            .contains(
                JobListResponse.Data.builder()
                    .cursor("cursor")
                    .addItem(
                        JobListResponse.Data.Item.builder()
                            .id("id")
                            .applicantsCounter(0)
                            .applyUrl("applyUrl")
                            .closedAt(0L)
                            .company("company")
                            .companyId("companyId")
                            .cost(0.0)
                            .createdAt(0L)
                            .description("description")
                            .addFunction("string")
                            .addHiringTeam(
                                JobListResponse.Data.Item.HiringTeam.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .addIndustry("string")
                            .location("location")
                            .publishedAt(0L)
                            .salary("salary")
                            .addScreeningQuestion(
                                JobListResponse.Data.Item.ScreeningQuestion.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
                            .seniority("seniority")
                            .addSkill("string")
                            .state("state")
                            .title("title")
                            .viewsCounter(0)
                            .workplace("workplace")
                            .build()
                    )
                    .paging(
                        JobListResponse.Data.Paging.builder().pageCount(0).totalCount(0).build()
                    )
                    .build()
            )
        assertThat(jobListResponse.message()).contains("message")
        assertThat(jobListResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val jobListResponse =
            JobListResponse.builder()
                .data(
                    JobListResponse.Data.builder()
                        .cursor("cursor")
                        .addItem(
                            JobListResponse.Data.Item.builder()
                                .id("id")
                                .applicantsCounter(0)
                                .applyUrl("applyUrl")
                                .closedAt(0L)
                                .company("company")
                                .companyId("companyId")
                                .cost(0.0)
                                .createdAt(0L)
                                .description("description")
                                .addFunction("string")
                                .addHiringTeam(
                                    JobListResponse.Data.Item.HiringTeam.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .addIndustry("string")
                                .location("location")
                                .publishedAt(0L)
                                .salary("salary")
                                .addScreeningQuestion(
                                    JobListResponse.Data.Item.ScreeningQuestion.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
                                .seniority("seniority")
                                .addSkill("string")
                                .state("state")
                                .title("title")
                                .viewsCounter(0)
                                .workplace("workplace")
                                .build()
                        )
                        .paging(
                            JobListResponse.Data.Paging.builder().pageCount(0).totalCount(0).build()
                        )
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedJobListResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(jobListResponse),
                jacksonTypeRef<JobListResponse>(),
            )

        assertThat(roundtrippedJobListResponse).isEqualTo(jobListResponse)
    }
}
