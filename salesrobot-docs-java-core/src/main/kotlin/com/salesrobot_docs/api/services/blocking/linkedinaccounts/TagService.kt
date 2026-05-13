// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.linkedinaccounts

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.linkedinaccounts.tags.TagAddParams
import com.salesrobot_docs.api.models.linkedinaccounts.tags.TagAddResponse
import java.util.function.Consumer

/** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
interface TagService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TagService

    /** Add Tag to a LinkedIn Account */
    fun add(): TagAddResponse = add(TagAddParams.none())

    /** @see add */
    fun add(
        params: TagAddParams = TagAddParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): TagAddResponse

    /** @see add */
    fun add(params: TagAddParams = TagAddParams.none()): TagAddResponse =
        add(params, RequestOptions.none())

    /** @see add */
    fun add(requestOptions: RequestOptions): TagAddResponse =
        add(TagAddParams.none(), requestOptions)

    /** A view of [TagService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TagService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/linkedinAccounts/tags/add`, but is otherwise
         * the same as [TagService.add].
         */
        @MustBeClosed fun add(): HttpResponseFor<TagAddResponse> = add(TagAddParams.none())

        /** @see add */
        @MustBeClosed
        fun add(
            params: TagAddParams = TagAddParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<TagAddResponse>

        /** @see add */
        @MustBeClosed
        fun add(params: TagAddParams = TagAddParams.none()): HttpResponseFor<TagAddResponse> =
            add(params, RequestOptions.none())

        /** @see add */
        @MustBeClosed
        fun add(requestOptions: RequestOptions): HttpResponseFor<TagAddResponse> =
            add(TagAddParams.none(), requestOptions)
    }
}
