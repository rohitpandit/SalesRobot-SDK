// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.addfromcsv.AddFromCsvImportParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AddFromCsvServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun import_() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val addFromCsvService = client.addFromCsv()

        val baseApiResponseDtoString =
            addFromCsvService.import_(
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

        baseApiResponseDtoString.validate()
    }
}
