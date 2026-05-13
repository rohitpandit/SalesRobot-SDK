// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.sendamessage.SendAMessageSendParams
import com.salesrobot_docs.api.models.sendamessage.SendAMessageSendResponse
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** Inbox management — synced messages, chat tagging, and sending messages */
interface SendAMessageServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SendAMessageServiceAsync

    /** Send Message to a Prospect */
    fun send(): CompletableFuture<SendAMessageSendResponse> = send(SendAMessageSendParams.none())

    /** @see send */
    fun send(
        params: SendAMessageSendParams = SendAMessageSendParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<SendAMessageSendResponse>

    /** @see send */
    fun send(
        params: SendAMessageSendParams = SendAMessageSendParams.none()
    ): CompletableFuture<SendAMessageSendResponse> = send(params, RequestOptions.none())

    /** @see send */
    fun send(requestOptions: RequestOptions): CompletableFuture<SendAMessageSendResponse> =
        send(SendAMessageSendParams.none(), requestOptions)

    /**
     * A view of [SendAMessageServiceAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SendAMessageServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/sendAMessage`, but is otherwise the same as
         * [SendAMessageServiceAsync.send].
         */
        fun send(): CompletableFuture<HttpResponseFor<SendAMessageSendResponse>> =
            send(SendAMessageSendParams.none())

        /** @see send */
        fun send(
            params: SendAMessageSendParams = SendAMessageSendParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<SendAMessageSendResponse>>

        /** @see send */
        fun send(
            params: SendAMessageSendParams = SendAMessageSendParams.none()
        ): CompletableFuture<HttpResponseFor<SendAMessageSendResponse>> =
            send(params, RequestOptions.none())

        /** @see send */
        fun send(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<SendAMessageSendResponse>> =
            send(SendAMessageSendParams.none(), requestOptions)
    }
}
