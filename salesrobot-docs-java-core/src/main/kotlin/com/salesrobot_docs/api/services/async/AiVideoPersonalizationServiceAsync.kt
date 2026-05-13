// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationCreateVideoAvatarParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationCreateVideoAvatarResponse
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGenerateVideoSampleParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGenerateVideoSampleResponse
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGetVideoAvatarParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGetVideoAvatarResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
interface AiVideoPersonalizationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiVideoPersonalizationServiceAsync

    /** Create Video Avatar */
    fun createVideoAvatar(
        params: AiVideoPersonalizationCreateVideoAvatarParams
    ): CompletableFuture<AiVideoPersonalizationCreateVideoAvatarResponse> =
        createVideoAvatar(params, RequestOptions.none())

    /** @see createVideoAvatar */
    fun createVideoAvatar(
        params: AiVideoPersonalizationCreateVideoAvatarParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiVideoPersonalizationCreateVideoAvatarResponse>

    /** Generate Sample Video */
    fun generateVideoSample(
        params: AiVideoPersonalizationGenerateVideoSampleParams
    ): CompletableFuture<AiVideoPersonalizationGenerateVideoSampleResponse> =
        generateVideoSample(params, RequestOptions.none())

    /** @see generateVideoSample */
    fun generateVideoSample(
        params: AiVideoPersonalizationGenerateVideoSampleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiVideoPersonalizationGenerateVideoSampleResponse>

    /** Get Video Avatar */
    fun getVideoAvatar(
        params: AiVideoPersonalizationGetVideoAvatarParams
    ): CompletableFuture<AiVideoPersonalizationGetVideoAvatarResponse> =
        getVideoAvatar(params, RequestOptions.none())

    /** @see getVideoAvatar */
    fun getVideoAvatar(
        params: AiVideoPersonalizationGetVideoAvatarParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiVideoPersonalizationGetVideoAvatarResponse>

    /**
     * A view of [AiVideoPersonalizationServiceAsync] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AiVideoPersonalizationServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/ai-video-personalization/create-video-avatar`,
         * but is otherwise the same as [AiVideoPersonalizationServiceAsync.createVideoAvatar].
         */
        fun createVideoAvatar(
            params: AiVideoPersonalizationCreateVideoAvatarParams
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationCreateVideoAvatarResponse>> =
            createVideoAvatar(params, RequestOptions.none())

        /** @see createVideoAvatar */
        fun createVideoAvatar(
            params: AiVideoPersonalizationCreateVideoAvatarParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationCreateVideoAvatarResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /api/ai-video-personalization/generate-video-sample`, but is otherwise the same as
         * [AiVideoPersonalizationServiceAsync.generateVideoSample].
         */
        fun generateVideoSample(
            params: AiVideoPersonalizationGenerateVideoSampleParams
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationGenerateVideoSampleResponse>> =
            generateVideoSample(params, RequestOptions.none())

        /** @see generateVideoSample */
        fun generateVideoSample(
            params: AiVideoPersonalizationGenerateVideoSampleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationGenerateVideoSampleResponse>>

        /**
         * Returns a raw HTTP response for `get /api/ai-video-personalization/get-video-avatar`, but
         * is otherwise the same as [AiVideoPersonalizationServiceAsync.getVideoAvatar].
         */
        fun getVideoAvatar(
            params: AiVideoPersonalizationGetVideoAvatarParams
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationGetVideoAvatarResponse>> =
            getVideoAvatar(params, RequestOptions.none())

        /** @see getVideoAvatar */
        fun getVideoAvatar(
            params: AiVideoPersonalizationGetVideoAvatarParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiVideoPersonalizationGetVideoAvatarResponse>>
    }
}
