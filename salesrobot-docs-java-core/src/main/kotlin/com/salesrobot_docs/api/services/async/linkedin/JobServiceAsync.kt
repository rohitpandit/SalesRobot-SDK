// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.linkedin

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.linkedin.jobs.JobCreateParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobCreateResponse
import com.salesrobot_docs.api.models.linkedin.jobs.JobListParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobListResponse
import com.salesrobot_docs.api.models.linkedin.jobs.JobRetrieveApplicantsParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobRetrieveApplicantsResponse
import com.salesrobot_docs.api.models.linkedin.jobs.JobUpdateParams
import com.salesrobot_docs.api.models.linkedin.jobs.JobUpdateResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
interface JobServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobServiceAsync

    /** Post New Job */
    fun create(): CompletableFuture<JobCreateResponse> = create(JobCreateParams.none())

    /** @see create */
    fun create(
        params: JobCreateParams = JobCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobCreateResponse>

    /** @see create */
    fun create(
        params: JobCreateParams = JobCreateParams.none()
    ): CompletableFuture<JobCreateResponse> = create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): CompletableFuture<JobCreateResponse> =
        create(JobCreateParams.none(), requestOptions)

    /** Edit Job */
    fun update(jobId: String): CompletableFuture<JobUpdateResponse> =
        update(jobId, JobUpdateParams.none())

    /** @see update */
    fun update(
        jobId: String,
        params: JobUpdateParams = JobUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobUpdateResponse> =
        update(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see update */
    fun update(
        jobId: String,
        params: JobUpdateParams = JobUpdateParams.none(),
    ): CompletableFuture<JobUpdateResponse> = update(jobId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: JobUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobUpdateResponse>

    /** @see update */
    fun update(params: JobUpdateParams): CompletableFuture<JobUpdateResponse> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        jobId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<JobUpdateResponse> = update(jobId, JobUpdateParams.none(), requestOptions)

    /** Get Job Postings */
    fun list(params: JobListParams): CompletableFuture<JobListResponse> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: JobListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobListResponse>

    /** Get Job Applicants */
    fun retrieveApplicants(
        jobId: String,
        params: JobRetrieveApplicantsParams,
    ): CompletableFuture<JobRetrieveApplicantsResponse> =
        retrieveApplicants(jobId, params, RequestOptions.none())

    /** @see retrieveApplicants */
    fun retrieveApplicants(
        jobId: String,
        params: JobRetrieveApplicantsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobRetrieveApplicantsResponse> =
        retrieveApplicants(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see retrieveApplicants */
    fun retrieveApplicants(
        params: JobRetrieveApplicantsParams
    ): CompletableFuture<JobRetrieveApplicantsResponse> =
        retrieveApplicants(params, RequestOptions.none())

    /** @see retrieveApplicants */
    fun retrieveApplicants(
        params: JobRetrieveApplicantsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<JobRetrieveApplicantsResponse>

    /** A view of [JobServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/linkedin/jobs`, but is otherwise the same as
         * [JobServiceAsync.create].
         */
        fun create(): CompletableFuture<HttpResponseFor<JobCreateResponse>> =
            create(JobCreateParams.none())

        /** @see create */
        fun create(
            params: JobCreateParams = JobCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobCreateResponse>>

        /** @see create */
        fun create(
            params: JobCreateParams = JobCreateParams.none()
        ): CompletableFuture<HttpResponseFor<JobCreateResponse>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<JobCreateResponse>> =
            create(JobCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/linkedin/jobs/{jobId}`, but is otherwise the
         * same as [JobServiceAsync.update].
         */
        fun update(jobId: String): CompletableFuture<HttpResponseFor<JobUpdateResponse>> =
            update(jobId, JobUpdateParams.none())

        /** @see update */
        fun update(
            jobId: String,
            params: JobUpdateParams = JobUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobUpdateResponse>> =
            update(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see update */
        fun update(
            jobId: String,
            params: JobUpdateParams = JobUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<JobUpdateResponse>> =
            update(jobId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: JobUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobUpdateResponse>>

        /** @see update */
        fun update(params: JobUpdateParams): CompletableFuture<HttpResponseFor<JobUpdateResponse>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            jobId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<JobUpdateResponse>> =
            update(jobId, JobUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/linkedin/jobs`, but is otherwise the same as
         * [JobServiceAsync.list].
         */
        fun list(params: JobListParams): CompletableFuture<HttpResponseFor<JobListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: JobListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobListResponse>>

        /**
         * Returns a raw HTTP response for `get /api/linkedin/jobs/{jobId}/applicants`, but is
         * otherwise the same as [JobServiceAsync.retrieveApplicants].
         */
        fun retrieveApplicants(
            jobId: String,
            params: JobRetrieveApplicantsParams,
        ): CompletableFuture<HttpResponseFor<JobRetrieveApplicantsResponse>> =
            retrieveApplicants(jobId, params, RequestOptions.none())

        /** @see retrieveApplicants */
        fun retrieveApplicants(
            jobId: String,
            params: JobRetrieveApplicantsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobRetrieveApplicantsResponse>> =
            retrieveApplicants(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see retrieveApplicants */
        fun retrieveApplicants(
            params: JobRetrieveApplicantsParams
        ): CompletableFuture<HttpResponseFor<JobRetrieveApplicantsResponse>> =
            retrieveApplicants(params, RequestOptions.none())

        /** @see retrieveApplicants */
        fun retrieveApplicants(
            params: JobRetrieveApplicantsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<JobRetrieveApplicantsResponse>>
    }
}
