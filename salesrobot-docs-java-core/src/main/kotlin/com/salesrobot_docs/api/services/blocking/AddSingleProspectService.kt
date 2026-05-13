// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.addsingleprospect.AddSingleProspectCreateParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.function.Consumer

/** Prospect management — add, update, delete, and query individual prospects */
interface AddSingleProspectService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AddSingleProspectService

    /** Add Single Prospect */
    fun create(params: AddSingleProspectCreateParams): BaseApiResponseDtoString =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: AddSingleProspectCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /**
     * A view of [AddSingleProspectService] that provides access to raw HTTP responses for each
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
        ): AddSingleProspectService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/add-single-prospect`, but is otherwise the
         * same as [AddSingleProspectService.create].
         */
        @MustBeClosed
        fun create(
            params: AddSingleProspectCreateParams
        ): HttpResponseFor<BaseApiResponseDtoString> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: AddSingleProspectCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>
    }
}
