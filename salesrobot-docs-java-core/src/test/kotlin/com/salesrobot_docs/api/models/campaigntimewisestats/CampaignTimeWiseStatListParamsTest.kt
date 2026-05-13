// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigntimewisestats

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CampaignTimeWiseStatListParamsTest {

    @Test
    fun create() {
        CampaignTimeWiseStatListParams.builder()
            .campaignUuid("campaignUuid")
            .linkedinAccountUuid("linkedinAccountUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            CampaignTimeWiseStatListParams.builder()
                .campaignUuid("campaignUuid")
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("campaignUuid", "campaignUuid")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .build()
            )
    }
}
