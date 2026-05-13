// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RecruiterSettingsTest {

    @Test
    fun create() {
        val recruiterSettings =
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

        assertThat(recruiterSettings.applyMethod())
            .contains(
                RecruiterSettings.ApplyMethod.builder()
                    .notificationEmail("notificationEmail")
                    .resumeRequired(true)
                    .type("type")
                    .url("url")
                    .build()
            )
        assertThat(recruiterSettings.autoArchiveApplicants())
            .contains(
                RecruiterSettings.AutoArchiveApplicants.builder()
                    .outsideOfCountry(true)
                    .screeningQuestions(true)
                    .build()
            )
        assertThat(recruiterSettings.companyJobId()).contains("companyJobId")
        assertThat(recruiterSettings.functions().getOrNull()).containsExactly("string")
        assertThat(recruiterSettings.includePosterInfo()).contains(true)
        assertThat(recruiterSettings.industries().getOrNull()).containsExactly("string")
        assertThat(recruiterSettings.projectId()).contains("projectId")
        assertThat(recruiterSettings.projectName()).contains("projectName")
        assertThat(recruiterSettings.sendRejectionNotification()).contains(true)
        assertThat(recruiterSettings.seniority()).contains("seniority")
        assertThat(recruiterSettings.skills().getOrNull()).containsExactly("string")
        assertThat(recruiterSettings.trackingPixelUrl()).contains("trackingPixelUrl")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val recruiterSettings =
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

        val roundtrippedRecruiterSettings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(recruiterSettings),
                jacksonTypeRef<RecruiterSettings>(),
            )

        assertThat(roundtrippedRecruiterSettings).isEqualTo(recruiterSettings)
    }
}
