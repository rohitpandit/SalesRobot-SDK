// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.messagetags.MessageTagCreateParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.function.Consumer

/** Inbox management — synced messages, chat tagging, and sending messages */
interface MessageTagService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): MessageTagService

    /** Tag a Chat */
    fun create(params: MessageTagCreateParams): BaseApiResponseDtoString =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: MessageTagCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** A view of [MessageTagService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MessageTagService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/messageTags`, but is otherwise the same as
         * [MessageTagService.create].
         */
        @MustBeClosed
        fun create(params: MessageTagCreateParams): HttpResponseFor<BaseApiResponseDtoString> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: MessageTagCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>
    }
}
