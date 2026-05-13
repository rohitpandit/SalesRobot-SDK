// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CampaignListParamsTest {

    @Test
    fun create() {
        CampaignListParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .p(Pageable.builder().page(0).size(1).addSort("string").build())
            .params(
                CampaignListParams.Params.builder()
                    .addCampaignStatus(CampaignListParams.Params.CampaignStatus.CREATED)
                    .customerUuid("customerUuid")
                    .isAlive(true)
                    .isArchived(true)
                    .isBulk(true)
                    .searchTerm("searchTerm")
                    .addSource(CampaignListParams.Params.Source.IMPORTED_FROM_LINKEDIN_SEARCH)
                    .build()
            )
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            CampaignListParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .p(Pageable.builder().page(0).size(1).addSort("string").build())
                .params(
                    CampaignListParams.Params.builder()
                        .addCampaignStatus(CampaignListParams.Params.CampaignStatus.CREATED)
                        .customerUuid("customerUuid")
                        .isAlive(true)
                        .isArchived(true)
                        .isBulk(true)
                        .searchTerm("searchTerm")
                        .addSource(CampaignListParams.Params.Source.IMPORTED_FROM_LINKEDIN_SEARCH)
                        .build()
                )
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("p[page]", "0")
                    .put("p[size]", "1")
                    .put("p[sort]", listOf("string").joinToString(","))
                    .put("params[campaignStatus]", listOf("CREATED").joinToString(","))
                    .put("params[customerUuid]", "customerUuid")
                    .put("params[isAlive]", "true")
                    .put("params[isArchived]", "true")
                    .put("params[isBulk]", "true")
                    .put("params[searchTerm]", "searchTerm")
                    .put(
                        "params[source]",
                        listOf("IMPORTED_FROM_LINKEDIN_SEARCH").joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            CampaignListParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .p(Pageable.builder().build())
                .params(CampaignListParams.Params.builder().build())
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }
}
