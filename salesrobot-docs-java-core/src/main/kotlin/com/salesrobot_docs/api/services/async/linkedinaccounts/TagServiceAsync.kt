// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.linkedinaccounts

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.linkedinaccounts.tags.TagAddParams
import com.salesrobot_docs.api.models.linkedinaccounts.tags.TagAddResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
interface TagServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TagServiceAsync

    /** Add Tag to a LinkedIn Account */
    fun add(): CompletableFuture<TagAddResponse> = add(TagAddParams.none())

    /** @see add */
    fun add(
        params: TagAddParams = TagAddParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<TagAddResponse>

    /** @see add */
    fun add(params: TagAddParams = TagAddParams.none()): CompletableFuture<TagAddResponse> =
        add(params, RequestOptions.none())

    /** @see add */
    fun add(requestOptions: RequestOptions): CompletableFuture<TagAddResponse> =
        add(TagAddParams.none(), requestOptions)

    /** A view of [TagServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TagServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/linkedinAccounts/tags/add`, but is otherwise
         * the same as [TagServiceAsync.add].
         */
        fun add(): CompletableFuture<HttpResponseFor<TagAddResponse>> = add(TagAddParams.none())

        /** @see add */
        fun add(
            params: TagAddParams = TagAddParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<TagAddResponse>>

        /** @see add */
        fun add(
            params: TagAddParams = TagAddParams.none()
        ): CompletableFuture<HttpResponseFor<TagAddResponse>> = add(params, RequestOptions.none())

        /** @see add */
        fun add(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<TagAddResponse>> =
            add(TagAddParams.none(), requestOptions)
    }
}
