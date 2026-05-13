// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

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
import com.salesrobot_docs.api.services.async.campaigns.ProspectServiceAsync
import com.salesrobot_docs.api.services.async.campaigns.SettingServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CampaignServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CampaignServiceAsync

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun settings(): SettingServiceAsync

    /** Prospect management — add, update, delete, and query individual prospects */
    fun prospects(): ProspectServiceAsync

    /** Create Campaign */
    fun create(params: CampaignCreateParams): CompletableFuture<BaseApiResponseDtoString> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CampaignCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /** Campaign List */
    fun list(params: CampaignListParams): CompletableFuture<BaseApiResponseDtoPagenation> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: CampaignListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoPagenation>

    /** Delete Prospects */
    fun deleteProspects(
        params: CampaignDeleteProspectsParams
    ): CompletableFuture<BaseApiResponseDtoString> = deleteProspects(params, RequestOptions.none())

    /** @see deleteProspects */
    fun deleteProspects(
        params: CampaignDeleteProspectsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /** Dashboard Stats */
    fun getStats(params: CampaignGetStatsParams): CompletableFuture<CampaignGetStatsResponse> =
        getStats(params, RequestOptions.none())

    /** @see getStats */
    fun getStats(
        params: CampaignGetStatsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CampaignGetStatsResponse>

    /** Pause Prospect */
    fun pauseForProspect(
        params: CampaignPauseForProspectParams
    ): CompletableFuture<BaseApiResponseDtoString> = pauseForProspect(params, RequestOptions.none())

    /** @see pauseForProspect */
    fun pauseForProspect(
        params: CampaignPauseForProspectParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /** Pause/Resume Campaign */
    fun pauseResume(
        params: CampaignPauseResumeParams
    ): CompletableFuture<BaseApiResponseDtoString> = pauseResume(params, RequestOptions.none())

    /** @see pauseResume */
    fun pauseResume(
        params: CampaignPauseResumeParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /**
     * A view of [CampaignServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CampaignServiceAsync.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun settings(): SettingServiceAsync.WithRawResponse

        /** Prospect management — add, update, delete, and query individual prospects */
        fun prospects(): ProspectServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/campaign`, but is otherwise the same as
         * [CampaignServiceAsync.create].
         */
        fun create(
            params: CampaignCreateParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: CampaignCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>

        /**
         * Returns a raw HTTP response for `get /api/campaigns`, but is otherwise the same as
         * [CampaignServiceAsync.list].
         */
        fun list(
            params: CampaignListParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoPagenation>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: CampaignListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoPagenation>>

        /**
         * Returns a raw HTTP response for `post /api/campaign/deleteMultiple`, but is otherwise the
         * same as [CampaignServiceAsync.deleteProspects].
         */
        fun deleteProspects(
            params: CampaignDeleteProspectsParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            deleteProspects(params, RequestOptions.none())

        /** @see deleteProspects */
        fun deleteProspects(
            params: CampaignDeleteProspectsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>

        /**
         * Returns a raw HTTP response for `post /api/campaign/stats`, but is otherwise the same as
         * [CampaignServiceAsync.getStats].
         */
        fun getStats(
            params: CampaignGetStatsParams
        ): CompletableFuture<HttpResponseFor<CampaignGetStatsResponse>> =
            getStats(params, RequestOptions.none())

        /** @see getStats */
        fun getStats(
            params: CampaignGetStatsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CampaignGetStatsResponse>>

        /**
         * Returns a raw HTTP response for `post /api/campaign/pauseForProspect`, but is otherwise
         * the same as [CampaignServiceAsync.pauseForProspect].
         */
        fun pauseForProspect(
            params: CampaignPauseForProspectParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            pauseForProspect(params, RequestOptions.none())

        /** @see pauseForProspect */
        fun pauseForProspect(
            params: CampaignPauseForProspectParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>

        /**
         * Returns a raw HTTP response for `post /api/campaign/pause`, but is otherwise the same as
         * [CampaignServiceAsync.pauseResume].
         */
        fun pauseResume(
            params: CampaignPauseResumeParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            pauseResume(params, RequestOptions.none())

        /** @see pauseResume */
        fun pauseResume(
            params: CampaignPauseResumeParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>
    }
}
