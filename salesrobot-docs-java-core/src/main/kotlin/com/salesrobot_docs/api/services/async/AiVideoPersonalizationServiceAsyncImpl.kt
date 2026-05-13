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
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationCreateVideoAvatarParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationCreateVideoAvatarResponse
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGenerateVideoSampleParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGenerateVideoSampleResponse
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGetVideoAvatarParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGetVideoAvatarResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
class AiVideoPersonalizationServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) :
    AiVideoPersonalizationServiceAsync {

    private val withRawResponse: AiVideoPersonalizationServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): AiVideoPersonalizationServiceAsync.WithRawResponse =
        withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): AiVideoPersonalizationServiceAsync =
        AiVideoPersonalizationServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun createVideoAvatar(
        params: AiVideoPersonalizationCreateVideoAvatarParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiVideoPersonalizationCreateVideoAvatarResponse> =
        // post /api/ai-video-personalization/create-video-avatar
        withRawResponse().createVideoAvatar(params, requestOptions).thenApply { it.parse() }

    override fun generateVideoSample(
        params: AiVideoPersonalizationGenerateVideoSampleParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiVideoPersonalizationGenerateVideoSampleResponse> =
        // post /api/ai-video-personalization/generate-video-sample
        withRawResponse().generateVideoSample(params, requestOptions).thenApply { it.parse() }

    override fun getVideoAvatar(
        params: AiVideoPersonalizationGetVideoAvatarParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<AiVideoPersonalizationGetVideoAvatarResponse> =
        // get /api/ai-video-personalization/get-video-avatar
        withRawResponse().getVideoAvatar(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        AiVideoPersonalizationServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AiVideoPersonalizationServiceAsync.WithRawResponse =
            AiVideoPersonalizationServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createVideoAvatarHandler:
            Handler<AiVideoPersonalizationCreateVideoAvatarResponse> =
            jsonHandler<AiVideoPersonalizationCreateVideoAvatarResponse>(clientOptions.jsonMapper)

        override fun createVideoAvatar(
            params: AiVideoPersonalizationCreateVideoAvatarParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationCreateVideoAvatarResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "ai-video-personalization", "create-video-avatar")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { createVideoAvatarHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val generateVideoSampleHandler:
            Handler<AiVideoPersonalizationGenerateVideoSampleResponse> =
            jsonHandler<AiVideoPersonalizationGenerateVideoSampleResponse>(clientOptions.jsonMapper)

        override fun generateVideoSample(
            params: AiVideoPersonalizationGenerateVideoSampleParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationGenerateVideoSampleResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "ai-video-personalization", "generate-video-sample")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { generateVideoSampleHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val getVideoAvatarHandler: Handler<AiVideoPersonalizationGetVideoAvatarResponse> =
            jsonHandler<AiVideoPersonalizationGetVideoAvatarResponse>(clientOptions.jsonMapper)

        override fun getVideoAvatar(
            params: AiVideoPersonalizationGetVideoAvatarParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationGetVideoAvatarResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "ai-video-personalization", "get-video-avatar")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { getVideoAvatarHandler.handle(it) }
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
