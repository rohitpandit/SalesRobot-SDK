// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.google.errorprone.annotations.MustBeClosed
import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.models.addfromcsv.AddFromCsvImportParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import java.util.function.Consumer

/** Campaign management — create, list, configure, start, pause, and monitor campaigns */
interface AddFromCsvService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): AddFromCsvService

    /** Import Prospects From CSV */
    fun import_(params: AddFromCsvImportParams): BaseApiResponseDtoString =
        import_(params, RequestOptions.none())

    /** @see import_ */
    fun import_(
        params: AddFromCsvImportParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BaseApiResponseDtoString

    /** A view of [AddFromCsvService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): AddFromCsvService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /api/add-from-csv`, but is otherwise the same as
         * [AddFromCsvService.import_].
         */
        @MustBeClosed
        fun import_(params: AddFromCsvImportParams): HttpResponseFor<BaseApiResponseDtoString> =
            import_(params, RequestOptions.none())

        /** @see import_ */
        @MustBeClosed
        fun import_(
            params: AddFromCsvImportParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BaseApiResponseDtoString>
    }
}
