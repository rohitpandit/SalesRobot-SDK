// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.campaigntimewisestats.CampaignTimeWiseStatListParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CampaignTimeWiseStatServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val campaignTimeWiseStatService = client.campaignTimeWiseStats()

        val campaignTimeWiseStats =
            campaignTimeWiseStatService.list(
                CampaignTimeWiseStatListParams.builder()
                    .campaignUuid("campaignUuid")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        campaignTimeWiseStats.validate()
    }
}
