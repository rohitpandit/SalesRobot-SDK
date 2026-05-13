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
import com.salesrobot_docs.api.models.sequence.SequenceCreateAiVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceCreateSmartCommentVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesResponse
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.async.sequence.SaveServiceAsync
import com.salesrobot_docs.api.services.async.sequence.SaveServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
class SequenceServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    SequenceServiceAsync {

    private val withRawResponse: SequenceServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val save: SaveServiceAsync by lazy { SaveServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): SequenceServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SequenceServiceAsync =
        SequenceServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun save(): SaveServiceAsync = save

    override fun createAiVariable(
        params: SequenceCreateAiVariableParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoString> =
        // post /api/sequence/add_new_ai_variable
        withRawResponse().createAiVariable(params, requestOptions).thenApply { it.parse() }

    override fun createSmartCommentVariable(
        params: SequenceCreateSmartCommentVariableParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoString> =
        // post /api/sequence/add_new_smart_comment_variable
        withRawResponse().createSmartCommentVariable(params, requestOptions).thenApply {
            it.parse()
        }

    override fun retrieveAiVariables(
        params: SequenceRetrieveAiVariablesParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SequenceRetrieveAiVariablesResponse> =
        // get /api/sequence/ai_variable
        withRawResponse().retrieveAiVariables(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SequenceServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val save: SaveServiceAsync.WithRawResponse by lazy {
            SaveServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SequenceServiceAsync.WithRawResponse =
            SequenceServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun save(): SaveServiceAsync.WithRawResponse = save

        private val createAiVariableHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun createAiVariable(
            params: SequenceCreateAiVariableParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sequence", "add_new_ai_variable")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createAiVariableHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val createSmartCommentVariableHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun createSmartCommentVariable(
            params: SequenceCreateSmartCommentVariableParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sequence", "add_new_smart_comment_variable")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createSmartCommentVariableHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveAiVariablesHandler: Handler<SequenceRetrieveAiVariablesResponse> =
            jsonHandler<SequenceRetrieveAiVariablesResponse>(clientOptions.jsonMapper)

        override fun retrieveAiVariables(
            params: SequenceRetrieveAiVariablesParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SequenceRetrieveAiVariablesResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sequence", "ai_variable")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveAiVariablesHandler.handle(it) }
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
