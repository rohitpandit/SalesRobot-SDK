// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin.jobs

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScreeningQuestionTest {

    @Test
    fun create() {
        val screeningQuestion =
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

        assertThat(screeningQuestion.answerType()).contains("answerType")
        assertThat(screeningQuestion.choices().getOrNull()).containsExactly("string")
        assertThat(screeningQuestion.expectedChoices().getOrNull()).containsExactly("string")
        assertThat(screeningQuestion.maxExpectation()).contains(0.0)
        assertThat(screeningQuestion.minExpectation()).contains(0.0)
        assertThat(screeningQuestion.mustMatch()).contains(true)
        assertThat(screeningQuestion.position()).contains(0)
        assertThat(screeningQuestion.question()).contains("question")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val screeningQuestion =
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

        val roundtrippedScreeningQuestion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(screeningQuestion),
                jacksonTypeRef<ScreeningQuestion>(),
            )

        assertThat(roundtrippedScreeningQuestion).isEqualTo(screeningQuestion)
    }
}
