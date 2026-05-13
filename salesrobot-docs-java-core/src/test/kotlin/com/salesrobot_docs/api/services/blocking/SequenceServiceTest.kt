// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.sequence.SequenceCreateAiVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceCreateSmartCommentVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SequenceServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun createAiVariable() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val sequenceService = client.sequence()

        val baseApiResponseDtoString =
            sequenceService.createAiVariable(
                SequenceCreateAiVariableParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .makePublic(true)
                    .name("name")
                    .text("text")
                    .updateAiVariableId(0L)
                    .build()
            )

        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun createSmartCommentVariable() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val sequenceService = client.sequence()

        val baseApiResponseDtoString =
            sequenceService.createSmartCommentVariable(
                SequenceCreateSmartCommentVariableParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .makePublic(true)
                    .name("name")
                    .text("text")
                    .updateSmartCommentVariableId(0L)
                    .build()
            )

        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveAiVariables() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val sequenceService = client.sequence()

        val response =
            sequenceService.retrieveAiVariables(
                SequenceRetrieveAiVariablesParams.builder()
                    .aiVariableType("aiVariableType")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        response.validate()
    }
}
