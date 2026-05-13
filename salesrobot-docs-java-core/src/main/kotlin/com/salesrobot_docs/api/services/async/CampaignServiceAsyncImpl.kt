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
import com.salesrobot_docs.api.models.campaigns.CampaignCreateParams
import com.salesrobot_docs.api.models.campaigns.CampaignDeleteProspectsParams
import com.salesrobot_docs.api.models.campaigns.CampaignGetStatsParams
import com.salesrobot_docs.api.models.campaigns.CampaignGetStatsResponse
import com.salesrobot_docs.api.models.campaigns.CampaignListParams
import com.salesrobot_docs.api.models.campaigns.CampaignPauseForProspectParams
import com.salesrobot_docs.api.models.campaigns.CampaignPauseResumeParams
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.async.campaigns.ProspectServiceAsync
import com.salesrobot_docs.api.services.async.campaigns.ProspectServiceAsyncImpl
import com.salesrobot_docs.api.services.async.campaigns.SettingServiceAsync
import com.salesrobot_docs.api.services.async.campaigns.SettingServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class CampaignServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    CampaignServiceAsync {

    private val withRawResponse: CampaignServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val settings: SettingServiceAsync by lazy { SettingServiceAsyncImpl(clientOptions) }

    private val prospects: ProspectServiceAsync by lazy { ProspectServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): CampaignServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): CampaignServiceAsync =
        CampaignServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun settings(): SettingServiceAsync = settings

    /** Prospect management — add, update, delete, and query individual prospects */
    override fun prospects(): ProspectServiceAsync = prospects

    override fun create(
        params: CampaignCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoString> =
        // post /api/campaign
        withRawResponse().create(params, requestOptions).thenApply { it.parse() }

    override fun list(
        params: CampaignListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoPagenation> =
        // get /api/campaigns
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun deleteProspects(
        params: CampaignDeleteProspectsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoString> =
        // post /api/campaign/deleteMultiple
        withRawResponse().deleteProspects(params, requestOptions).thenApply { it.parse() }

    override fun getStats(
        params: CampaignGetStatsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<CampaignGetStatsResponse> =
        // post /api/campaign/stats
        withRawResponse().getStats(params, requestOptions).thenApply { it.parse() }

    override fun pauseForProspect(
        params: CampaignPauseForProspectParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoString> =
        // post /api/campaign/pauseForProspect
        withRawResponse().pauseForProspect(params, requestOptions).thenApply { it.parse() }

    override fun pauseResume(
        params: CampaignPauseResumeParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoString> =
        // post /api/campaign/pause
        withRawResponse().pauseResume(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CampaignServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val settings: SettingServiceAsync.WithRawResponse by lazy {
            SettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val prospects: ProspectServiceAsync.WithRawResponse by lazy {
            ProspectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CampaignServiceAsync.WithRawResponse =
            CampaignServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun settings(): SettingServiceAsync.WithRawResponse = settings

        /** Prospect management — add, update, delete, and query individual prospects */
        override fun prospects(): ProspectServiceAsync.WithRawResponse = prospects

        private val createHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun create(
            params: CampaignCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val listHandler: Handler<BaseApiResponseDtoPagenation> =
            jsonHandler<BaseApiResponseDtoPagenation>(clientOptions.jsonMapper)

        override fun list(
            params: CampaignListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoPagenation>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaigns")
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

        private val deleteProspectsHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun deleteProspects(
            params: CampaignDeleteProspectsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "deleteMultiple")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { deleteProspectsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val getStatsHandler: Handler<CampaignGetStatsResponse> =
            jsonHandler<CampaignGetStatsResponse>(clientOptions.jsonMapper)

        override fun getStats(
            params: CampaignGetStatsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CampaignGetStatsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "stats")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { getStatsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val pauseForProspectHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun pauseForProspect(
            params: CampaignPauseForProspectParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "pauseForProspect")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { pauseForProspectHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val pauseResumeHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun pauseResume(
            params: CampaignPauseResumeParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "pause")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { pauseResumeHandler.handle(it) }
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
