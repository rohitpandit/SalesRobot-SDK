// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailResponse
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountGetAuthUrlParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountListParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.blocking.linkedinaccounts.TagService
import java.util.function.Consumer

/** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
interface LinkedinAccountService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): LinkedinAccountService

    /** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
    fun tags(): TagService

    /** Get All LinkedIn Accounts */
    fun list(params: LinkedinAccountListParams): BaseApiResponseDtoPagenation =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: LinkedinAccountListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoPagenation

    /** Check LinkedIn Email If Account Exists */
    fun checkEmail(): LinkedinAccountCheckEmailResponse =
        checkEmail(LinkedinAccountCheckEmailParams.none())

    /** @see checkEmail */
    fun checkEmail(
        params: LinkedinAccountCheckEmailParams = LinkedinAccountCheckEmailParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): LinkedinAccountCheckEmailResponse

    /** @see checkEmail */
    fun checkEmail(
        params: LinkedinAccountCheckEmailParams = LinkedinAccountCheckEmailParams.none()
    ): LinkedinAccountCheckEmailResponse = checkEmail(params, RequestOptions.none())

    /** @see checkEmail */
    fun checkEmail(requestOptions: RequestOptions): LinkedinAccountCheckEmailResponse =
        checkEmail(LinkedinAccountCheckEmailParams.none(), requestOptions)

    /** Get Auth URL */
    fun getAuthUrl(): BaseApiResponseDtoString = getAuthUrl(LinkedinAccountGetAuthUrlParams.none())

    /** @see getAuthUrl */
    fun getAuthUrl(
        params: LinkedinAccountGetAuthUrlParams = LinkedinAccountGetAuthUrlParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** @see getAuthUrl */
    fun getAuthUrl(
        params: LinkedinAccountGetAuthUrlParams = LinkedinAccountGetAuthUrlParams.none()
    ): BaseApiResponseDtoString = getAuthUrl(params, RequestOptions.none())

    /** @see getAuthUrl */
    fun getAuthUrl(requestOptions: RequestOptions): BaseApiResponseDtoString =
        getAuthUrl(LinkedinAccountGetAuthUrlParams.none(), requestOptions)

    /**
     * A view of [LinkedinAccountService] that provides access to raw HTTP responses for each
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
        ): LinkedinAccountService.WithRawResponse

        /**
         * LinkedIn account management — list accounts, check emails, authenticate, and tag accounts
         */
        fun tags(): TagService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /api/linkedinAccounts`, but is otherwise the same as
         * [LinkedinAccountService.list].
         */
        @MustBeClosed
        fun list(params: LinkedinAccountListParams): HttpResponseFor<BaseApiResponseDtoPagenation> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: LinkedinAccountListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoPagenation>

        /**
         * Returns a raw HTTP response for `post /api/linkedin_account/check_email`, but is
         * otherwise the same as [LinkedinAccountService.checkEmail].
         */
        @MustBeClosed
        fun checkEmail(): HttpResponseFor<LinkedinAccountCheckEmailResponse> =
            checkEmail(LinkedinAccountCheckEmailParams.none())

        /** @see checkEmail */
        @MustBeClosed
        fun checkEmail(
            params: LinkedinAccountCheckEmailParams = LinkedinAccountCheckEmailParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<LinkedinAccountCheckEmailResponse>

        /** @see checkEmail */
        @MustBeClosed
        fun checkEmail(
            params: LinkedinAccountCheckEmailParams = LinkedinAccountCheckEmailParams.none()
        ): HttpResponseFor<LinkedinAccountCheckEmailResponse> =
            checkEmail(params, RequestOptions.none())

        /** @see checkEmail */
        @MustBeClosed
        fun checkEmail(
            requestOptions: RequestOptions
        ): HttpResponseFor<LinkedinAccountCheckEmailResponse> =
            checkEmail(LinkedinAccountCheckEmailParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /api/linkedin/account/auth`, but is otherwise the
         * same as [LinkedinAccountService.getAuthUrl].
         */
        @MustBeClosed
        fun getAuthUrl(): HttpResponseFor<BaseApiResponseDtoString> =
            getAuthUrl(LinkedinAccountGetAuthUrlParams.none())

        /** @see getAuthUrl */
        @MustBeClosed
        fun getAuthUrl(
            params: LinkedinAccountGetAuthUrlParams = LinkedinAccountGetAuthUrlParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>

        /** @see getAuthUrl */
        @MustBeClosed
        fun getAuthUrl(
            params: LinkedinAccountGetAuthUrlParams = LinkedinAccountGetAuthUrlParams.none()
        ): HttpResponseFor<BaseApiResponseDtoString> = getAuthUrl(params, RequestOptions.none())

        /** @see getAuthUrl */
        @MustBeClosed
        fun getAuthUrl(requestOptions: RequestOptions): HttpResponseFor<BaseApiResponseDtoString> =
            getAuthUrl(LinkedinAccountGetAuthUrlParams.none(), requestOptions)
    }
}
