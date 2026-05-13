// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.deletesingleprospect.DeleteSingleProspectDeleteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class DeleteSingleProspectServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun delete() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val deleteSingleProspectService = client.deleteSingleProspect()

        val baseApiResponseDtoString =
            deleteSingleProspectService.delete(
                DeleteSingleProspectDeleteParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .prospectUuid("prospectUuid")
                    .build()
            )

        baseApiResponseDtoString.validate()
    }
}
