// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.settings.SettingCreateQuotaParams
import com.salesrobot_docs.api.models.settings.SettingDeletePendingInviteParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.function.Consumer

/** Account settings — blacklist, schedule, quota, and pending invite management */
interface SettingService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SettingService

    /** Quota Setting */
    fun createQuota(params: SettingCreateQuotaParams): BaseApiResponseDtoString =
        createQuota(params, RequestOptions.none())

    /** @see createQuota */
    fun createQuota(
        params: SettingCreateQuotaParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** Delete Pending Invites */
    fun deletePendingInvite(params: SettingDeletePendingInviteParams): BaseApiResponseDtoString =
        deletePendingInvite(params, RequestOptions.none())

    /** @see deletePendingInvite */
    fun deletePendingInvite(
        params: SettingDeletePendingInviteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** A view of [SettingService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): SettingService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/settings/quota`, but is otherwise the same as
         * [SettingService.createQuota].
         */
        @MustBeClosed
        fun createQuota(
            params: SettingCreateQuotaParams
        ): HttpResponseFor<BaseApiResponseDtoString> = createQuota(params, RequestOptions.none())

        /** @see createQuota */
        @MustBeClosed
        fun createQuota(
            params: SettingCreateQuotaParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>

        /**
         * Returns a raw HTTP response for `post /api/settings/pendingInvite`, but is otherwise the
         * same as [SettingService.deletePendingInvite].
         */
        @MustBeClosed
        fun deletePendingInvite(
            params: SettingDeletePendingInviteParams
        ): HttpResponseFor<BaseApiResponseDtoString> =
            deletePendingInvite(params, RequestOptions.none())

        /** @see deletePendingInvite */
        @MustBeClosed
        fun deletePendingInvite(
            params: SettingDeletePendingInviteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>
    }
}
