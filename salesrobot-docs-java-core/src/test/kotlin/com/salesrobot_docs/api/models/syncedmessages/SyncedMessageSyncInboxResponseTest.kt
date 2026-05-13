// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.syncedmessages

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.jsonMapper
import com.salesrobot_docs.api.models.linkedinaccounts.Pagenation
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SyncedMessageSyncInboxResponseTest {

    @Test
    fun create() {
        val syncedMessageSyncInboxResponse =
            SyncedMessageSyncInboxResponse.builder()
                .addData(
                    Pagenation.builder()
                        .currentPage(0)
                        .data(
                            Pagenation.Data.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .errorMessage("errorMessage")
                        .size(0)
                        .success(true)
                        .totalElements(0)
                        .totalPages(0)
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(syncedMessageSyncInboxResponse.data().getOrNull())
            .containsExactly(
                Pagenation.builder()
                    .currentPage(0)
                    .data(
                        Pagenation.Data.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .errorMessage("errorMessage")
                    .size(0)
                    .success(true)
                    .totalElements(0)
                    .totalPages(0)
                    .build()
            )
        assertThat(syncedMessageSyncInboxResponse.message()).contains("message")
        assertThat(syncedMessageSyncInboxResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val syncedMessageSyncInboxResponse =
            SyncedMessageSyncInboxResponse.builder()
                .addData(
                    Pagenation.builder()
                        .currentPage(0)
                        .data(
                            Pagenation.Data.builder()
                                .putAdditionalProperty("foo", JsonValue.from("bar"))
                                .build()
                        )
                        .errorMessage("errorMessage")
                        .size(0)
                        .success(true)
                        .totalElements(0)
                        .totalPages(0)
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedSyncedMessageSyncInboxResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(syncedMessageSyncInboxResponse),
                jacksonTypeRef<SyncedMessageSyncInboxResponse>(),
            )

        assertThat(roundtrippedSyncedMessageSyncInboxResponse)
            .isEqualTo(syncedMessageSyncInboxResponse)
    }
}
