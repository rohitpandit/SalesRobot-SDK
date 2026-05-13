// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import com.salesrobot_docs.api.models.syncedmessages.SyncedMessageSyncInboxParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SyncedMessageServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun syncInbox() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val syncedMessageServiceAsync = client.syncedMessages()

        val responseFuture =
            syncedMessageServiceAsync.syncInbox(
                SyncedMessageSyncInboxParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .pg(Pageable.builder().page(0).size(1).addSort("string").build())
                    .inboxType("inboxType")
                    .campaignUuid("campaignUuid")
                    .currentLinkedinAccountTag("currentLinkedinAccountTag")
                    .failedMessage(true)
                    .isArchived(true)
                    .isCompleted(true)
                    .isPaused(true)
                    .isUnread(true)
                    .addLastActivityList(SyncedMessageSyncInboxParams.LastActivityList.CONNECTED)
                    .addLastActivityListOrg("string")
                    .noReplyYet(true)
                    .onlyUpdatedThreads(true)
                    .prospectOnly(true)
                    .replySequenceEnabled(true)
                    .addSearchedTag("string")
                    .searchTerm("searchTerm")
                    .addStepList(0)
                    .threadId("threadId")
                    .addUnwantedTag("string")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
