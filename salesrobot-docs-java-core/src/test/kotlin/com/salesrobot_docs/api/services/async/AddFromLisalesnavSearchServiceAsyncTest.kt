// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.addfromlisalesnavsearch.AddFromLisalesnavSearchImportProspectsParams
import com.salesrobot_docs.api.models.campaigns.settings.SearchDto
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AddFromLisalesnavSearchServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun importProspects() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val addFromLisalesnavSearchServiceAsync = client.addFromLisalesnavSearch()

        val baseApiResponseDtoStringFuture =
            addFromLisalesnavSearchServiceAsync.importProspects(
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

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
