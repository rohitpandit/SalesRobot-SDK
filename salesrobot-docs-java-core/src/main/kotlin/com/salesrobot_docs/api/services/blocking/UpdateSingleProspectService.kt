// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.models.updatesingleprospect.UpdateSingleProspectUpdateParams
import java.util.function.Consumer

/** Prospect management — add, update, delete, and query individual prospects */
interface UpdateSingleProspectService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): UpdateSingleProspectService

    /** Update Single Prospect */
    fun update(params: UpdateSingleProspectUpdateParams): BaseApiResponseDtoString =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: UpdateSingleProspectUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /**
     * A view of [UpdateSingleProspectService] that provides access to raw HTTP responses for each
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
        ): UpdateSingleProspectService.WithRawResponse

        /**
         * Returns a raw HTTP response for `put /api/update-single-prospect`, but is otherwise the
         * same as [UpdateSingleProspectService.update].
         */
        @MustBeClosed
        fun update(
            params: UpdateSingleProspectUpdateParams
        ): HttpResponseFor<BaseApiResponseDtoString> = update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: UpdateSingleProspectUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>
    }
}
