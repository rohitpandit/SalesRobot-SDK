// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.blacklist.BlacklistCopyFromAccountParams
import com.salesrobot_docs.api.models.blacklist.BlacklistUpdateParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.function.Consumer

/** Account settings — blacklist, schedule, quota, and pending invite management */
interface BlacklistService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BlacklistService

    /** Blacklist Update */
    fun update(params: BlacklistUpdateParams): BaseApiResponseDtoString =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BlacklistUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** Copy Blacklist From Another LinkedIn Account */
    fun copyFromAccount(params: BlacklistCopyFromAccountParams): BaseApiResponseDtoString =
        copyFromAccount(params, RequestOptions.none())

    /** @see copyFromAccount */
    fun copyFromAccount(
        params: BlacklistCopyFromAccountParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** A view of [BlacklistService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): BlacklistService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/blacklist/update`, but is otherwise the same
         * as [BlacklistService.update].
         */
        @MustBeClosed
        fun update(params: BlacklistUpdateParams): HttpResponseFor<BaseApiResponseDtoString> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: BlacklistUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>

        /**
         * Returns a raw HTTP response for `post /api/blacklist/copy_from_account`, but is otherwise
         * the same as [BlacklistService.copyFromAccount].
         */
        @MustBeClosed
        fun copyFromAccount(
            params: BlacklistCopyFromAccountParams
        ): HttpResponseFor<BaseApiResponseDtoString> =
            copyFromAccount(params, RequestOptions.none())

        /** @see copyFromAccount */
        @MustBeClosed
        fun copyFromAccount(
            params: BlacklistCopyFromAccountParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>
    }
}
