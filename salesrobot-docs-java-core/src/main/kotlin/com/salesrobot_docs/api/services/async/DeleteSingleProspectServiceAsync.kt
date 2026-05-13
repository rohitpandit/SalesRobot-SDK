// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.deletesingleprospect.DeleteSingleProspectDeleteParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Prospect management — add, update, delete, and query individual prospects */
interface DeleteSingleProspectServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): DeleteSingleProspectServiceAsync

    /** Delete Single Prospect */
    fun delete(
        params: DeleteSingleProspectDeleteParams
    ): CompletableFuture<BaseApiResponseDtoString> = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: DeleteSingleProspectDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /**
     * A view of [DeleteSingleProspectServiceAsync] that provides access to raw HTTP responses for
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
        ): DeleteSingleProspectServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `delete /api/delete-single-prospect`, but is otherwise
         * the same as [DeleteSingleProspectServiceAsync.delete].
         */
        fun delete(
            params: DeleteSingleProspectDeleteParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: DeleteSingleProspectDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>
    }
}
