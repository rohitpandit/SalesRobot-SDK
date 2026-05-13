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
import com.salesrobot_docs.api.models.sequence.SequenceCreateAiVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceCreateSmartCommentVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesResponse
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.blocking.sequence.SaveService
import com.salesrobot_docs.api.services.blocking.sequence.SaveServiceImpl
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
class SequenceServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    SequenceService {

    private val withRawResponse: SequenceService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val save: SaveService by lazy { SaveServiceImpl(clientOptions) }

    override fun withRawResponse(): SequenceService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SequenceService =
        SequenceServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun save(): SaveService = save

    override fun createAiVariable(
        params: SequenceCreateAiVariableParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoString =
        // post /api/sequence/add_new_ai_variable
        withRawResponse().createAiVariable(params, requestOptions).parse()

    override fun createSmartCommentVariable(
        params: SequenceCreateSmartCommentVariableParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoString =
        // post /api/sequence/add_new_smart_comment_variable
        withRawResponse().createSmartCommentVariable(params, requestOptions).parse()

    override fun retrieveAiVariables(
        params: SequenceRetrieveAiVariablesParams,
        requestOptions: RequestOptions,
    ): SequenceRetrieveAiVariablesResponse =
        // get /api/sequence/ai_variable
        withRawResponse().retrieveAiVariables(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SequenceService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val save: SaveService.WithRawResponse by lazy {
            SaveServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SequenceService.WithRawResponse =
            SequenceServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun save(): SaveService.WithRawResponse = save

        private val createAiVariableHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun createAiVariable(
            params: SequenceCreateAiVariableParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoString> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sequence", "add_new_ai_variable")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createAiVariableHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val createSmartCommentVariableHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun createSmartCommentVariable(
            params: SequenceCreateSmartCommentVariableParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoString> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sequence", "add_new_smart_comment_variable")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createSmartCommentVariableHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveAiVariablesHandler: Handler<SequenceRetrieveAiVariablesResponse> =
            jsonHandler<SequenceRetrieveAiVariablesResponse>(clientOptions.jsonMapper)

        override fun retrieveAiVariables(
            params: SequenceRetrieveAiVariablesParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<SequenceRetrieveAiVariablesResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "sequence", "ai_variable")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
