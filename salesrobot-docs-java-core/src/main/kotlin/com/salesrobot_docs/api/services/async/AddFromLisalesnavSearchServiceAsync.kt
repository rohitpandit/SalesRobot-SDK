// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.addfromlisalesnavsearch.AddFromLisalesnavSearchImportProspectsParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
interface AddFromLisalesnavSearchServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AddFromLisalesnavSearchServiceAsync

    /** Import Prospects From LinkedIn URL */
    fun importProspects(
        params: AddFromLisalesnavSearchImportProspectsParams
    ): CompletableFuture<BaseApiResponseDtoString> = importProspects(params, RequestOptions.none())

    /** @see importProspects */
    fun importProspects(
        params: AddFromLisalesnavSearchImportProspectsParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /**
     * A view of [AddFromLisalesnavSearchServiceAsync] that provides access to raw HTTP responses
     * for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AddFromLisalesnavSearchServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/add-from-lisalesnav-search`, but is otherwise
         * the same as [AddFromLisalesnavSearchServiceAsync.importProspects].
         */
        fun importProspects(
            params: AddFromLisalesnavSearchImportProspectsParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            importProspects(params, RequestOptions.none())

        /** @see importProspects */
        fun importProspects(
            params: AddFromLisalesnavSearchImportProspectsParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>
    }
}
