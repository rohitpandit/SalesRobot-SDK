// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.addfromcsv.AddFromCsvImportParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AddFromCsvServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun import_() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val addFromCsvServiceAsync = client.addFromCsv()

        val baseApiResponseDtoStringFuture =
            addFromCsvServiceAsync.import_(
                AddFromCsvImportParams.builder()
                    .campaignUuid("campaignUuid")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .campaignFamily(AddFromCsvImportParams.CampaignFamily.HYBRID)
                    .collectContactInfo(true)
                    .dontAddIfInAnotherLinkedinAccountForMyUser(true)
                    .enrichData(true)
                    .groupMessageUrl("groupMessageUrl")
                    .name("name")
                    .newTags("newTags")
                    .addProspectData(
                        AddFromCsvImportParams.ProspectData.builder()
                            .name("name")
                            .originalName("originalName")
                            .addValue("string")
                            .build()
                    )
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
