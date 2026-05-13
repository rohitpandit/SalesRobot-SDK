// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.deletesingleprospect.DeleteSingleProspectDeleteParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.function.Consumer

/** Prospect management — add, update, delete, and query individual prospects */
interface DeleteSingleProspectService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): DeleteSingleProspectService

    /** Delete Single Prospect */
    fun delete(params: DeleteSingleProspectDeleteParams): BaseApiResponseDtoString =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: DeleteSingleProspectDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /**
     * A view of [DeleteSingleProspectService] that provides access to raw HTTP responses for each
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
        ): DeleteSingleProspectService.WithRawResponse

        /**
         * Returns a raw HTTP response for `delete /api/delete-single-prospect`, but is otherwise
         * the same as [DeleteSingleProspectService.delete].
         */
        @MustBeClosed
        fun delete(
            params: DeleteSingleProspectDeleteParams
        ): HttpResponseFor<BaseApiResponseDtoString> = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: DeleteSingleProspectDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>
    }
}
