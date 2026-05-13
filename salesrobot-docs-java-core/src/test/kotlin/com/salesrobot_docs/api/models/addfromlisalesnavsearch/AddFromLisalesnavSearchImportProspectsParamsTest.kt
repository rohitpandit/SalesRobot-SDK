// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.addfromlisalesnavsearch

import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.models.campaigns.settings.SearchDto
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AddFromLisalesnavSearchImportProspectsParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun queryParams() {
        val params =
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

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("campaignUuid", "campaignUuid")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            AddFromLisalesnavSearchImportProspectsParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .searchDto(SearchDto.builder().build())
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body)
            .isEqualTo(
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
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AddFromLisalesnavSearchImportProspectsParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .searchDto(SearchDto.builder().build())
                .build()

        val body = params._body()

        assertThat(body).isEqualTo(SearchDto.builder().build())
    }
}
