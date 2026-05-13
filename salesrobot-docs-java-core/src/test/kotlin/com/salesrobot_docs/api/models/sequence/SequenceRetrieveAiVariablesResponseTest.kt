// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.sequence

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SequenceRetrieveAiVariablesResponseTest {

    @Test
    fun create() {
        val sequenceRetrieveAiVariablesResponse =
            SequenceRetrieveAiVariablesResponse.builder()
                .addData(
                    SequenceRetrieveAiVariablesResponse.Data.builder()
                        .id(0L)
                        .alive(true)
                        .creatorName("creatorName")
                        .customerUuid("customerUuid")
                        .makePublic(true)
                        .name("name")
                        .text("text")
                        .usedCount(0)
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(sequenceRetrieveAiVariablesResponse.data().getOrNull())
            .containsExactly(
                SequenceRetrieveAiVariablesResponse.Data.builder()
                    .id(0L)
                    .alive(true)
                    .creatorName("creatorName")
                    .customerUuid("customerUuid")
                    .makePublic(true)
                    .name("name")
                    .text("text")
                    .usedCount(0)
                    .build()
            )
        assertThat(sequenceRetrieveAiVariablesResponse.message()).contains("message")
        assertThat(sequenceRetrieveAiVariablesResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val sequenceRetrieveAiVariablesResponse =
            SequenceRetrieveAiVariablesResponse.builder()
                .addData(
                    SequenceRetrieveAiVariablesResponse.Data.builder()
                        .id(0L)
                        .alive(true)
                        .creatorName("creatorName")
                        .customerUuid("customerUuid")
                        .makePublic(true)
                        .name("name")
                        .text("text")
                        .usedCount(0)
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedSequenceRetrieveAiVariablesResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(sequenceRetrieveAiVariablesResponse),
                jacksonTypeRef<SequenceRetrieveAiVariablesResponse>(),
            )

        assertThat(roundtrippedSequenceRetrieveAiVariablesResponse)
            .isEqualTo(sequenceRetrieveAiVariablesResponse)
    }
}
