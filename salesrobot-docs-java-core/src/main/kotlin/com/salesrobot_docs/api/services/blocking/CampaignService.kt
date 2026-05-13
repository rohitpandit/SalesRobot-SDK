// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.campaigns.CampaignCreateParams
import com.salesrobot_docs.api.models.campaigns.CampaignDeleteProspectsParams
import com.salesrobot_docs.api.models.campaigns.CampaignGetStatsParams
import com.salesrobot_docs.api.models.campaigns.CampaignGetStatsResponse
import com.salesrobot_docs.api.models.campaigns.CampaignListParams
import com.salesrobot_docs.api.models.campaigns.CampaignPauseForProspectParams
import com.salesrobot_docs.api.models.campaigns.CampaignPauseResumeParams
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.blocking.campaigns.ProspectService
import com.salesrobot_docs.api.services.blocking.campaigns.SettingService
import java.util.function.Consumer

interface CampaignService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CampaignService

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun settings(): SettingService

    /** Prospect management — add, update, delete, and query individual prospects */
    fun prospects(): ProspectService

    /** Create Campaign */
    fun create(params: CampaignCreateParams): BaseApiResponseDtoString =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CampaignCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** Campaign List */
    fun list(params: CampaignListParams): BaseApiResponseDtoPagenation =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: CampaignListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoPagenation

    /** Delete Prospects */
    fun deleteProspects(params: CampaignDeleteProspectsParams): BaseApiResponseDtoString =
        deleteProspects(params, RequestOptions.none())

    /** @see deleteProspects */
    fun deleteProspects(
        params: CampaignDeleteProspectsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** Dashboard Stats */
    fun getStats(params: CampaignGetStatsParams): CampaignGetStatsResponse =
        getStats(params, RequestOptions.none())

    /** @see getStats */
    fun getStats(
        params: CampaignGetStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CampaignGetStatsResponse

    /** Pause Prospect */
    fun pauseForProspect(params: CampaignPauseForProspectParams): BaseApiResponseDtoString =
        pauseForProspect(params, RequestOptions.none())

    /** @see pauseForProspect */
    fun pauseForProspect(
        params: CampaignPauseForProspectParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** Pause/Resume Campaign */
    fun pauseResume(params: CampaignPauseResumeParams): BaseApiResponseDtoString =
        pauseResume(params, RequestOptions.none())

    /** @see pauseResume */
    fun pauseResume(
        params: CampaignPauseResumeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** A view of [CampaignService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): CampaignService.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun settings(): SettingService.WithRawResponse

        /** Prospect management — add, update, delete, and query individual prospects */
        fun prospects(): ProspectService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/campaign`, but is otherwise the same as
         * [CampaignService.create].
         */
        @MustBeClosed
        fun create(params: CampaignCreateParams): HttpResponseFor<BaseApiResponseDtoString> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: CampaignCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>

        /**
         * Returns a raw HTTP response for `get /api/campaigns`, but is otherwise the same as
         * [CampaignService.list].
         */
        @MustBeClosed
        fun list(params: CampaignListParams): HttpResponseFor<BaseApiResponseDtoPagenation> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: CampaignListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoPagenation>

        /**
         * Returns a raw HTTP response for `post /api/campaign/deleteMultiple`, but is otherwise the
         * same as [CampaignService.deleteProspects].
         */
        @MustBeClosed
        fun deleteProspects(
            params: CampaignDeleteProspectsParams
        ): HttpResponseFor<BaseApiResponseDtoString> =
            deleteProspects(params, RequestOptions.none())

        /** @see deleteProspects */
        @MustBeClosed
        fun deleteProspects(
            params: CampaignDeleteProspectsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>

        /**
         * Returns a raw HTTP response for `post /api/campaign/stats`, but is otherwise the same as
         * [CampaignService.getStats].
         */
        @MustBeClosed
        fun getStats(params: CampaignGetStatsParams): HttpResponseFor<CampaignGetStatsResponse> =
            getStats(params, RequestOptions.none())

        /** @see getStats */
        @MustBeClosed
        fun getStats(
            params: CampaignGetStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<CampaignGetStatsResponse>

        /**
         * Returns a raw HTTP response for `post /api/campaign/pauseForProspect`, but is otherwise
         * the same as [CampaignService.pauseForProspect].
         */
        @MustBeClosed
        fun pauseForProspect(
            params: CampaignPauseForProspectParams
        ): HttpResponseFor<BaseApiResponseDtoString> =
            pauseForProspect(params, RequestOptions.none())

        /** @see pauseForProspect */
        @MustBeClosed
        fun pauseForProspect(
            params: CampaignPauseForProspectParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>

        /**
         * Returns a raw HTTP response for `post /api/campaign/pause`, but is otherwise the same as
         * [CampaignService.pauseResume].
         */
        @MustBeClosed
        fun pauseResume(
            params: CampaignPauseResumeParams
        ): HttpResponseFor<BaseApiResponseDtoString> = pauseResume(params, RequestOptions.none())

        /** @see pauseResume */
        @MustBeClosed
        fun pauseResume(
            params: CampaignPauseResumeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>
    }
}
