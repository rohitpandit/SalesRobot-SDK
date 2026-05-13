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
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneResponse
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneResponse
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
class AiVoicePersonalizationServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) :
    AiVoicePersonalizationServiceAsync {

    private val withRawResponse: AiVoicePersonalizationServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AiVoicePersonalizationServiceAsync.WithRawResponse =
        withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): AiVoicePersonalizationServiceAsync =
        AiVoicePersonalizationServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun createVoiceClone(
        params: AiVoicePersonalizationCreateVoiceCloneParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiVoicePersonalizationCreateVoiceCloneResponse> =
        // post /api/ai-voice-personalization/create-voice-clone
        withRawResponse().createVoiceClone(params, requestOptions).thenApply { it.parse() }

    override fun deleteVoiceClone(
        params: AiVoicePersonalizationDeleteVoiceCloneParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiVoicePersonalizationDeleteVoiceCloneResponse> =
        // delete /api/ai-voice-personalization/delete-voice-clone
        withRawResponse().deleteVoiceClone(params, requestOptions).thenApply { it.parse() }

    override fun generateTestVoiceMessage(
        params: AiVoicePersonalizationGenerateTestVoiceMessageParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiVoicePersonalizationGenerateTestVoiceMessageResponse> =
        // post /api/ai-voice-personalization/generate-test-voice-message
        withRawResponse().generateTestVoiceMessage(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AiVoicePersonalizationServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AiVoicePersonalizationServiceAsync.WithRawResponse =
            AiVoicePersonalizationServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createVoiceCloneHandler:
            Handler<AiVoicePersonalizationCreateVoiceCloneResponse> =
            jsonHandler<AiVoicePersonalizationCreateVoiceCloneResponse>(clientOptions.jsonMapper)

        override fun createVoiceClone(
            params: AiVoicePersonalizationCreateVoiceCloneParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AiVoicePersonalizationCreateVoiceCloneResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "ai-voice-personalization", "create-voice-clone")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createVoiceCloneHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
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
        ): CompletableFuture<HttpResponseFor<AiVoicePersonalizationDeleteVoiceCloneResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "ai-voice-personalization", "delete-voice-clone")
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { deleteVoiceCloneHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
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
        ): CompletableFuture<
            HttpResponseFor<AiVoicePersonalizationGenerateTestVoiceMessageResponse>
        > {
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
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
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
}
