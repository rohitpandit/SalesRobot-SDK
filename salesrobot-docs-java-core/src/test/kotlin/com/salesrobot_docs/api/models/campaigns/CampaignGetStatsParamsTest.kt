// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.salesrobot_docs.api.core.http.QueryParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CampaignGetStatsParamsTest {

    @Test
    fun create() {
        CampaignGetStatsParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .addCampaignUuid("string")
            .date("date")
            .endDate("endDate")
            .addLinkedinAccount("string")
            .startDate("startDate")
            .weeksBack(0)
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            CampaignGetStatsParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .addCampaignUuid("string")
                .date("date")
                .endDate("endDate")
                .addLinkedinAccount("string")
                .startDate("startDate")
                .weeksBack(0)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            CampaignGetStatsParams.builder().linkedinAccountUuid("linkedinAccountUuid").build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun body() {
        val params =
            CampaignGetStatsParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .addCampaignUuid("string")
                .date("date")
                .endDate("endDate")
                .addLinkedinAccount("string")
                .startDate("startDate")
                .weeksBack(0)
                .build()

        val body = params._body()

        assertThat(body.campaignUuids().getOrNull()).containsExactly("string")
        assertThat(body.date()).contains("date")
        assertThat(body.endDate()).contains("endDate")
        assertThat(body.linkedinAccounts().getOrNull()).containsExactly("string")
        assertThat(body.startDate()).contains("startDate")
        assertThat(body.weeksBack()).contains(0)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CampaignGetStatsParams.builder().linkedinAccountUuid("linkedinAccountUuid").build()

        val body = params._body()
    }
}
