// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CampaignPauseResumeParamsTest {

    @Test
    fun create() {
        CampaignPauseResumeParams.builder()
            .campaignUuid("campaignUuid")
            .continueStartedCampaign(true)
            .linkedinAccountUuid("linkedinAccountUuid")
            .pause(true)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            CampaignPauseResumeParams.builder()
                .campaignUuid("campaignUuid")
                .continueStartedCampaign(true)
                .linkedinAccountUuid("linkedinAccountUuid")
                .pause(true)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("campaignUuid", "campaignUuid")
                    .put("continueStartedCampaign", "true")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("pause", "true")
                    .build()
            )
    }
}
