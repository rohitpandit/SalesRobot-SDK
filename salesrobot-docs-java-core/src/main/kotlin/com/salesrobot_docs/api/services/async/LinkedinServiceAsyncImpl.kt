// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.handlers.errorBodyHandler
import com.salesrobot_docs.api.core.handlers.errorHandler
import com.salesrobot_docs.api.core.handlers.jsonHandler
import com.salesrobot_docs.api.core.http.HttpMethod
import com.salesrobot_docs.api.core.http.HttpRequest
import com.salesrobot_docs.api.core.http.HttpResponse
import com.salesrobot_docs.api.core.http.HttpResponse.Handler
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.core.http.json
import com.salesrobot_docs.api.core.http.parseable
import com.salesrobot_docs.api.core.prepareAsync
import com.salesrobot_docs.api.models.linkedin.LinkedinListPostsParams
import com.salesrobot_docs.api.models.linkedin.LinkedinListPostsResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrievePostParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrievePostResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrieveProfileParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrieveProfileResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinSendConnectionRequestParams
import com.salesrobot_docs.api.models.linkedin.LinkedinSendConnectionRequestResponse
import com.salesrobot_docs.api.services.async.linkedin.JobServiceAsync
import com.salesrobot_docs.api.services.async.linkedin.JobServiceAsyncImpl
import com.salesrobot_docs.api.services.async.linkedin.SearchServiceAsync
import com.salesrobot_docs.api.services.async.linkedin.SearchServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
class LinkedinServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    LinkedinServiceAsync {

    private val withRawResponse: LinkedinServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val jobs: JobServiceAsync by lazy { JobServiceAsyncImpl(clientOptions) }

    private val search: SearchServiceAsync by lazy { SearchServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): LinkedinServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): LinkedinServiceAsync =
        LinkedinServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
    override fun jobs(): JobServiceAsync = jobs

    /** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
    override fun search(): SearchServiceAsync = search

    override fun listPosts(
        params: LinkedinListPostsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<LinkedinListPostsResponse> =
        // get /api/linkedin/posts
        withRawResponse().listPosts(params, requestOptions).thenApply { it.parse() }

    override fun retrievePost(
        params: LinkedinRetrievePostParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<LinkedinRetrievePostResponse> =
        // get /api/linkedin/post
        withRawResponse().retrievePost(params, requestOptions).thenApply { it.parse() }

    override fun retrieveProfile(
        params: LinkedinRetrieveProfileParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<LinkedinRetrieveProfileResponse> =
        // get /api/linkedin/profile/{identifier}
        withRawResponse().retrieveProfile(params, requestOptions).thenApply { it.parse() }

    override fun sendConnectionRequest(
        params: LinkedinSendConnectionRequestParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<LinkedinSendConnectionRequestResponse> =
        // post /api/linkedin/connection-request
        withRawResponse().sendConnectionRequest(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LinkedinServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val jobs: JobServiceAsync.WithRawResponse by lazy {
            JobServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val search: SearchServiceAsync.WithRawResponse by lazy {
            SearchServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LinkedinServiceAsync.WithRawResponse =
            LinkedinServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /**
         * LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants
         */
        override fun jobs(): JobServiceAsync.WithRawResponse = jobs

        /**
         * LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants
         */
        override fun search(): SearchServiceAsync.WithRawResponse = search

        private val listPostsHandler: Handler<LinkedinListPostsResponse> =
            jsonHandler<LinkedinListPostsResponse>(clientOptions.jsonMapper)

        override fun listPosts(
            params: LinkedinListPostsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<LinkedinListPostsResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "posts")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listPostsHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrievePostHandler: Handler<LinkedinRetrievePostResponse> =
            jsonHandler<LinkedinRetrievePostResponse>(clientOptions.jsonMapper)

        override fun retrievePost(
            params: LinkedinRetrievePostParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<LinkedinRetrievePostResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "post")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrievePostHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val retrieveProfileHandler: Handler<LinkedinRetrieveProfileResponse> =
            jsonHandler<LinkedinRetrieveProfileResponse>(clientOptions.jsonMapper)

        override fun retrieveProfile(
            params: LinkedinRetrieveProfileParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<LinkedinRetrieveProfileResponse>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("identifier", params.identifier().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "profile", params._pathParam(0))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { retrieveProfileHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val sendConnectionRequestHandler: Handler<LinkedinSendConnectionRequestResponse> =
            jsonHandler<LinkedinSendConnectionRequestResponse>(clientOptions.jsonMapper)

        override fun sendConnectionRequest(
            params: LinkedinSendConnectionRequestParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<LinkedinSendConnectionRequestResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "connection-request")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { sendConnectionRequestHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }
    }
}
