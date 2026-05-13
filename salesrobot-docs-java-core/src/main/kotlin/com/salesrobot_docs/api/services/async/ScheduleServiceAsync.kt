// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.schedule.ScheduleCreateParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Account settings — blacklist, schedule, quota, and pending invite management */
interface ScheduleServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ScheduleServiceAsync

    /** Schedule Setting */
    fun create(params: ScheduleCreateParams): CompletableFuture<BaseApiResponseDtoString> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ScheduleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /**
     * A view of [ScheduleServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ScheduleServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/schedule`, but is otherwise the same as
         * [ScheduleServiceAsync.create].
         */
        fun create(
            params: ScheduleCreateParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ScheduleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>
    }
}
