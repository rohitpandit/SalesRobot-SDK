// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.syncedmessages.SyncedMessageSyncInboxParams
import com.salesrobot_docs.api.models.syncedmessages.SyncedMessageSyncInboxResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Inbox management — synced messages, chat tagging, and sending messages */
interface SyncedMessageServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SyncedMessageServiceAsync

    /** Sync Inbox */
    fun syncInbox(
        params: SyncedMessageSyncInboxParams
    ): CompletableFuture<SyncedMessageSyncInboxResponse> = syncInbox(params, RequestOptions.none())

    /** @see syncInbox */
    fun syncInbox(
        params: SyncedMessageSyncInboxParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SyncedMessageSyncInboxResponse>

    /**
     * A view of [SyncedMessageServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SyncedMessageServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/syncedMessages`, but is otherwise the same as
         * [SyncedMessageServiceAsync.syncInbox].
         */
        fun syncInbox(
            params: SyncedMessageSyncInboxParams
        ): CompletableFuture<HttpResponseFor<SyncedMessageSyncInboxResponse>> =
            syncInbox(params, RequestOptions.none())

        /** @see syncInbox */
        fun syncInbox(
            params: SyncedMessageSyncInboxParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SyncedMessageSyncInboxResponse>>
    }
}
