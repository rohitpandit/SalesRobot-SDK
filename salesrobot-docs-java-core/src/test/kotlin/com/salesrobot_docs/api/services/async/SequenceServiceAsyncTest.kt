// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.sequence.SequenceCreateAiVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceCreateSmartCommentVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SequenceServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun createAiVariable() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sequenceServiceAsync = client.sequence()

        val baseApiResponseDtoStringFuture =
            sequenceServiceAsync.createAiVariable(
                SequenceCreateAiVariableParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .makePublic(true)
                    .name("name")
                    .text("text")
                    .updateAiVariableId(0L)
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun createSmartCommentVariable() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sequenceServiceAsync = client.sequence()

        val baseApiResponseDtoStringFuture =
            sequenceServiceAsync.createSmartCommentVariable(
                SequenceCreateSmartCommentVariableParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .makePublic(true)
                    .name("name")
                    .text("text")
                    .updateSmartCommentVariableId(0L)
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun retrieveAiVariables() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val sequenceServiceAsync = client.sequence()

        val responseFuture =
            sequenceServiceAsync.retrieveAiVariables(
                SequenceRetrieveAiVariablesParams.builder()
                    .aiVariableType("aiVariableType")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
