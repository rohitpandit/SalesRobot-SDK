// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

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
import com.salesrobot_docs.api.core.prepare
import com.salesrobot_docs.api.models.syncedmessages.SyncedMessageSyncInboxParams
import com.salesrobot_docs.api.models.syncedmessages.SyncedMessageSyncInboxResponse
import java.util.function.Consumer

/** Inbox management — synced messages, chat tagging, and sending messages */
class SyncedMessageServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SyncedMessageService {

    private val withRawResponse: SyncedMessageService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SyncedMessageService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SyncedMessageService =
        SyncedMessageServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun syncInbox(
        params: SyncedMessageSyncInboxParams,
        requestOptions: RequestOptions,
    ): SyncedMessageSyncInboxResponse =
        // post /api/syncedMessages
        withRawResponse().syncInbox(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SyncedMessageService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SyncedMessageService.WithRawResponse =
            SyncedMessageServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val syncInboxHandler: Handler<SyncedMessageSyncInboxResponse> =
            jsonHandler<SyncedMessageSyncInboxResponse>(clientOptions.jsonMapper)

        override fun syncInbox(
            params: SyncedMessageSyncInboxParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SyncedMessageSyncInboxResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "syncedMessages")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
