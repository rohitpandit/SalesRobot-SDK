// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.campaigntimewisestats.CampaignTimeWiseStatListParams
import com.salesrobot_docs.api.models.campaigntimewisestats.CampaignTimeWiseStatListResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
interface CampaignTimeWiseStatServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CampaignTimeWiseStatServiceAsync

    /** Campaign Stats */
    fun list(
        params: CampaignTimeWiseStatListParams
    ): CompletableFuture<CampaignTimeWiseStatListResponse> = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: CampaignTimeWiseStatListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CampaignTimeWiseStatListResponse>

    /**
     * A view of [CampaignTimeWiseStatServiceAsync] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): CampaignTimeWiseStatServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/campaignTimeWiseStats`, but is otherwise the
         * same as [CampaignTimeWiseStatServiceAsync.list].
         */
        fun list(
            params: CampaignTimeWiseStatListParams
        ): CompletableFuture<HttpResponseFor<CampaignTimeWiseStatListResponse>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: CampaignTimeWiseStatListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CampaignTimeWiseStatListResponse>>
    }
}
