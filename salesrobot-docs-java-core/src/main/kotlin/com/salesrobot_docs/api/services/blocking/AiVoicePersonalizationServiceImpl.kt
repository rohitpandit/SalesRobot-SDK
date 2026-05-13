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
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneResponse
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneResponse
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageResponse
import java.util.function.Consumer

/** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
class AiVoicePersonalizationServiceImpl
internal constructor(private val clientOptions: ClientOptions) : AiVoicePersonalizationService {

    private val withRawResponse: AiVoicePersonalizationService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AiVoicePersonalizationService.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): AiVoicePersonalizationService =
        AiVoicePersonalizationServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun createVoiceClone(
        params: AiVoicePersonalizationCreateVoiceCloneParams,
        requestOptions: RequestOptions,
    ): AiVoicePersonalizationCreateVoiceCloneResponse =
        // post /api/ai-voice-personalization/create-voice-clone
        withRawResponse().createVoiceClone(params, requestOptions).parse()

    override fun deleteVoiceClone(
        params: AiVoicePersonalizationDeleteVoiceCloneParams,
        requestOptions: RequestOptions,
    ): AiVoicePersonalizationDeleteVoiceCloneResponse =
        // delete /api/ai-voice-personalization/delete-voice-clone
        withRawResponse().deleteVoiceClone(params, requestOptions).parse()

    override fun generateTestVoiceMessage(
        params: AiVoicePersonalizationGenerateTestVoiceMessageParams,
        requestOptions: RequestOptions,
    ): AiVoicePersonalizationGenerateTestVoiceMessageResponse =
        // post /api/ai-voice-personalization/generate-test-voice-message
        withRawResponse().generateTestVoiceMessage(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AiVoicePersonalizationService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AiVoicePersonalizationService.WithRawResponse =
            AiVoicePersonalizationServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createVoiceCloneHandler:
            Handler<AiVoicePersonalizationCreateVoiceCloneResponse> =
            jsonHandler<AiVoicePersonalizationCreateVoiceCloneResponse>(clientOptions.jsonMapper)

        override fun createVoiceClone(
            params: AiVoicePersonalizationCreateVoiceCloneParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AiVoicePersonalizationCreateVoiceCloneResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "ai-voice-personalization", "create-voice-clone")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createVoiceCloneHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val deleteVoiceCloneHandler:
            Handler<AiVoicePersonalizationDeleteVoiceCloneResponse> =
            jsonHandler<AiVoicePersonalizationDeleteVoiceCloneResponse>(clientOptions.jsonMapper)

        override fun deleteVoiceClone(
            params: AiVoicePersonalizationDeleteVoiceCloneParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AiVoicePersonalizationDeleteVoiceCloneResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "ai-voice-personalization", "delete-voice-clone")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { deleteVoiceCloneHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val generateTestVoiceMessageHandler:
            Handler<AiVoicePersonalizationGenerateTestVoiceMessageResponse> =
            jsonHandler<AiVoicePersonalizationGenerateTestVoiceMessageResponse>(
                clientOptions.jsonMapper
            )

        override fun generateTestVoiceMessage(
            params: AiVoicePersonalizationGenerateTestVoiceMessageParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<AiVoicePersonalizationGenerateTestVoiceMessageResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "api",
                        "ai-voice-personalization",
                        "generate-test-voice-message",
                    )
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { generateTestVoiceMessageHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
