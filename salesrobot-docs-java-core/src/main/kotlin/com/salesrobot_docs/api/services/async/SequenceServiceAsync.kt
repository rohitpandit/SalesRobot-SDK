// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.sequence.SequenceCreateAiVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceCreateSmartCommentVariableParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesParams
import com.salesrobot_docs.api.models.sequence.SequenceRetrieveAiVariablesResponse
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.async.sequence.SaveServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
interface SequenceServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SequenceServiceAsync

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun save(): SaveServiceAsync

    /** Create AI Variable */
    fun createAiVariable(
        params: SequenceCreateAiVariableParams
    ): CompletableFuture<BaseApiResponseDtoString> = createAiVariable(params, RequestOptions.none())

    /** @see createAiVariable */
    fun createAiVariable(
        params: SequenceCreateAiVariableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /** Create Smart Comment Variable */
    fun createSmartCommentVariable(
        params: SequenceCreateSmartCommentVariableParams
    ): CompletableFuture<BaseApiResponseDtoString> =
        createSmartCommentVariable(params, RequestOptions.none())

    /** @see createSmartCommentVariable */
    fun createSmartCommentVariable(
        params: SequenceCreateSmartCommentVariableParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /** Retrieve AI Variables */
    fun retrieveAiVariables(
        params: SequenceRetrieveAiVariablesParams
    ): CompletableFuture<SequenceRetrieveAiVariablesResponse> =
        retrieveAiVariables(params, RequestOptions.none())

    /** @see retrieveAiVariables */
    fun retrieveAiVariables(
        params: SequenceRetrieveAiVariablesParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SequenceRetrieveAiVariablesResponse>

    /**
     * A view of [SequenceServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SequenceServiceAsync.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun save(): SaveServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/sequence/add_new_ai_variable`, but is
         * otherwise the same as [SequenceServiceAsync.createAiVariable].
         */
        fun createAiVariable(
            params: SequenceCreateAiVariableParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            createAiVariable(params, RequestOptions.none())

        /** @see createAiVariable */
        fun createAiVariable(
            params: SequenceCreateAiVariableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>

        /**
         * Returns a raw HTTP response for `post /api/sequence/add_new_smart_comment_variable`, but
         * is otherwise the same as [SequenceServiceAsync.createSmartCommentVariable].
         */
        fun createSmartCommentVariable(
            params: SequenceCreateSmartCommentVariableParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            createSmartCommentVariable(params, RequestOptions.none())

        /** @see createSmartCommentVariable */
        fun createSmartCommentVariable(
            params: SequenceCreateSmartCommentVariableParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>

        /**
         * Returns a raw HTTP response for `get /api/sequence/ai_variable`, but is otherwise the
         * same as [SequenceServiceAsync.retrieveAiVariables].
         */
        fun retrieveAiVariables(
            params: SequenceRetrieveAiVariablesParams
        ): CompletableFuture<HttpResponseFor<SequenceRetrieveAiVariablesResponse>> =
            retrieveAiVariables(params, RequestOptions.none())

        /** @see retrieveAiVariables */
        fun retrieveAiVariables(
            params: SequenceRetrieveAiVariablesParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SequenceRetrieveAiVariablesResponse>>
    }
}
