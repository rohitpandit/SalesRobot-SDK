// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.linkedin

import com.google.errorprone.annotations.MustBeClosed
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
import java.util.function.Consumer

/** LinkedIn job postings — create, edit, list jobs, search parameters, and view applicants */
interface JobService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobService

    /** Post New Job */
    fun create(): JobCreateResponse = create(JobCreateParams.none())

    /** @see create */
    fun create(
        params: JobCreateParams = JobCreateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobCreateResponse

    /** @see create */
    fun create(params: JobCreateParams = JobCreateParams.none()): JobCreateResponse =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(requestOptions: RequestOptions): JobCreateResponse =
        create(JobCreateParams.none(), requestOptions)

    /** Edit Job */
    fun update(jobId: String): JobUpdateResponse = update(jobId, JobUpdateParams.none())

    /** @see update */
    fun update(
        jobId: String,
        params: JobUpdateParams = JobUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobUpdateResponse = update(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see update */
    fun update(jobId: String, params: JobUpdateParams = JobUpdateParams.none()): JobUpdateResponse =
        update(jobId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: JobUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobUpdateResponse

    /** @see update */
    fun update(params: JobUpdateParams): JobUpdateResponse = update(params, RequestOptions.none())

    /** @see update */
    fun update(jobId: String, requestOptions: RequestOptions): JobUpdateResponse =
        update(jobId, JobUpdateParams.none(), requestOptions)

    /** Get Job Postings */
    fun list(params: JobListParams): JobListResponse = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: JobListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobListResponse

    /** Get Job Applicants */
    fun retrieveApplicants(
        jobId: String,
        params: JobRetrieveApplicantsParams,
    ): JobRetrieveApplicantsResponse = retrieveApplicants(jobId, params, RequestOptions.none())

    /** @see retrieveApplicants */
    fun retrieveApplicants(
        jobId: String,
        params: JobRetrieveApplicantsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobRetrieveApplicantsResponse =
        retrieveApplicants(params.toBuilder().jobId(jobId).build(), requestOptions)

    /** @see retrieveApplicants */
    fun retrieveApplicants(params: JobRetrieveApplicantsParams): JobRetrieveApplicantsResponse =
        retrieveApplicants(params, RequestOptions.none())

    /** @see retrieveApplicants */
    fun retrieveApplicants(
        params: JobRetrieveApplicantsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): JobRetrieveApplicantsResponse

    /** A view of [JobService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): JobService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/linkedin/jobs`, but is otherwise the same as
         * [JobService.create].
         */
        @MustBeClosed
        fun create(): HttpResponseFor<JobCreateResponse> = create(JobCreateParams.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: JobCreateParams = JobCreateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobCreateResponse>

        /** @see create */
        @MustBeClosed
        fun create(
            params: JobCreateParams = JobCreateParams.none()
        ): HttpResponseFor<JobCreateResponse> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(requestOptions: RequestOptions): HttpResponseFor<JobCreateResponse> =
            create(JobCreateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `patch /api/linkedin/jobs/{jobId}`, but is otherwise the
         * same as [JobService.update].
         */
        @MustBeClosed
        fun update(jobId: String): HttpResponseFor<JobUpdateResponse> =
            update(jobId, JobUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            jobId: String,
            params: JobUpdateParams = JobUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobUpdateResponse> =
            update(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            jobId: String,
            params: JobUpdateParams = JobUpdateParams.none(),
        ): HttpResponseFor<JobUpdateResponse> = update(jobId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: JobUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobUpdateResponse>

        /** @see update */
        @MustBeClosed
        fun update(params: JobUpdateParams): HttpResponseFor<JobUpdateResponse> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            jobId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<JobUpdateResponse> =
            update(jobId, JobUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /api/linkedin/jobs`, but is otherwise the same as
         * [JobService.list].
         */
        @MustBeClosed
        fun list(params: JobListParams): HttpResponseFor<JobListResponse> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: JobListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobListResponse>

        /**
         * Returns a raw HTTP response for `get /api/linkedin/jobs/{jobId}/applicants`, but is
         * otherwise the same as [JobService.retrieveApplicants].
         */
        @MustBeClosed
        fun retrieveApplicants(
            jobId: String,
            params: JobRetrieveApplicantsParams,
        ): HttpResponseFor<JobRetrieveApplicantsResponse> =
            retrieveApplicants(jobId, params, RequestOptions.none())

        /** @see retrieveApplicants */
        @MustBeClosed
        fun retrieveApplicants(
            jobId: String,
            params: JobRetrieveApplicantsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobRetrieveApplicantsResponse> =
            retrieveApplicants(params.toBuilder().jobId(jobId).build(), requestOptions)

        /** @see retrieveApplicants */
        @MustBeClosed
        fun retrieveApplicants(
            params: JobRetrieveApplicantsParams
        ): HttpResponseFor<JobRetrieveApplicantsResponse> =
            retrieveApplicants(params, RequestOptions.none())

        /** @see retrieveApplicants */
        @MustBeClosed
        fun retrieveApplicants(
            params: JobRetrieveApplicantsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<JobRetrieveApplicantsResponse>
    }
}
