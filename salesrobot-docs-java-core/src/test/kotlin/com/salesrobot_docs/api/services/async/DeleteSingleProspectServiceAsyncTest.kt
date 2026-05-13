// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.deletesingleprospect.DeleteSingleProspectDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class DeleteSingleProspectServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val deleteSingleProspectServiceAsync = client.deleteSingleProspect()

        val baseApiResponseDtoStringFuture =
            deleteSingleProspectServiceAsync.delete(
                DeleteSingleProspectDeleteParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .prospectUuid("prospectUuid")
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
