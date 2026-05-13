// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.models.updatesingleprospect.UpdateSingleProspectUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Prospect management — add, update, delete, and query individual prospects */
interface UpdateSingleProspectServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UpdateSingleProspectServiceAsync

    /** Update Single Prospect */
    fun update(
        params: UpdateSingleProspectUpdateParams
    ): CompletableFuture<BaseApiResponseDtoString> = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: UpdateSingleProspectUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /**
     * A view of [UpdateSingleProspectServiceAsync] that provides access to raw HTTP responses for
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
        ): UpdateSingleProspectServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `put /api/update-single-prospect`, but is otherwise the
         * same as [UpdateSingleProspectServiceAsync.update].
         */
        fun update(
            params: UpdateSingleProspectUpdateParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: UpdateSingleProspectUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>
    }
}
