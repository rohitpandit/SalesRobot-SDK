// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking.campaigns

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectGetExecutionDetailsParams
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectGetExecutionDetailsResponse
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectListParams
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import java.util.function.Consumer

/** Prospect management — add, update, delete, and query individual prospects */
interface ProspectService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProspectService

    /** Prospect List */
    fun list(params: ProspectListParams): BaseApiResponseDtoPagenation =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ProspectListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoPagenation

    /** Prospect Status */
    fun getExecutionDetails(
        params: ProspectGetExecutionDetailsParams
    ): ProspectGetExecutionDetailsResponse = getExecutionDetails(params, RequestOptions.none())

    /** @see getExecutionDetails */
    fun getExecutionDetails(
        params: ProspectGetExecutionDetailsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ProspectGetExecutionDetailsResponse

    /** A view of [ProspectService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProspectService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/campaign/prospects`, but is otherwise the same
         * as [ProspectService.list].
         */
        @MustBeClosed
        fun list(params: ProspectListParams): HttpResponseFor<BaseApiResponseDtoPagenation> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ProspectListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoPagenation>

        /**
         * Returns a raw HTTP response for `get /api/campaign/prospects/execution-details`, but is
         * otherwise the same as [ProspectService.getExecutionDetails].
         */
        @MustBeClosed
        fun getExecutionDetails(
            params: ProspectGetExecutionDetailsParams
        ): HttpResponseFor<ProspectGetExecutionDetailsResponse> =
            getExecutionDetails(params, RequestOptions.none())

        /** @see getExecutionDetails */
        @MustBeClosed
        fun getExecutionDetails(
            params: ProspectGetExecutionDetailsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ProspectGetExecutionDetailsResponse>
    }
}
