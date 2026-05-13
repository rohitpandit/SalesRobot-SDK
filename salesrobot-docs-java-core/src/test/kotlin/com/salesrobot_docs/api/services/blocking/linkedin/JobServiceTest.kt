// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.linkedin

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.linkedin.jobs.JobCreateParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobListParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobRetrieveApplicantsParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobUpdateParams
import com.salesrobot_docs.api.models.linkedin.jobs.RecruiterSettings
import com.salesrobot_docs.api.models.linkedin.jobs.ScreeningQuestion
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class JobServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val jobService = client.linkedin().jobs()

        val job =
            jobService.create(
                JobCreateParams.builder()
                    .autoRejectionTemplate("autoRejectionTemplate")
                    .budget(
                        JobCreateParams.Budget.builder()
                            .amount(0.0)
                            .currency("currency")
                            .type("type")
                            .build()
                    )
                    .bypassEmailVerification(true)
                    .companyId("companyId")
                    .companyText("companyText")
                    .description("description")
                    .employmentStatus(JobCreateParams.EmploymentStatus.FULL_TIME)
                    .endDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .hiringPhotoFrame(true)
                    .jobTitleId("jobTitleId")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .locationId("locationId")
                    .publishMode("publishMode")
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
                    .service("service")
                    .title("title")
                    .workplace(JobCreateParams.Workplace.ON_SITE)
                    .build()
            )

        job.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val jobService = client.linkedin().jobs()

        val job =
            jobService.update(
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
            )

        job.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val jobService = client.linkedin().jobs()

        val jobs =
            jobService.list(
                JobListParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .category("category")
                    .cursor("cursor")
                    .limit(0)
                    .build()
            )

        jobs.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveApplicants() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val jobService = client.linkedin().jobs()

        val response =
            jobService.retrieveApplicants(
                JobRetrieveApplicantsParams.builder()
                    .jobId("jobId")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        response.validate()
    }
}
