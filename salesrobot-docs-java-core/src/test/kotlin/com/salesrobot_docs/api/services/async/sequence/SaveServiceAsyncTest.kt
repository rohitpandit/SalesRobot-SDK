// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.sequence

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.sequence.save.SaveAddStepsParams
import com.salesrobot_docs.api.models.sequence.save.Sequence
import com.salesrobot_docs.api.models.sequence.save.SequenceCondition
import com.salesrobot_docs.api.models.sequence.save.SequenceStep
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SaveServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun addSteps() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val saveServiceAsync = client.sequence().save()

        val responseFuture =
            saveServiceAsync.addSteps(
                SaveAddStepsParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .campaignType(SaveAddStepsParams.CampaignType.SALES_GPT_SCRATCH)
                    .campaignUuid("campaignUuid")
                    .deleteExistingConditionalSequence(true)
                    .description("description")
                    .name("name")
                    .addSequenceConditional(
                        SequenceCondition.builder()
                            .condition(SequenceCondition.Condition.CONNECTION_ACCEPTANCE)
                            .ordinal(0)
                            .sequence(
                                Sequence.builder()
                                    .id(0L)
                                    .addAllStep(
                                        SequenceStep.builder()
                                            .id(0L)
                                            .condition(SequenceStep.Condition.CONNECTION_ACCEPTANCE)
                                            .effectiveChannel(
                                                SequenceStep.EffectiveChannel.LINKEDIN
                                            )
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
                                                    .smartCommentVariableName(
                                                        "smartCommentVariableName"
                                                    )
                                                    .subject("subject")
                                                    .uuid("uuid")
                                                    .build()
                                            )
                                            .sequenceStepType(
                                                SequenceStep.SequenceStepType.VIEW_PROFILE
                                            )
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
                                    .isHybrid(true)
                                    .markedForDeletion(true)
                                    .addSequenceStep(
                                        SequenceStep.builder()
                                            .id(0L)
                                            .condition(SequenceStep.Condition.CONNECTION_ACCEPTANCE)
                                            .effectiveChannel(
                                                SequenceStep.EffectiveChannel.LINKEDIN
                                            )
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
                                                    .smartCommentVariableName(
                                                        "smartCommentVariableName"
                                                    )
                                                    .subject("subject")
                                                    .uuid("uuid")
                                                    .build()
                                            )
                                            .sequenceStepType(
                                                SequenceStep.SequenceStepType.VIEW_PROFILE
                                            )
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
                                    .uuid("uuid")
                                    .build()
                            )
                            .build()
                    )
                    .addSequenceStepDtoList(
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
                    .sequenceType("sequenceType")
                    .sequenceUuid("sequenceUuid")
                    .templateUuid("templateUuid")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
