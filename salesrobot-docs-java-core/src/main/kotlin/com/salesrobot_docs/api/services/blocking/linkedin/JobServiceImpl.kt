// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.linkedin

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
import com.salesrobot_docs.api.models.linkedin.jobs.JobCreateParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobCreateResponse
import com.salesrobot_docs.api.models.linkedin.jobs.JobListParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobListResponse
import com.salesrobot_docs.api.models.linkedin.jobs.JobRetrieveApplicantsParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobRetrieveApplicantsResponse
import com.salesrobot_docs.api.models.linkedin.jobs.JobUpdateParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobUpdateResponse
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

/** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
class JobServiceImpl internal constructor(private val clientOptions: ClientOptions) : JobService {

    private val withRawResponse: JobService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): JobService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobService =
        JobServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: JobCreateParams,
        requestOptions: RequestOptions,
    ): JobCreateResponse =
        // post /api/linkedin/jobs
        withRawResponse().create(params, requestOptions).parse()

    override fun update(
        params: JobUpdateParams,
        requestOptions: RequestOptions,
    ): JobUpdateResponse =
        // patch /api/linkedin/jobs/{jobId}
        withRawResponse().update(params, requestOptions).parse()

    override fun list(params: JobListParams, requestOptions: RequestOptions): JobListResponse =
        // get /api/linkedin/jobs
        withRawResponse().list(params, requestOptions).parse()

    override fun retrieveApplicants(
        params: JobRetrieveApplicantsParams,
        requestOptions: RequestOptions,
    ): JobRetrieveApplicantsResponse =
        // get /api/linkedin/jobs/{jobId}/applicants
        withRawResponse().retrieveApplicants(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        JobService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): JobService.WithRawResponse =
            JobServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<JobCreateResponse> =
            jsonHandler<JobCreateResponse>(clientOptions.jsonMapper)

        override fun create(
            params: JobCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobCreateResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "jobs")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { createHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val updateHandler: Handler<JobUpdateResponse> =
            jsonHandler<JobUpdateResponse>(clientOptions.jsonMapper)

        override fun update(
            params: JobUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobUpdateResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.PATCH)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "jobs", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { updateHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val listHandler: Handler<JobListResponse> =
            jsonHandler<JobListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: JobListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobListResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "jobs")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val retrieveApplicantsHandler: Handler<JobRetrieveApplicantsResponse> =
            jsonHandler<JobRetrieveApplicantsResponse>(clientOptions.jsonMapper)

        override fun retrieveApplicants(
            params: JobRetrieveApplicantsParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobRetrieveApplicantsResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("jobId", params.jobId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "jobs", params._pathParam(0), "applicants")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { retrieveApplicantsHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
