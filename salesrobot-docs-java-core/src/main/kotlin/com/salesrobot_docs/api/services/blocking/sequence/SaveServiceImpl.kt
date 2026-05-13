// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.sequence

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
import com.salesrobot_docs.api.models.sequence.save.SaveAddStepsParams
import com.salesrobot_docs.api.models.sequence.save.SaveAddStepsResponse
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
class SaveServiceImpl internal constructor(private val clientOptions: ClientOptions) : SaveService {

    private val withRawResponse: SaveService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): SaveService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SaveService =
        SaveServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun addSteps(
        params: SaveAddStepsParams,
        requestOptions: RequestOptions,
    ): SaveAddStepsResponse =
        // post /api/sequence/save/from-steps
        withRawResponse().addSteps(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SaveService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SaveService.WithRawResponse =
            SaveServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val addStepsHandler: Handler<SaveAddStepsResponse> =
            jsonHandler<SaveAddStepsResponse>(clientOptions.jsonMapper)

        override fun addSteps(
            params: SaveAddStepsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SaveAddStepsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sequence", "save", "from-steps")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
