// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.linkedin

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.linkedin.search.SearchGetParametersParams
import com.salesrobot_docs.api.models.linkedin.search.SearchGetParametersResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
interface SearchServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SearchServiceAsync

    /** Search Parameters (Location/Company/Job Title ID) */
    fun getParameters(
        params: SearchGetParametersParams
    ): CompletableFuture<SearchGetParametersResponse> = getParameters(params, RequestOptions.none())

    /** @see getParameters */
    fun getParameters(
        params: SearchGetParametersParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SearchGetParametersResponse>

    /**
     * A view of [SearchServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SearchServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/linkedin/search/parameters`, but is otherwise
         * the same as [SearchServiceAsync.getParameters].
         */
        fun getParameters(
            params: SearchGetParametersParams
        ): CompletableFuture<HttpResponseFor<SearchGetParametersResponse>> =
            getParameters(params, RequestOptions.none())

        /** @see getParameters */
        fun getParameters(
            params: SearchGetParametersParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SearchGetParametersResponse>>
    }
}
