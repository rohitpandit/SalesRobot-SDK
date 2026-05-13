// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailResponse
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountGetAuthUrlParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountListParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.async.linkedinaccounts.TagServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
interface LinkedinAccountServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LinkedinAccountServiceAsync

    /** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
    fun tags(): TagServiceAsync

    /** Get All LinkedIn Accounts */
    fun list(params: LinkedinAccountListParams): CompletableFuture<BaseApiResponseDtoPagenation> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: LinkedinAccountListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoPagenation>

    /** Check LinkedIn Email If Account Exists */
    fun checkEmail(): CompletableFuture<LinkedinAccountCheckEmailResponse> =
        checkEmail(LinkedinAccountCheckEmailParams.none())

    /** @see checkEmail */
    fun checkEmail(
        params: LinkedinAccountCheckEmailParams = LinkedinAccountCheckEmailParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<LinkedinAccountCheckEmailResponse>

    /** @see checkEmail */
    fun checkEmail(
        params: LinkedinAccountCheckEmailParams = LinkedinAccountCheckEmailParams.none()
    ): CompletableFuture<LinkedinAccountCheckEmailResponse> =
        checkEmail(params, RequestOptions.none())

    /** @see checkEmail */
    fun checkEmail(
        requestOptions: RequestOptions
    ): CompletableFuture<LinkedinAccountCheckEmailResponse> =
        checkEmail(LinkedinAccountCheckEmailParams.none(), requestOptions)

    /** Get Auth URL */
    fun getAuthUrl(): CompletableFuture<BaseApiResponseDtoString> =
        getAuthUrl(LinkedinAccountGetAuthUrlParams.none())

    /** @see getAuthUrl */
    fun getAuthUrl(
        params: LinkedinAccountGetAuthUrlParams = LinkedinAccountGetAuthUrlParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BaseApiResponseDtoString>

    /** @see getAuthUrl */
    fun getAuthUrl(
        params: LinkedinAccountGetAuthUrlParams = LinkedinAccountGetAuthUrlParams.none()
    ): CompletableFuture<BaseApiResponseDtoString> = getAuthUrl(params, RequestOptions.none())

    /** @see getAuthUrl */
    fun getAuthUrl(requestOptions: RequestOptions): CompletableFuture<BaseApiResponseDtoString> =
        getAuthUrl(LinkedinAccountGetAuthUrlParams.none(), requestOptions)

    /**
     * A view of [LinkedinAccountServiceAsync] that provides access to raw HTTP responses for each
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
        ): LinkedinAccountServiceAsync.WithRawResponse

        /**
         * LinkedIn account management — list accounts, check emails, authenticate, and tag accounts
         */
        fun tags(): TagServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/linkedinAccounts`, but is otherwise the same as
         * [LinkedinAccountServiceAsync.list].
         */
        fun list(
            params: LinkedinAccountListParams
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoPagenation>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: LinkedinAccountListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoPagenation>>

        /**
         * Returns a raw HTTP response for `post /api/linkedin_account/check_email`, but is
         * otherwise the same as [LinkedinAccountServiceAsync.checkEmail].
         */
        fun checkEmail(): CompletableFuture<HttpResponseFor<LinkedinAccountCheckEmailResponse>> =
            checkEmail(LinkedinAccountCheckEmailParams.none())

        /** @see checkEmail */
        fun checkEmail(
            params: LinkedinAccountCheckEmailParams = LinkedinAccountCheckEmailParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<LinkedinAccountCheckEmailResponse>>

        /** @see checkEmail */
        fun checkEmail(
            params: LinkedinAccountCheckEmailParams = LinkedinAccountCheckEmailParams.none()
        ): CompletableFuture<HttpResponseFor<LinkedinAccountCheckEmailResponse>> =
            checkEmail(params, RequestOptions.none())

        /** @see checkEmail */
        fun checkEmail(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<LinkedinAccountCheckEmailResponse>> =
            checkEmail(LinkedinAccountCheckEmailParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/linkedin/account/auth`, but is otherwise the
         * same as [LinkedinAccountServiceAsync.getAuthUrl].
         */
        fun getAuthUrl(): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            getAuthUrl(LinkedinAccountGetAuthUrlParams.none())

        /** @see getAuthUrl */
        fun getAuthUrl(
            params: LinkedinAccountGetAuthUrlParams = LinkedinAccountGetAuthUrlParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>>

        /** @see getAuthUrl */
        fun getAuthUrl(
            params: LinkedinAccountGetAuthUrlParams = LinkedinAccountGetAuthUrlParams.none()
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            getAuthUrl(params, RequestOptions.none())

        /** @see getAuthUrl */
        fun getAuthUrl(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> =
            getAuthUrl(LinkedinAccountGetAuthUrlParams.none(), requestOptions)
    }
}
