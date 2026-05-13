// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.syncedmessages

import com.salesrobot_docs.api.core.http.QueryParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SyncedMessageSyncInboxParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun queryParams() {
        val params =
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

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("pg[page]", "0")
                    .put("pg[size]", "1")
                    .put("pg[sort]", listOf("string").joinToString(","))
                    .put("inboxType", "inboxType")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            SyncedMessageSyncInboxParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .pg(Pageable.builder().build())
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.campaignUuid()).contains("campaignUuid")
        assertThat(body.currentLinkedinAccountTag()).contains("currentLinkedinAccountTag")
        assertThat(body.failedMessage()).contains(true)
        assertThat(body.isArchived()).contains(true)
        assertThat(body.isCompleted()).contains(true)
        assertThat(body.isPaused()).contains(true)
        assertThat(body.isUnread()).contains(true)
        assertThat(body.lastActivityList().getOrNull())
            .containsExactly(SyncedMessageSyncInboxParams.LastActivityList.CONNECTED)
        assertThat(body.lastActivityListOrg().getOrNull()).containsExactly("string")
        assertThat(body.noReplyYet()).contains(true)
        assertThat(body.onlyUpdatedThreads()).contains(true)
        assertThat(body.prospectOnly()).contains(true)
        assertThat(body.replySequenceEnabled()).contains(true)
        assertThat(body.searchedTags().getOrNull()).containsExactly("string")
        assertThat(body.searchTerm()).contains("searchTerm")
        assertThat(body.stepList().getOrNull()).containsExactly(0)
        assertThat(body.threadId()).contains("threadId")
        assertThat(body.unwantedTags().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SyncedMessageSyncInboxParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .pg(Pageable.builder().build())
                .build()

        val body = params._body()
    }
}
