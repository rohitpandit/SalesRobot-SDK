// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.addfromlisalesnavsearch.AddFromLisalesnavSearchImportProspectsParams
import com.salesrobot_docs.api.models.campaigns.settings.SearchDto
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AddFromLisalesnavSearchServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun importProspects() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val addFromLisalesnavSearchService = client.addFromLisalesnavSearch()

        val baseApiResponseDtoString =
            addFromLisalesnavSearchService.importProspects(
                AddFromLisalesnavSearchImportProspectsParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .campaignUuid("campaignUuid")
                    .searchDto(
                        SearchDto.builder()
                            .aiFilterEnabled(true)
                            .aiFilterId(0L)
                            .campaignFamily(SearchDto.CampaignFamily.HYBRID)
                            .collectContactInfo(true)
                            .addConnectionLevel("string")
                            .createSopOnCampaignStart(true)
                            .dontAddIfInAnotherLinkedinAccountForMyUser(true)
                            .enrichData(true)
                            .eventMessageUrl("eventMessageUrl")
                            .fetchAllAtOnce(true)
                            .groupMessageUrl("groupMessageUrl")
                            .name("name")
                            .newTags("newTags")
                            .openInmailDiscover(true)
                            .premiumOnly(true)
                            .scraperLinkedinAccountUuid("scraperLinkedinAccountUuid")
                            .searchType("searchType")
                            .searchUrl("searchUrl")
                            .sendMessageUsingEvent(true)
                            .sendMessageUsingGroup(true)
                            .sopGoal("sopGoal")
                            .build()
                    )
                    .build()
            )

        baseApiResponseDtoString.validate()
    }
}
