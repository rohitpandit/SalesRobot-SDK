// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.handlers.errorBodyHandler
import com.salesrobot_docs.api.core.handlers.errorHandler
import com.salesrobot_docs.api.core.handlers.jsonHandler
import com.salesrobot_docs.api.core.http.HttpMethod
import com.salesrobot_docs.api.core.http.HttpRequest
import com.salesrobot_docs.api.core.http.HttpResponse
import com.salesrobot_docs.api.core.http.HttpResponse.Handler
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.core.http.json
import com.salesrobot_docs.api.core.http.parseable
import com.salesrobot_docs.api.core.prepareAsync
import com.salesrobot_docs.api.models.syncedmessages.SyncedMessageSyncInboxParams
import com.salesrobot_docs.api.models.syncedmessages.SyncedMessageSyncInboxResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Inbox management — synced messages, chat tagging, and sending messages */
class SyncedMessageServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    SyncedMessageServiceAsync {

    private val withRawResponse: SyncedMessageServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SyncedMessageServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SyncedMessageServiceAsync =
        SyncedMessageServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun syncInbox(
        params: SyncedMessageSyncInboxParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SyncedMessageSyncInboxResponse> =
        // post /api/syncedMessages
        withRawResponse().syncInbox(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SyncedMessageServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SyncedMessageServiceAsync.WithRawResponse =
            SyncedMessageServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val syncInboxHandler: Handler<SyncedMessageSyncInboxResponse> =
            jsonHandler<SyncedMessageSyncInboxResponse>(clientOptions.jsonMapper)

        override fun syncInbox(
            params: SyncedMessageSyncInboxParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SyncedMessageSyncInboxResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "syncedMessages")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { syncInboxHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
