// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.sendamessage.SendAMessageSendParams
import com.salesrobot_docs.api.models.sendamessage.SendAMessageSendResponse
import java.util.function.Consumer

/** Inbox management — synced messages, chat tagging, and sending messages */
interface SendAMessageService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SendAMessageService

    /** Send Message to a Prospect */
    fun send(): SendAMessageSendResponse = send(SendAMessageSendParams.none())

    /** @see send */
    fun send(
        params: SendAMessageSendParams = SendAMessageSendParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): SendAMessageSendResponse

    /** @see send */
    fun send(
        params: SendAMessageSendParams = SendAMessageSendParams.none()
    ): SendAMessageSendResponse = send(params, RequestOptions.none())

    /** @see send */
    fun send(requestOptions: RequestOptions): SendAMessageSendResponse =
        send(SendAMessageSendParams.none(), requestOptions)

    /**
     * A view of [SendAMessageService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SendAMessageService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/sendAMessage`, but is otherwise the same as
         * [SendAMessageService.send].
         */
        @MustBeClosed
        fun send(): HttpResponseFor<SendAMessageSendResponse> = send(SendAMessageSendParams.none())

        /** @see send */
        @MustBeClosed
        fun send(
            params: SendAMessageSendParams = SendAMessageSendParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<SendAMessageSendResponse>

        /** @see send */
        @MustBeClosed
        fun send(
            params: SendAMessageSendParams = SendAMessageSendParams.none()
        ): HttpResponseFor<SendAMessageSendResponse> = send(params, RequestOptions.none())

        /** @see send */
        @MustBeClosed
        fun send(requestOptions: RequestOptions): HttpResponseFor<SendAMessageSendResponse> =
            send(SendAMessageSendParams.none(), requestOptions)
    }
}
