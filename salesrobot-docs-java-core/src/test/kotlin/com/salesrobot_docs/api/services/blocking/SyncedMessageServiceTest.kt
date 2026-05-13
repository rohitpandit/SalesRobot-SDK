// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import com.salesrobot_docs.api.models.syncedmessages.SyncedMessageSyncInboxParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SyncedMessageServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun syncInbox() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val syncedMessageService = client.syncedMessages()

        val response =
            syncedMessageService.syncInbox(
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

        response.validate()
    }
}
