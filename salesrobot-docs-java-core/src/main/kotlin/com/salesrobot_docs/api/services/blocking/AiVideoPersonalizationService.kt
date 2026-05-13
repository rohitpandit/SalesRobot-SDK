// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationCreateVideoAvatarParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationCreateVideoAvatarResponse
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGenerateVideoSampleParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGenerateVideoSampleResponse
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGetVideoAvatarParams
import com.salesrobot_docs.api.models.aivideopersonalization.AiVideoPersonalizationGetVideoAvatarResponse
import java.util.function.Consumer

/** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
interface AiVideoPersonalizationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiVideoPersonalizationService

    /** Create Video Avatar */
    fun createVideoAvatar(
        params: AiVideoPersonalizationCreateVideoAvatarParams
    ): AiVideoPersonalizationCreateVideoAvatarResponse =
        createVideoAvatar(params, RequestOptions.none())

    /** @see createVideoAvatar */
    fun createVideoAvatar(
        params: AiVideoPersonalizationCreateVideoAvatarParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiVideoPersonalizationCreateVideoAvatarResponse

    /** Generate Sample Video */
    fun generateVideoSample(
        params: AiVideoPersonalizationGenerateVideoSampleParams
    ): AiVideoPersonalizationGenerateVideoSampleResponse =
        generateVideoSample(params, RequestOptions.none())

    /** @see generateVideoSample */
    fun generateVideoSample(
        params: AiVideoPersonalizationGenerateVideoSampleParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiVideoPersonalizationGenerateVideoSampleResponse

    /** Get Video Avatar */
    fun getVideoAvatar(
        params: AiVideoPersonalizationGetVideoAvatarParams
    ): AiVideoPersonalizationGetVideoAvatarResponse = getVideoAvatar(params, RequestOptions.none())

    /** @see getVideoAvatar */
    fun getVideoAvatar(
        params: AiVideoPersonalizationGetVideoAvatarParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiVideoPersonalizationGetVideoAvatarResponse

    /**
     * A view of [AiVideoPersonalizationService] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AiVideoPersonalizationService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/ai-video-personalization/create-video-avatar`,
         * but is otherwise the same as [AiVideoPersonalizationService.createVideoAvatar].
         */
        @MustBeClosed
        fun createVideoAvatar(
            params: AiVideoPersonalizationCreateVideoAvatarParams
        ): HttpResponseFor<AiVideoPersonalizationCreateVideoAvatarResponse> =
            createVideoAvatar(params, RequestOptions.none())

        /** @see createVideoAvatar */
        @MustBeClosed
        fun createVideoAvatar(
            params: AiVideoPersonalizationCreateVideoAvatarParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiVideoPersonalizationCreateVideoAvatarResponse>

        /**
         * Returns a raw HTTP response for `post
         * /api/ai-video-personalization/generate-video-sample`, but is otherwise the same as
         * [AiVideoPersonalizationService.generateVideoSample].
         */
        @MustBeClosed
        fun generateVideoSample(
            params: AiVideoPersonalizationGenerateVideoSampleParams
        ): HttpResponseFor<AiVideoPersonalizationGenerateVideoSampleResponse> =
            generateVideoSample(params, RequestOptions.none())

        /** @see generateVideoSample */
        @MustBeClosed
        fun generateVideoSample(
            params: AiVideoPersonalizationGenerateVideoSampleParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiVideoPersonalizationGenerateVideoSampleResponse>

        /**
         * Returns a raw HTTP response for `get /api/ai-video-personalization/get-video-avatar`, but
         * is otherwise the same as [AiVideoPersonalizationService.getVideoAvatar].
         */
        @MustBeClosed
        fun getVideoAvatar(
            params: AiVideoPersonalizationGetVideoAvatarParams
        ): HttpResponseFor<AiVideoPersonalizationGetVideoAvatarResponse> =
            getVideoAvatar(params, RequestOptions.none())

        /** @see getVideoAvatar */
        @MustBeClosed
        fun getVideoAvatar(
            params: AiVideoPersonalizationGetVideoAvatarParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiVideoPersonalizationGetVideoAvatarResponse>
    }
}
