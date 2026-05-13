// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneResponse
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneResponse
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
interface AiVoicePersonalizationServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiVoicePersonalizationServiceAsync

    /** Create Voice Clone */
    fun createVoiceClone(
        params: AiVoicePersonalizationCreateVoiceCloneParams
    ): CompletableFuture<AiVoicePersonalizationCreateVoiceCloneResponse> =
        createVoiceClone(params, RequestOptions.none())

    /** @see createVoiceClone */
    fun createVoiceClone(
        params: AiVoicePersonalizationCreateVoiceCloneParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiVoicePersonalizationCreateVoiceCloneResponse>

    /** Delete Voice Clone */
    fun deleteVoiceClone(
        params: AiVoicePersonalizationDeleteVoiceCloneParams
    ): CompletableFuture<AiVoicePersonalizationDeleteVoiceCloneResponse> =
        deleteVoiceClone(params, RequestOptions.none())

    /** @see deleteVoiceClone */
    fun deleteVoiceClone(
        params: AiVoicePersonalizationDeleteVoiceCloneParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiVoicePersonalizationDeleteVoiceCloneResponse>

    /** Test Voice Clone */
    fun generateTestVoiceMessage(
        params: AiVoicePersonalizationGenerateTestVoiceMessageParams
    ): CompletableFuture<AiVoicePersonalizationGenerateTestVoiceMessageResponse> =
        generateTestVoiceMessage(params, RequestOptions.none())

    /** @see generateTestVoiceMessage */
    fun generateTestVoiceMessage(
        params: AiVoicePersonalizationGenerateTestVoiceMessageParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<AiVoicePersonalizationGenerateTestVoiceMessageResponse>

    /**
     * A view of [AiVoicePersonalizationServiceAsync] that provides access to raw HTTP responses for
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
        ): AiVoicePersonalizationServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/ai-voice-personalization/create-voice-clone`,
         * but is otherwise the same as [AiVoicePersonalizationServiceAsync.createVoiceClone].
         */
        fun createVoiceClone(
            params: AiVoicePersonalizationCreateVoiceCloneParams
        ): CompletableFuture<HttpResponseFor<AiVoicePersonalizationCreateVoiceCloneResponse>> =
            createVoiceClone(params, RequestOptions.none())

        /** @see createVoiceClone */
        fun createVoiceClone(
            params: AiVoicePersonalizationCreateVoiceCloneParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiVoicePersonalizationCreateVoiceCloneResponse>>

        /**
         * Returns a raw HTTP response for `delete
         * /api/ai-voice-personalization/delete-voice-clone`, but is otherwise the same as
         * [AiVoicePersonalizationServiceAsync.deleteVoiceClone].
         */
        fun deleteVoiceClone(
            params: AiVoicePersonalizationDeleteVoiceCloneParams
        ): CompletableFuture<HttpResponseFor<AiVoicePersonalizationDeleteVoiceCloneResponse>> =
            deleteVoiceClone(params, RequestOptions.none())

        /** @see deleteVoiceClone */
        fun deleteVoiceClone(
            params: AiVoicePersonalizationDeleteVoiceCloneParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<AiVoicePersonalizationDeleteVoiceCloneResponse>>

        /**
         * Returns a raw HTTP response for `post
         * /api/ai-voice-personalization/generate-test-voice-message`, but is otherwise the same as
         * [AiVoicePersonalizationServiceAsync.generateTestVoiceMessage].
         */
        fun generateTestVoiceMessage(
            params: AiVoicePersonalizationGenerateTestVoiceMessageParams
        ): CompletableFuture<
            HttpResponseFor<AiVoicePersonalizationGenerateTestVoiceMessageResponse>
        > = generateTestVoiceMessage(params, RequestOptions.none())

        /** @see generateTestVoiceMessage */
        fun generateTestVoiceMessage(
            params: AiVoicePersonalizationGenerateTestVoiceMessageParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<
            HttpResponseFor<AiVoicePersonalizationGenerateTestVoiceMessageResponse>
        >
    }
}
