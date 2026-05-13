// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.sequence.SequenceCreateAiVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceCreateSmartCommentVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesResponse
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.blocking.sequence.SaveService
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
interface SequenceService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SequenceService

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun save(): SaveService

    /** Create AI Variable */
    fun createAiVariable(params: SequenceCreateAiVariableParams): BaseApiResponseDtoString =
        createAiVariable(params, RequestOptions.none())

    /** @see createAiVariable */
    fun createAiVariable(
        params: SequenceCreateAiVariableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** Create Smart Comment Variable */
    fun createSmartCommentVariable(
        params: SequenceCreateSmartCommentVariableParams
    ): BaseApiResponseDtoString = createSmartCommentVariable(params, RequestOptions.none())

    /** @see createSmartCommentVariable */
    fun createSmartCommentVariable(
        params: SequenceCreateSmartCommentVariableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** Retrieve AI Variables */
    fun retrieveAiVariables(
        params: SequenceRetrieveAiVariablesParams
    ): SequenceRetrieveAiVariablesResponse = retrieveAiVariables(params, RequestOptions.none())

    /** @see retrieveAiVariables */
    fun retrieveAiVariables(
        params: SequenceRetrieveAiVariablesParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SequenceRetrieveAiVariablesResponse

    /** A view of [SequenceService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): SequenceService.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun save(): SaveService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/sequence/add_new_ai_variable`, but is
         * otherwise the same as [SequenceService.createAiVariable].
         */
        @MustBeClosed
        fun createAiVariable(
            params: SequenceCreateAiVariableParams
        ): HttpResponseFor<BaseApiResponseDtoString> =
            createAiVariable(params, RequestOptions.none())

        /** @see createAiVariable */
        @MustBeClosed
        fun createAiVariable(
            params: SequenceCreateAiVariableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>

        /**
         * Returns a raw HTTP response for `post /api/sequence/add_new_smart_comment_variable`, but
         * is otherwise the same as [SequenceService.createSmartCommentVariable].
         */
        @MustBeClosed
        fun createSmartCommentVariable(
            params: SequenceCreateSmartCommentVariableParams
        ): HttpResponseFor<BaseApiResponseDtoString> =
            createSmartCommentVariable(params, RequestOptions.none())

        /** @see createSmartCommentVariable */
        @MustBeClosed
        fun createSmartCommentVariable(
            params: SequenceCreateSmartCommentVariableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>

        /**
         * Returns a raw HTTP response for `get /api/sequence/ai_variable`, but is otherwise the
         * same as [SequenceService.retrieveAiVariables].
         */
        @MustBeClosed
        fun retrieveAiVariables(
            params: SequenceRetrieveAiVariablesParams
        ): HttpResponseFor<SequenceRetrieveAiVariablesResponse> =
            retrieveAiVariables(params, RequestOptions.none())

        /** @see retrieveAiVariables */
        @MustBeClosed
        fun retrieveAiVariables(
            params: SequenceRetrieveAiVariablesParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SequenceRetrieveAiVariablesResponse>
    }
}
