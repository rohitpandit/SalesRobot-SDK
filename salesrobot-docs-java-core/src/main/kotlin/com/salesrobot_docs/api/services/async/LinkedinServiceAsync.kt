// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.linkedin.LinkedinListPostsParams
import com.salesrobot_docs.api.models.linkedin.LinkedinListPostsResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrievePostParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrievePostResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrieveProfileParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrieveProfileResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinSendConnectionRequestParams
import com.salesrobot_docs.api.models.linkedin.LinkedinSendConnectionRequestResponse
import com.salesrobot_docs.api.services.async.linkedin.JobServiceAsync
import com.salesrobot_docs.api.services.async.linkedin.SearchServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
interface LinkedinServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LinkedinServiceAsync

    /** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
    fun jobs(): JobServiceAsync

    /** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
    fun search(): SearchServiceAsync

    /** Get Posts */
    fun listPosts(params: LinkedinListPostsParams): CompletableFuture<LinkedinListPostsResponse> =
        listPosts(params, RequestOptions.none())

    /** @see listPosts */
    fun listPosts(
        params: LinkedinListPostsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LinkedinListPostsResponse>

    /** Get Post Data */
    fun retrievePost(
        params: LinkedinRetrievePostParams
    ): CompletableFuture<LinkedinRetrievePostResponse> = retrievePost(params, RequestOptions.none())

    /** @see retrievePost */
    fun retrievePost(
        params: LinkedinRetrievePostParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LinkedinRetrievePostResponse>

    /** Get Profile Data */
    fun retrieveProfile(
        identifier: String,
        params: LinkedinRetrieveProfileParams,
    ): CompletableFuture<LinkedinRetrieveProfileResponse> =
        retrieveProfile(identifier, params, RequestOptions.none())

    /** @see retrieveProfile */
    fun retrieveProfile(
        identifier: String,
        params: LinkedinRetrieveProfileParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LinkedinRetrieveProfileResponse> =
        retrieveProfile(params.toBuilder().identifier(identifier).build(), requestOptions)

    /** @see retrieveProfile */
    fun retrieveProfile(
        params: LinkedinRetrieveProfileParams
    ): CompletableFuture<LinkedinRetrieveProfileResponse> =
        retrieveProfile(params, RequestOptions.none())

    /** @see retrieveProfile */
    fun retrieveProfile(
        params: LinkedinRetrieveProfileParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LinkedinRetrieveProfileResponse>

    /** Send Connection Request */
    fun sendConnectionRequest(): CompletableFuture<LinkedinSendConnectionRequestResponse> =
        sendConnectionRequest(LinkedinSendConnectionRequestParams.none())

    /** @see sendConnectionRequest */
    fun sendConnectionRequest(
        params: LinkedinSendConnectionRequestParams = LinkedinSendConnectionRequestParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LinkedinSendConnectionRequestResponse>

    /** @see sendConnectionRequest */
    fun sendConnectionRequest(
        params: LinkedinSendConnectionRequestParams = LinkedinSendConnectionRequestParams.none()
    ): CompletableFuture<LinkedinSendConnectionRequestResponse> =
        sendConnectionRequest(params, RequestOptions.none())

    /** @see sendConnectionRequest */
    fun sendConnectionRequest(
        requestOptions: RequestOptions
    ): CompletableFuture<LinkedinSendConnectionRequestResponse> =
        sendConnectionRequest(LinkedinSendConnectionRequestParams.none(), requestOptions)

    /**
     * A view of [LinkedinServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LinkedinServiceAsync.WithRawResponse

        /**
         * LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants
         */
        fun jobs(): JobServiceAsync.WithRawResponse

        /**
         * LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants
         */
        fun search(): SearchServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/linkedin/posts`, but is otherwise the same as
         * [LinkedinServiceAsync.listPosts].
         */
        fun listPosts(
            params: LinkedinListPostsParams
        ): CompletableFuture<HttpResponseFor<LinkedinListPostsResponse>> =
            listPosts(params, RequestOptions.none())

        /** @see listPosts */
        fun listPosts(
            params: LinkedinListPostsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LinkedinListPostsResponse>>

        /**
         * Returns a raw HTTP response for `get /api/linkedin/post`, but is otherwise the same as
         * [LinkedinServiceAsync.retrievePost].
         */
        fun retrievePost(
            params: LinkedinRetrievePostParams
        ): CompletableFuture<HttpResponseFor<LinkedinRetrievePostResponse>> =
            retrievePost(params, RequestOptions.none())

        /** @see retrievePost */
        fun retrievePost(
            params: LinkedinRetrievePostParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LinkedinRetrievePostResponse>>

        /**
         * Returns a raw HTTP response for `get /api/linkedin/profile/{identifier}`, but is
         * otherwise the same as [LinkedinServiceAsync.retrieveProfile].
         */
        fun retrieveProfile(
            identifier: String,
            params: LinkedinRetrieveProfileParams,
        ): CompletableFuture<HttpResponseFor<LinkedinRetrieveProfileResponse>> =
            retrieveProfile(identifier, params, RequestOptions.none())

        /** @see retrieveProfile */
        fun retrieveProfile(
            identifier: String,
            params: LinkedinRetrieveProfileParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LinkedinRetrieveProfileResponse>> =
            retrieveProfile(params.toBuilder().identifier(identifier).build(), requestOptions)

        /** @see retrieveProfile */
        fun retrieveProfile(
            params: LinkedinRetrieveProfileParams
        ): CompletableFuture<HttpResponseFor<LinkedinRetrieveProfileResponse>> =
            retrieveProfile(params, RequestOptions.none())

        /** @see retrieveProfile */
        fun retrieveProfile(
            params: LinkedinRetrieveProfileParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LinkedinRetrieveProfileResponse>>

        /**
         * Returns a raw HTTP response for `post /api/linkedin/connection-request`, but is otherwise
         * the same as [LinkedinServiceAsync.sendConnectionRequest].
         */
        fun sendConnectionRequest():
            CompletableFuture<HttpResponseFor<LinkedinSendConnectionRequestResponse>> =
            sendConnectionRequest(LinkedinSendConnectionRequestParams.none())

        /** @see sendConnectionRequest */
        fun sendConnectionRequest(
            params: LinkedinSendConnectionRequestParams =
                LinkedinSendConnectionRequestParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LinkedinSendConnectionRequestResponse>>

        /** @see sendConnectionRequest */
        fun sendConnectionRequest(
            params: LinkedinSendConnectionRequestParams = LinkedinSendConnectionRequestParams.none()
        ): CompletableFuture<HttpResponseFor<LinkedinSendConnectionRequestResponse>> =
            sendConnectionRequest(params, RequestOptions.none())

        /** @see sendConnectionRequest */
        fun sendConnectionRequest(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<LinkedinSendConnectionRequestResponse>> =
            sendConnectionRequest(LinkedinSendConnectionRequestParams.none(), requestOptions)
    }
}
