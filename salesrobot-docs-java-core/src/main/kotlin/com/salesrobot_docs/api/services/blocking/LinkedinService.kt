// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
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
import com.salesrobot_docs.api.services.blocking.linkedin.JobService
import com.salesrobot_docs.api.services.blocking.linkedin.SearchService
import java.util.function.Consumer

/** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
interface LinkedinService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LinkedinService

    /** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
    fun jobs(): JobService

    /** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
    fun search(): SearchService

    /** Get Posts */
    fun listPosts(params: LinkedinListPostsParams): LinkedinListPostsResponse =
        listPosts(params, RequestOptions.none())

    /** @see listPosts */
    fun listPosts(
        params: LinkedinListPostsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LinkedinListPostsResponse

    /** Get Post Data */
    fun retrievePost(params: LinkedinRetrievePostParams): LinkedinRetrievePostResponse =
        retrievePost(params, RequestOptions.none())

    /** @see retrievePost */
    fun retrievePost(
        params: LinkedinRetrievePostParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LinkedinRetrievePostResponse

    /** Get Profile Data */
    fun retrieveProfile(
        identifier: String,
        params: LinkedinRetrieveProfileParams,
    ): LinkedinRetrieveProfileResponse = retrieveProfile(identifier, params, RequestOptions.none())

    /** @see retrieveProfile */
    fun retrieveProfile(
        identifier: String,
        params: LinkedinRetrieveProfileParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LinkedinRetrieveProfileResponse =
        retrieveProfile(params.toBuilder().identifier(identifier).build(), requestOptions)

    /** @see retrieveProfile */
    fun retrieveProfile(params: LinkedinRetrieveProfileParams): LinkedinRetrieveProfileResponse =
        retrieveProfile(params, RequestOptions.none())

    /** @see retrieveProfile */
    fun retrieveProfile(
        params: LinkedinRetrieveProfileParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LinkedinRetrieveProfileResponse

    /** Send Connection Request */
    fun sendConnectionRequest(): LinkedinSendConnectionRequestResponse =
        sendConnectionRequest(LinkedinSendConnectionRequestParams.none())

    /** @see sendConnectionRequest */
    fun sendConnectionRequest(
        params: LinkedinSendConnectionRequestParams = LinkedinSendConnectionRequestParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LinkedinSendConnectionRequestResponse

    /** @see sendConnectionRequest */
    fun sendConnectionRequest(
        params: LinkedinSendConnectionRequestParams = LinkedinSendConnectionRequestParams.none()
    ): LinkedinSendConnectionRequestResponse = sendConnectionRequest(params, RequestOptions.none())

    /** @see sendConnectionRequest */
    fun sendConnectionRequest(
        requestOptions: RequestOptions
    ): LinkedinSendConnectionRequestResponse =
        sendConnectionRequest(LinkedinSendConnectionRequestParams.none(), requestOptions)

    /** A view of [LinkedinService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): LinkedinService.WithRawResponse

        /**
         * LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants
         */
        fun jobs(): JobService.WithRawResponse

        /**
         * LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants
         */
        fun search(): SearchService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/linkedin/posts`, but is otherwise the same as
         * [LinkedinService.listPosts].
         */
        @MustBeClosed
        fun listPosts(params: LinkedinListPostsParams): HttpResponseFor<LinkedinListPostsResponse> =
            listPosts(params, RequestOptions.none())

        /** @see listPosts */
        @MustBeClosed
        fun listPosts(
            params: LinkedinListPostsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LinkedinListPostsResponse>

        /**
         * Returns a raw HTTP response for `get /api/linkedin/post`, but is otherwise the same as
         * [LinkedinService.retrievePost].
         */
        @MustBeClosed
        fun retrievePost(
            params: LinkedinRetrievePostParams
        ): HttpResponseFor<LinkedinRetrievePostResponse> =
            retrievePost(params, RequestOptions.none())

        /** @see retrievePost */
        @MustBeClosed
        fun retrievePost(
            params: LinkedinRetrievePostParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LinkedinRetrievePostResponse>

        /**
         * Returns a raw HTTP response for `get /api/linkedin/profile/{identifier}`, but is
         * otherwise the same as [LinkedinService.retrieveProfile].
         */
        @MustBeClosed
        fun retrieveProfile(
            identifier: String,
            params: LinkedinRetrieveProfileParams,
        ): HttpResponseFor<LinkedinRetrieveProfileResponse> =
            retrieveProfile(identifier, params, RequestOptions.none())

        /** @see retrieveProfile */
        @MustBeClosed
        fun retrieveProfile(
            identifier: String,
            params: LinkedinRetrieveProfileParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LinkedinRetrieveProfileResponse> =
            retrieveProfile(params.toBuilder().identifier(identifier).build(), requestOptions)

        /** @see retrieveProfile */
        @MustBeClosed
        fun retrieveProfile(
            params: LinkedinRetrieveProfileParams
        ): HttpResponseFor<LinkedinRetrieveProfileResponse> =
            retrieveProfile(params, RequestOptions.none())

        /** @see retrieveProfile */
        @MustBeClosed
        fun retrieveProfile(
            params: LinkedinRetrieveProfileParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LinkedinRetrieveProfileResponse>

        /**
         * Returns a raw HTTP response for `post /api/linkedin/connection-request`, but is otherwise
         * the same as [LinkedinService.sendConnectionRequest].
         */
        @MustBeClosed
        fun sendConnectionRequest(): HttpResponseFor<LinkedinSendConnectionRequestResponse> =
            sendConnectionRequest(LinkedinSendConnectionRequestParams.none())

        /** @see sendConnectionRequest */
        @MustBeClosed
        fun sendConnectionRequest(
            params: LinkedinSendConnectionRequestParams =
                LinkedinSendConnectionRequestParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LinkedinSendConnectionRequestResponse>

        /** @see sendConnectionRequest */
        @MustBeClosed
        fun sendConnectionRequest(
            params: LinkedinSendConnectionRequestParams = LinkedinSendConnectionRequestParams.none()
        ): HttpResponseFor<LinkedinSendConnectionRequestResponse> =
            sendConnectionRequest(params, RequestOptions.none())

        /** @see sendConnectionRequest */
        @MustBeClosed
        fun sendConnectionRequest(
            requestOptions: RequestOptions
        ): HttpResponseFor<LinkedinSendConnectionRequestResponse> =
            sendConnectionRequest(LinkedinSendConnectionRequestParams.none(), requestOptions)
    }
}
