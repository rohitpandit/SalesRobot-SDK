// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.campaigns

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
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectGetExecutionDetailsParams
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectGetExecutionDetailsResponse
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectListParams
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import java.util.function.Consumer

/** Prospect management — add, update, delete, and query individual prospects */
class ProspectServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ProspectService {

    private val withRawResponse: ProspectService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): ProspectService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProspectService =
        ProspectServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: ProspectListParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoPagenation =
        // get /api/campaign/prospects
        withRawResponse().list(params, requestOptions).parse()

    override fun getExecutionDetails(
        params: ProspectGetExecutionDetailsParams,
        requestOptions: RequestOptions,
    ): ProspectGetExecutionDetailsResponse =
        // get /api/campaign/prospects/execution-details
        withRawResponse().getExecutionDetails(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ProspectService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ProspectService.WithRawResponse =
            ProspectServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<BaseApiResponseDtoPagenation> =
            jsonHandler<BaseApiResponseDtoPagenation>(clientOptions.jsonMapper)

        override fun list(
            params: ProspectListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoPagenation> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "prospects")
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

        private val getExecutionDetailsHandler: Handler<ProspectGetExecutionDetailsResponse> =
            jsonHandler<ProspectGetExecutionDetailsResponse>(clientOptions.jsonMapper)

        override fun getExecutionDetails(
            params: ProspectGetExecutionDetailsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProspectGetExecutionDetailsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "campaign", "prospects", "execution-details")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
