// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.campaigntimewisestats.CampaignTimeWiseStatListParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CampaignTimeWiseStatServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val campaignTimeWiseStatServiceAsync = client.campaignTimeWiseStats()

        val campaignTimeWiseStatsFuture =
            campaignTimeWiseStatServiceAsync.list(
                CampaignTimeWiseStatListParams.builder()
                    .campaignUuid("campaignUuid")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        val campaignTimeWiseStats = campaignTimeWiseStatsFuture.get()
        campaignTimeWiseStats.validate()
    }
}
