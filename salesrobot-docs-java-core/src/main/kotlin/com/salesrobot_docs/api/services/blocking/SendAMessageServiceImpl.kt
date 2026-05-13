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
import com.salesrobot_docs.api.models.sendamessage.SendAMessageSendParams
import com.salesrobot_docs.api.models.sendamessage.SendAMessageSendResponse
import java.util.function.Consumer

/** Inbox management — synced messages, chat tagging, and sending messages */
class SendAMessageServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SendAMessageService {

    private val withRawResponse: SendAMessageService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SendAMessageService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SendAMessageService =
        SendAMessageServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun send(
        params: SendAMessageSendParams,
        requestOptions: RequestOptions,
    ): SendAMessageSendResponse =
        // post /api/sendAMessage
        withRawResponse().send(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SendAMessageService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SendAMessageService.WithRawResponse =
            SendAMessageServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val sendHandler: Handler<SendAMessageSendResponse> =
            jsonHandler<SendAMessageSendResponse>(clientOptions.jsonMapper)

        override fun send(
            params: SendAMessageSendParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SendAMessageSendResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sendAMessage")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { sendHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
