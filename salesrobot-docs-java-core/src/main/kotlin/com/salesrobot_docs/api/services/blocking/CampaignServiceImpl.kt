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
import com.salesrobot_docs.api.models.campaigns.CampaignCreateParams
import com.salesrobot_docs.api.models.campaigns.CampaignDeleteProspectsParams
import com.salesrobot_docs.api.models.campaigns.CampaignGetStatsParams
import com.salesrobot_docs.api.models.campaigns.CampaignGetStatsResponse
import com.salesrobot_docs.api.models.campaigns.CampaignListParams
import com.salesrobot_docs.api.models.campaigns.CampaignPauseForProspectParams
import com.salesrobot_docs.api.models.campaigns.CampaignPauseResumeParams
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.blocking.campaigns.ProspectService
import com.salesrobot_docs.api.services.blocking.campaigns.ProspectServiceImpl
import com.salesrobot_docs.api.services.blocking.campaigns.SettingService
import com.salesrobot_docs.api.services.blocking.campaigns.SettingServiceImpl
import java.util.function.Consumer

class CampaignServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    CampaignService {

    private val withRawResponse: CampaignService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val settings: SettingService by lazy { SettingServiceImpl(clientOptions) }

    private val prospects: ProspectService by lazy { ProspectServiceImpl(clientOptions) }

    override fun withRawResponse(): CampaignService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): CampaignService =
        CampaignServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun settings(): SettingService = settings

    /** Prospect management — add, update, delete, and query individual prospects */
    override fun prospects(): ProspectService = prospects

    override fun create(
        params: CampaignCreateParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoString =
        // post /api/campaign
        withRawResponse().create(params, requestOptions).parse()

    override fun list(
        params: CampaignListParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoPagenation =
        // get /api/campaigns
        withRawResponse().list(params, requestOptions).parse()

    override fun deleteProspects(
        params: CampaignDeleteProspectsParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoString =
        // post /api/campaign/deleteMultiple
        withRawResponse().deleteProspects(params, requestOptions).parse()

    override fun getStats(
        params: CampaignGetStatsParams,
        requestOptions: RequestOptions,
    ): CampaignGetStatsResponse =
        // post /api/campaign/stats
        withRawResponse().getStats(params, requestOptions).parse()

    override fun pauseForProspect(
        params: CampaignPauseForProspectParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoString =
        // post /api/campaign/pauseForProspect
        withRawResponse().pauseForProspect(params, requestOptions).parse()

    override fun pauseResume(
        params: CampaignPauseResumeParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoString =
        // post /api/campaign/pause
        withRawResponse().pauseResume(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CampaignService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val settings: SettingService.WithRawResponse by lazy {
            SettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val prospects: ProspectService.WithRawResponse by lazy {
            ProspectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CampaignService.WithRawResponse =
            CampaignServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun settings(): SettingService.WithRawResponse = settings

        /** Prospect management — add, update, delete, and query individual prospects */
        override fun prospects(): ProspectService.WithRawResponse = prospects

        private val createHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun create(
            params: CampaignCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoString> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<BaseApiResponseDtoPagenation> =
            jsonHandler<BaseApiResponseDtoPagenation>(clientOptions.jsonMapper)

        override fun list(
            params: CampaignListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoPagenation> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaigns")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val deleteProspectsHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun deleteProspects(
            params: CampaignDeleteProspectsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoString> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "deleteMultiple")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { deleteProspectsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val getStatsHandler: Handler<CampaignGetStatsResponse> =
            jsonHandler<CampaignGetStatsResponse>(clientOptions.jsonMapper)

        override fun getStats(
            params: CampaignGetStatsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CampaignGetStatsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "stats")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getStatsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val pauseForProspectHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun pauseForProspect(
            params: CampaignPauseForProspectParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoString> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "pauseForProspect")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { pauseForProspectHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val pauseResumeHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun pauseResume(
            params: CampaignPauseResumeParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoString> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "pause")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
