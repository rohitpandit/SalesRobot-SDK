// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.sequence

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
import com.salesrobot_docs.api.models.sequence.save.SaveAddStepsParams
import com.salesrobot_docs.api.models.sequence.save.SaveAddStepsResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
class SaveServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    SaveServiceAsync {

    private val withRawResponse: SaveServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SaveServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SaveServiceAsync =
        SaveServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun addSteps(
        params: SaveAddStepsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<SaveAddStepsResponse> =
        // post /api/sequence/save/from-steps
        withRawResponse().addSteps(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SaveServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SaveServiceAsync.WithRawResponse =
            SaveServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val addStepsHandler: Handler<SaveAddStepsResponse> =
            jsonHandler<SaveAddStepsResponse>(clientOptions.jsonMapper)

        override fun addSteps(
            params: SaveAddStepsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<SaveAddStepsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sequence", "save", "from-steps")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { addStepsHandler.handle(it) }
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
