// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.campaigns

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
import com.salesrobot_docs.api.core.http.parseable
import com.salesrobot_docs.api.core.prepareAsync
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectGetExecutionDetailsParams
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectGetExecutionDetailsResponse
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectListParams
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Prospect management — add, update, delete, and query individual prospects */
class ProspectServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ProspectServiceAsync {

    private val withRawResponse: ProspectServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ProspectServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProspectServiceAsync =
        ProspectServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: ProspectListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoPagenation> =
        // get /api/campaign/prospects
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun getExecutionDetails(
        params: ProspectGetExecutionDetailsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ProspectGetExecutionDetailsResponse> =
        // get /api/campaign/prospects/execution-details
        withRawResponse().getExecutionDetails(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ProspectServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ProspectServiceAsync.WithRawResponse =
            ProspectServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<BaseApiResponseDtoPagenation> =
            jsonHandler<BaseApiResponseDtoPagenation>(clientOptions.jsonMapper)

        override fun list(
            params: ProspectListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoPagenation>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "prospects")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val getExecutionDetailsHandler: Handler<ProspectGetExecutionDetailsResponse> =
            jsonHandler<ProspectGetExecutionDetailsResponse>(clientOptions.jsonMapper)

        override fun getExecutionDetails(
            params: ProspectGetExecutionDetailsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ProspectGetExecutionDetailsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "prospects", "execution-details")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { getExecutionDetailsHandler.handle(it) }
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
