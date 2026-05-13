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
import com.salesrobot_docs.api.models.addfromlisalesnavsearch.AddFromLisalesnavSearchImportProspectsParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
class AddFromLisalesnavSearchServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) :
    AddFromLisalesnavSearchServiceAsync {

    private val withRawResponse: AddFromLisalesnavSearchServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AddFromLisalesnavSearchServiceAsync.WithRawResponse =
        withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): AddFromLisalesnavSearchServiceAsync =
        AddFromLisalesnavSearchServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun importProspects(
        params: AddFromLisalesnavSearchImportProspectsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoString> =
        // post /api/add-from-lisalesnav-search
        withRawResponse().importProspects(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AddFromLisalesnavSearchServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AddFromLisalesnavSearchServiceAsync.WithRawResponse =
            AddFromLisalesnavSearchServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val importProspectsHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun importProspects(
            params: AddFromLisalesnavSearchImportProspectsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "add-from-lisalesnav-search")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { importProspectsHandler.handle(it) }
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
