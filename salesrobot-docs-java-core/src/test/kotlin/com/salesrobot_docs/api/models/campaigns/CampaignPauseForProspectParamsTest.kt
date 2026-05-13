// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CampaignPauseForProspectParamsTest {

    @Test
    fun create() {
        CampaignPauseForProspectParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .pause(true)
            .prospectUuid("prospectUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            CampaignPauseForProspectParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .pause(true)
                .prospectUuid("prospectUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("pause", "true")
                    .put("prospectUuid", "prospectUuid")
                    .build()
            )
    }
}
