// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.start.StartCreateParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
interface StartServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): StartServiceAsync

    /** Start Campaign */
    fun create(params: StartCreateParams): CompletableFuture<BaseApiResponseDtoString> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: StartCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /** A view of [StartServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): StartServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/start`, but is otherwise the same as
         * [StartServiceAsync.create].
         */
        fun create(
            params: StartCreateParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: StartCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>
    }
}
