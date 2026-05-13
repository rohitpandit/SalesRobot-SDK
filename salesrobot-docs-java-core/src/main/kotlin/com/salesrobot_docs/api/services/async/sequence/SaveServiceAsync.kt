// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.sequence

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.sequence.save.SaveAddStepsParams
import com.salesrobot_docs.api.models.sequence.save.SaveAddStepsResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
interface SaveServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SaveServiceAsync

    /** Add Sequence Steps */
    fun addSteps(params: SaveAddStepsParams): CompletableFuture<SaveAddStepsResponse> =
        addSteps(params, RequestOptions.none())

    /** @see addSteps */
    fun addSteps(
        params: SaveAddStepsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SaveAddStepsResponse>

    /** A view of [SaveServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): SaveServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/sequence/save/from-steps`, but is otherwise
         * the same as [SaveServiceAsync.addSteps].
         */
        fun addSteps(
            params: SaveAddStepsParams
        ): CompletableFuture<HttpResponseFor<SaveAddStepsResponse>> =
            addSteps(params, RequestOptions.none())

        /** @see addSteps */
        fun addSteps(
            params: SaveAddStepsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SaveAddStepsResponse>>
    }
}
