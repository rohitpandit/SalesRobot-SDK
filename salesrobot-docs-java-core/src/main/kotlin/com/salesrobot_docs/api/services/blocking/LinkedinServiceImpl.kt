// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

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
import com.salesrobot_docs.api.core.prepare
import com.salesrobot_docs.api.models.linkedin.LinkedinListPostsParams
import com.salesrobot_docs.api.models.linkedin.LinkedinListPostsResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrievePostParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrievePostResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrieveProfileParams
import com.salesrobot_docs.api.models.linkedin.LinkedinRetrieveProfileResponse
import com.salesrobot_docs.api.models.linkedin.LinkedinSendConnectionRequestParams
import com.salesrobot_docs.api.models.linkedin.LinkedinSendConnectionRequestResponse
import com.salesrobot_docs.api.services.blocking.linkedin.JobService
import com.salesrobot_docs.api.services.blocking.linkedin.JobServiceImpl
import com.salesrobot_docs.api.services.blocking.linkedin.SearchService
import com.salesrobot_docs.api.services.blocking.linkedin.SearchServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
class LinkedinServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    LinkedinService {

    private val withRawResponse: LinkedinService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val jobs: JobService by lazy { JobServiceImpl(clientOptions) }

    private val search: SearchService by lazy { SearchServiceImpl(clientOptions) }

    override fun withRawResponse(): LinkedinService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): LinkedinService =
        LinkedinServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
    override fun jobs(): JobService = jobs

    /** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
    override fun search(): SearchService = search

    override fun listPosts(
        params: LinkedinListPostsParams,
        requestOptions: RequestOptions,
    ): LinkedinListPostsResponse =
        // get /api/linkedin/posts
        withRawResponse().listPosts(params, requestOptions).parse()

    override fun retrievePost(
        params: LinkedinRetrievePostParams,
        requestOptions: RequestOptions,
    ): LinkedinRetrievePostResponse =
        // get /api/linkedin/post
        withRawResponse().retrievePost(params, requestOptions).parse()

    override fun retrieveProfile(
        params: LinkedinRetrieveProfileParams,
        requestOptions: RequestOptions,
    ): LinkedinRetrieveProfileResponse =
        // get /api/linkedin/profile/{identifier}
        withRawResponse().retrieveProfile(params, requestOptions).parse()

    override fun sendConnectionRequest(
        params: LinkedinSendConnectionRequestParams,
        requestOptions: RequestOptions,
    ): LinkedinSendConnectionRequestResponse =
        // post /api/linkedin/connection-request
        withRawResponse().sendConnectionRequest(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LinkedinService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val jobs: JobService.WithRawResponse by lazy {
            JobServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val search: SearchService.WithRawResponse by lazy {
            SearchServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LinkedinService.WithRawResponse =
            LinkedinServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /**
         * LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants
         */
        override fun jobs(): JobService.WithRawResponse = jobs

        /**
         * LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants
         */
        override fun search(): SearchService.WithRawResponse = search

        private val listPostsHandler: Handler<LinkedinListPostsResponse> =
            jsonHandler<LinkedinListPostsResponse>(clientOptions.jsonMapper)

        override fun listPosts(
            params: LinkedinListPostsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<LinkedinListPostsResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "posts")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listPostsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrievePostHandler: Handler<LinkedinRetrievePostResponse> =
            jsonHandler<LinkedinRetrievePostResponse>(clientOptions.jsonMapper)

        override fun retrievePost(
            params: LinkedinRetrievePostParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<LinkedinRetrievePostResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "post")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrievePostHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveProfileHandler: Handler<LinkedinRetrieveProfileResponse> =
            jsonHandler<LinkedinRetrieveProfileResponse>(clientOptions.jsonMapper)

        override fun retrieveProfile(
            params: LinkedinRetrieveProfileParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<LinkedinRetrieveProfileResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("identifier", params.identifier().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "profile", params._pathParam(0))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveProfileHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val sendConnectionRequestHandler: Handler<LinkedinSendConnectionRequestResponse> =
            jsonHandler<LinkedinSendConnectionRequestResponse>(clientOptions.jsonMapper)

        override fun sendConnectionRequest(
            params: LinkedinSendConnectionRequestParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<LinkedinSendConnectionRequestResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "connection-request")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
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
