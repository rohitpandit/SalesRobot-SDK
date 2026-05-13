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
import com.salesrobot_docs.api.core.http.parseable
import com.salesrobot_docs.api.core.prepare
import com.salesrobot_docs.api.models.campaigntimewisestats.CampaignTimeWiseStatListParams
import com.salesrobot_docs.api.models.campaigntimewisestats.CampaignTimeWiseStatListResponse
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
class CampaignTimeWiseStatServiceImpl
internal constructor(private val clientOptions: ClientOptions) : CampaignTimeWiseStatService {

    private val withRawResponse: CampaignTimeWiseStatService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): CampaignTimeWiseStatService.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): CampaignTimeWiseStatService =
        CampaignTimeWiseStatServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: CampaignTimeWiseStatListParams,
        requestOptions: RequestOptions,
    ): CampaignTimeWiseStatListResponse =
        // get /api/campaignTimeWiseStats
        withRawResponse().list(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        CampaignTimeWiseStatService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CampaignTimeWiseStatService.WithRawResponse =
            CampaignTimeWiseStatServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<CampaignTimeWiseStatListResponse> =
            jsonHandler<CampaignTimeWiseStatListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: CampaignTimeWiseStatListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<CampaignTimeWiseStatListResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaignTimeWiseStats")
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
    }
}
