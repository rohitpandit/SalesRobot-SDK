// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationCreateVoiceCloneResponse
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationDeleteVoiceCloneResponse
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageParams
import com.salesrobot_docs.api.models.aivoicepersonalization.AiVoicePersonalizationGenerateTestVoiceMessageResponse
import java.util.function.Consumer

/** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
interface AiVoicePersonalizationService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AiVoicePersonalizationService

    /** Create Voice Clone */
    fun createVoiceClone(
        params: AiVoicePersonalizationCreateVoiceCloneParams
    ): AiVoicePersonalizationCreateVoiceCloneResponse =
        createVoiceClone(params, RequestOptions.none())

    /** @see createVoiceClone */
    fun createVoiceClone(
        params: AiVoicePersonalizationCreateVoiceCloneParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiVoicePersonalizationCreateVoiceCloneResponse

    /** Delete Voice Clone */
    fun deleteVoiceClone(
        params: AiVoicePersonalizationDeleteVoiceCloneParams
    ): AiVoicePersonalizationDeleteVoiceCloneResponse =
        deleteVoiceClone(params, RequestOptions.none())

    /** @see deleteVoiceClone */
    fun deleteVoiceClone(
        params: AiVoicePersonalizationDeleteVoiceCloneParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiVoicePersonalizationDeleteVoiceCloneResponse

    /** Test Voice Clone */
    fun generateTestVoiceMessage(
        params: AiVoicePersonalizationGenerateTestVoiceMessageParams
    ): AiVoicePersonalizationGenerateTestVoiceMessageResponse =
        generateTestVoiceMessage(params, RequestOptions.none())

    /** @see generateTestVoiceMessage */
    fun generateTestVoiceMessage(
        params: AiVoicePersonalizationGenerateTestVoiceMessageParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AiVoicePersonalizationGenerateTestVoiceMessageResponse

    /**
     * A view of [AiVoicePersonalizationService] that provides access to raw HTTP responses for each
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
        ): AiVoicePersonalizationService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/ai-voice-personalization/create-voice-clone`,
         * but is otherwise the same as [AiVoicePersonalizationService.createVoiceClone].
         */
        @MustBeClosed
        fun createVoiceClone(
            params: AiVoicePersonalizationCreateVoiceCloneParams
        ): HttpResponseFor<AiVoicePersonalizationCreateVoiceCloneResponse> =
            createVoiceClone(params, RequestOptions.none())

        /** @see createVoiceClone */
        @MustBeClosed
        fun createVoiceClone(
            params: AiVoicePersonalizationCreateVoiceCloneParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiVoicePersonalizationCreateVoiceCloneResponse>

        /**
         * Returns a raw HTTP response for `delete
         * /api/ai-voice-personalization/delete-voice-clone`, but is otherwise the same as
         * [AiVoicePersonalizationService.deleteVoiceClone].
         */
        @MustBeClosed
        fun deleteVoiceClone(
            params: AiVoicePersonalizationDeleteVoiceCloneParams
        ): HttpResponseFor<AiVoicePersonalizationDeleteVoiceCloneResponse> =
            deleteVoiceClone(params, RequestOptions.none())

        /** @see deleteVoiceClone */
        @MustBeClosed
        fun deleteVoiceClone(
            params: AiVoicePersonalizationDeleteVoiceCloneParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiVoicePersonalizationDeleteVoiceCloneResponse>

        /**
         * Returns a raw HTTP response for `post
         * /api/ai-voice-personalization/generate-test-voice-message`, but is otherwise the same as
         * [AiVoicePersonalizationService.generateTestVoiceMessage].
         */
        @MustBeClosed
        fun generateTestVoiceMessage(
            params: AiVoicePersonalizationGenerateTestVoiceMessageParams
        ): HttpResponseFor<AiVoicePersonalizationGenerateTestVoiceMessageResponse> =
            generateTestVoiceMessage(params, RequestOptions.none())

        /** @see generateTestVoiceMessage */
        @MustBeClosed
        fun generateTestVoiceMessage(
            params: AiVoicePersonalizationGenerateTestVoiceMessageParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<AiVoicePersonalizationGenerateTestVoiceMessageResponse>
    }
}
