// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.campaigns

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.campaigns.settings.SearchDto
import com.salesrobot_docs.api.models.campaigns.settings.SettingUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SettingServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val settingServiceAsync = client.campaigns().settings()

        val baseApiResponseDtoStringFuture =
            settingServiceAsync.update(
                SettingUpdateParams.builder()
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
