// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class JobUpdateParamsTest {

    @Test
    fun create() {
        JobUpdateParams.builder()
            .jobId("jobId")
            .autoRejectionTemplate("autoRejectionTemplate")
            .companyId("companyId")
            .companyText("companyText")
            .description("description")
            .employmentStatus(JobUpdateParams.EmploymentStatus.FULL_TIME)
            .endDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .jobTitleId("jobTitleId")
            .linkedinAccountUuid("linkedinAccountUuid")
            .locationId("locationId")
            .recruiter(
                RecruiterSettings.builder()
                    .applyMethod(
                        RecruiterSettings.ApplyMethod.builder()
                            .notificationEmail("notificationEmail")
                            .resumeRequired(true)
                            .type("type")
                            .url("url")
                            .build()
                    )
                    .autoArchiveApplicants(
                        RecruiterSettings.AutoArchiveApplicants.builder()
                            .outsideOfCountry(true)
                            .screeningQuestions(true)
                            .build()
                    )
                    .companyJobId("companyJobId")
                    .addFunction("string")
                    .includePosterInfo(true)
                    .addIndustry("string")
                    .projectId("projectId")
                    .projectName("projectName")
                    .sendRejectionNotification(true)
                    .seniority("seniority")
                    .addSkill("string")
                    .trackingPixelUrl("trackingPixelUrl")
                    .build()
            )
            .addScreeningQuestion(
                ScreeningQuestion.builder()
                    .answerType("answerType")
                    .addChoice("string")
                    .addExpectedChoice("string")
                    .maxExpectation(0.0)
                    .minExpectation(0.0)
                    .mustMatch(true)
                    .position(0)
                    .question("question")
                    .build()
            )
            .title("title")
            .workplace(JobUpdateParams.Workplace.ON_SITE)
            .build()
    }

    @Test
    fun pathParams() {
        val params = JobUpdateParams.builder().jobId("jobId").build()

        assertThat(params._pathParam(0)).isEqualTo("jobId")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            JobUpdateParams.builder()
                .jobId("jobId")
                .autoRejectionTemplate("autoRejectionTemplate")
                .companyId("companyId")
                .companyText("companyText")
                .description("description")
                .employmentStatus(JobUpdateParams.EmploymentStatus.FULL_TIME)
                .endDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .jobTitleId("jobTitleId")
                .linkedinAccountUuid("linkedinAccountUuid")
                .locationId("locationId")
                .recruiter(
                    RecruiterSettings.builder()
                        .applyMethod(
                            RecruiterSettings.ApplyMethod.builder()
                                .notificationEmail("notificationEmail")
                                .resumeRequired(true)
                                .type("type")
                                .url("url")
                                .build()
                        )
                        .autoArchiveApplicants(
                            RecruiterSettings.AutoArchiveApplicants.builder()
                                .outsideOfCountry(true)
                                .screeningQuestions(true)
                                .build()
                        )
                        .companyJobId("companyJobId")
                        .addFunction("string")
                        .includePosterInfo(true)
                        .addIndustry("string")
                        .projectId("projectId")
                        .projectName("projectName")
                        .sendRejectionNotification(true)
                        .seniority("seniority")
                        .addSkill("string")
                        .trackingPixelUrl("trackingPixelUrl")
                        .build()
                )
                .addScreeningQuestion(
                    ScreeningQuestion.builder()
                        .answerType("answerType")
                        .addChoice("string")
                        .addExpectedChoice("string")
                        .maxExpectation(0.0)
                        .minExpectation(0.0)
                        .mustMatch(true)
                        .position(0)
                        .question("question")
                        .build()
                )
                .title("title")
                .workplace(JobUpdateParams.Workplace.ON_SITE)
                .build()

        val body = params._body()

        assertThat(body.autoRejectionTemplate()).contains("autoRejectionTemplate")
        assertThat(body.companyId()).contains("companyId")
        assertThat(body.companyText()).contains("companyText")
        assertThat(body.description()).contains("description")
        assertThat(body.employmentStatus()).contains(JobUpdateParams.EmploymentStatus.FULL_TIME)
        assertThat(body.endDate()).contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.jobTitleId()).contains("jobTitleId")
        assertThat(body.linkedinAccountUuid()).contains("linkedinAccountUuid")
        assertThat(body.locationId()).contains("locationId")
        assertThat(body.recruiter())
            .contains(
                RecruiterSettings.builder()
                    .applyMethod(
                        RecruiterSettings.ApplyMethod.builder()
                            .notificationEmail("notificationEmail")
                            .resumeRequired(true)
                            .type("type")
                            .url("url")
                            .build()
                    )
                    .autoArchiveApplicants(
                        RecruiterSettings.AutoArchiveApplicants.builder()
                            .outsideOfCountry(true)
                            .screeningQuestions(true)
                            .build()
                    )
                    .companyJobId("companyJobId")
                    .addFunction("string")
                    .includePosterInfo(true)
                    .addIndustry("string")
                    .projectId("projectId")
                    .projectName("projectName")
                    .sendRejectionNotification(true)
                    .seniority("seniority")
                    .addSkill("string")
                    .trackingPixelUrl("trackingPixelUrl")
                    .build()
            )
        assertThat(body.screeningQuestions().getOrNull())
            .containsExactly(
                ScreeningQuestion.builder()
                    .answerType("answerType")
                    .addChoice("string")
                    .addExpectedChoice("string")
                    .maxExpectation(0.0)
                    .minExpectation(0.0)
                    .mustMatch(true)
                    .position(0)
                    .question("question")
                    .build()
            )
        assertThat(body.title()).contains("title")
        assertThat(body.workplace()).contains(JobUpdateParams.Workplace.ON_SITE)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = JobUpdateParams.builder().jobId("jobId").build()

        val body = params._body()
    }
}
