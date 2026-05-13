// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns.prospects

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import com.salesrobot_docs.api.models.sequence.save.SequenceStep
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProspectGetExecutionDetailsResponseTest {

    @Test
    fun create() {
        val prospectGetExecutionDetailsResponse =
            ProspectGetExecutionDetailsResponse.builder()
                .addData(
                    ProspectGetExecutionDetailsResponse.Data.builder()
                        .connected(true)
                        .executableSequenceStepStageActionStatus(
                            ProspectGetExecutionDetailsResponse.Data
                                .ExecutableSequenceStepStageActionStatus
                                .FAILED
                        )
                        .executableSequenceStepStageActionUuid(
                            "executableSequenceStepStageActionUuid"
                        )
                        .executionTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .replied(true)
                        .sequenceStep(
                            SequenceStep.builder()
                                .id(0L)
                                .condition(SequenceStep.Condition.CONNECTION_ACCEPTANCE)
                                .effectiveChannel(SequenceStep.EffectiveChannel.LINKEDIN)
                                .emailThreadGroupId("emailThreadGroupId")
                                .emailThreadMode("emailThreadMode")
                                .embeddedImageUrl("embeddedImageUrl")
                                .eventUrl("eventUrl")
                                .hasConditional(true)
                                .hoursDelay(0)
                                .isDeleted(true)
                                .maxPostAgeInDays(0)
                                .addMultiVariateMail(
                                    SequenceStep.MultiVariateMail.builder()
                                        .id(0L)
                                        .abTestVariantSentCount(0)
                                        .abTestVariantSuccessCount(0)
                                        .aiVariableId(0L)
                                        .addAiVariableId(0L)
                                        .aiVariableName("aiVariableName")
                                        .addAiVariableName("string")
                                        .body("body")
                                        .inMailVariant(true)
                                        .mappedAiVariableIds("mappedAiVariableIds")
                                        .mappedAiVariableNames("mappedAiVariableNames")
                                        .mergeComplete(true)
                                        .ordinal(0)
                                        .smartCommentVariableId(0L)
                                        .smartCommentVariableName("smartCommentVariableName")
                                        .subject("subject")
                                        .uuid("uuid")
                                        .build()
                                )
                                .sequenceStepType(SequenceStep.SequenceStepType.VIEW_PROFILE)
                                .stepChannel(SequenceStep.StepChannel.LINKEDIN)
                                .stepLevelSentCount(0)
                                .stepLevelSuccessCount(0)
                                .stepOrdinal(0)
                                .uploadedFile("uploadedFile")
                                .uuid("uuid")
                                .videoMessageTemplate("videoMessageTemplate")
                                .videoMessageUrl("videoMessageURL")
                                .voiceMessageTemplate("voiceMessageTemplate")
                                .voiceMessageUrl("voiceMessageURL")
                                .writeDynamicCompliment(true)
                                .build()
                        )
                        .sequenceStepType(
                            ProspectGetExecutionDetailsResponse.Data.SequenceStepType.VIEW_PROFILE
                        )
                        .stepOrdinal(0)
                        .timeZone("timeZone")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(prospectGetExecutionDetailsResponse.data().getOrNull())
            .containsExactly(
                ProspectGetExecutionDetailsResponse.Data.builder()
                    .connected(true)
                    .executableSequenceStepStageActionStatus(
                        ProspectGetExecutionDetailsResponse.Data
                            .ExecutableSequenceStepStageActionStatus
                            .FAILED
                    )
                    .executableSequenceStepStageActionUuid("executableSequenceStepStageActionUuid")
                    .executionTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .replied(true)
                    .sequenceStep(
                        SequenceStep.builder()
                            .id(0L)
                            .condition(SequenceStep.Condition.CONNECTION_ACCEPTANCE)
                            .effectiveChannel(SequenceStep.EffectiveChannel.LINKEDIN)
                            .emailThreadGroupId("emailThreadGroupId")
                            .emailThreadMode("emailThreadMode")
                            .embeddedImageUrl("embeddedImageUrl")
                            .eventUrl("eventUrl")
                            .hasConditional(true)
                            .hoursDelay(0)
                            .isDeleted(true)
                            .maxPostAgeInDays(0)
                            .addMultiVariateMail(
                                SequenceStep.MultiVariateMail.builder()
                                    .id(0L)
                                    .abTestVariantSentCount(0)
                                    .abTestVariantSuccessCount(0)
                                    .aiVariableId(0L)
                                    .addAiVariableId(0L)
                                    .aiVariableName("aiVariableName")
                                    .addAiVariableName("string")
                                    .body("body")
                                    .inMailVariant(true)
                                    .mappedAiVariableIds("mappedAiVariableIds")
                                    .mappedAiVariableNames("mappedAiVariableNames")
                                    .mergeComplete(true)
                                    .ordinal(0)
                                    .smartCommentVariableId(0L)
                                    .smartCommentVariableName("smartCommentVariableName")
                                    .subject("subject")
                                    .uuid("uuid")
                                    .build()
                            )
                            .sequenceStepType(SequenceStep.SequenceStepType.VIEW_PROFILE)
                            .stepChannel(SequenceStep.StepChannel.LINKEDIN)
                            .stepLevelSentCount(0)
                            .stepLevelSuccessCount(0)
                            .stepOrdinal(0)
                            .uploadedFile("uploadedFile")
                            .uuid("uuid")
                            .videoMessageTemplate("videoMessageTemplate")
                            .videoMessageUrl("videoMessageURL")
                            .voiceMessageTemplate("voiceMessageTemplate")
                            .voiceMessageUrl("voiceMessageURL")
                            .writeDynamicCompliment(true)
                            .build()
                    )
                    .sequenceStepType(
                        ProspectGetExecutionDetailsResponse.Data.SequenceStepType.VIEW_PROFILE
                    )
                    .stepOrdinal(0)
                    .timeZone("timeZone")
                    .build()
            )
        assertThat(prospectGetExecutionDetailsResponse.message()).contains("message")
        assertThat(prospectGetExecutionDetailsResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val prospectGetExecutionDetailsResponse =
            ProspectGetExecutionDetailsResponse.builder()
                .addData(
                    ProspectGetExecutionDetailsResponse.Data.builder()
                        .connected(true)
                        .executableSequenceStepStageActionStatus(
                            ProspectGetExecutionDetailsResponse.Data
                                .ExecutableSequenceStepStageActionStatus
                                .FAILED
                        )
                        .executableSequenceStepStageActionUuid(
                            "executableSequenceStepStageActionUuid"
                        )
                        .executionTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .replied(true)
                        .sequenceStep(
                            SequenceStep.builder()
                                .id(0L)
                                .condition(SequenceStep.Condition.CONNECTION_ACCEPTANCE)
                                .effectiveChannel(SequenceStep.EffectiveChannel.LINKEDIN)
                                .emailThreadGroupId("emailThreadGroupId")
                                .emailThreadMode("emailThreadMode")
                                .embeddedImageUrl("embeddedImageUrl")
                                .eventUrl("eventUrl")
                                .hasConditional(true)
                                .hoursDelay(0)
                                .isDeleted(true)
                                .maxPostAgeInDays(0)
                                .addMultiVariateMail(
                                    SequenceStep.MultiVariateMail.builder()
                                        .id(0L)
                                        .abTestVariantSentCount(0)
                                        .abTestVariantSuccessCount(0)
                                        .aiVariableId(0L)
                                        .addAiVariableId(0L)
                                        .aiVariableName("aiVariableName")
                                        .addAiVariableName("string")
                                        .body("body")
                                        .inMailVariant(true)
                                        .mappedAiVariableIds("mappedAiVariableIds")
                                        .mappedAiVariableNames("mappedAiVariableNames")
                                        .mergeComplete(true)
                                        .ordinal(0)
                                        .smartCommentVariableId(0L)
                                        .smartCommentVariableName("smartCommentVariableName")
                                        .subject("subject")
                                        .uuid("uuid")
                                        .build()
                                )
                                .sequenceStepType(SequenceStep.SequenceStepType.VIEW_PROFILE)
                                .stepChannel(SequenceStep.StepChannel.LINKEDIN)
                                .stepLevelSentCount(0)
                                .stepLevelSuccessCount(0)
                                .stepOrdinal(0)
                                .uploadedFile("uploadedFile")
                                .uuid("uuid")
                                .videoMessageTemplate("videoMessageTemplate")
                                .videoMessageUrl("videoMessageURL")
                                .voiceMessageTemplate("voiceMessageTemplate")
                                .voiceMessageUrl("voiceMessageURL")
                                .writeDynamicCompliment(true)
                                .build()
                        )
                        .sequenceStepType(
                            ProspectGetExecutionDetailsResponse.Data.SequenceStepType.VIEW_PROFILE
                        )
                        .stepOrdinal(0)
                        .timeZone("timeZone")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedProspectGetExecutionDetailsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(prospectGetExecutionDetailsResponse),
                jacksonTypeRef<ProspectGetExecutionDetailsResponse>(),
            )

        assertThat(roundtrippedProspectGetExecutionDetailsResponse)
            .isEqualTo(prospectGetExecutionDetailsResponse)
    }
}
