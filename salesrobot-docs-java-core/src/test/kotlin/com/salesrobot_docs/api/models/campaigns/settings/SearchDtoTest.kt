// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns.settings

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SearchDtoTest {

    @Test
    fun create() {
        val searchDto =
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

        assertThat(searchDto.aiFilterEnabled()).contains(true)
        assertThat(searchDto.aiFilterId()).contains(0L)
        assertThat(searchDto.campaignFamily()).contains(SearchDto.CampaignFamily.HYBRID)
        assertThat(searchDto.collectContactInfo()).contains(true)
        assertThat(searchDto.connectionLevels().getOrNull()).containsExactly("string")
        assertThat(searchDto.createSopOnCampaignStart()).contains(true)
        assertThat(searchDto.dontAddIfInAnotherLinkedinAccountForMyUser()).contains(true)
        assertThat(searchDto.enrichData()).contains(true)
        assertThat(searchDto.eventMessageUrl()).contains("eventMessageUrl")
        assertThat(searchDto.fetchAllAtOnce()).contains(true)
        assertThat(searchDto.groupMessageUrl()).contains("groupMessageUrl")
        assertThat(searchDto.name()).contains("name")
        assertThat(searchDto.newTags()).contains("newTags")
        assertThat(searchDto.openInmailDiscover()).contains(true)
        assertThat(searchDto.premiumOnly()).contains(true)
        assertThat(searchDto.scraperLinkedinAccountUuid()).contains("scraperLinkedinAccountUuid")
        assertThat(searchDto.searchType()).contains("searchType")
        assertThat(searchDto.searchUrl()).contains("searchUrl")
        assertThat(searchDto.sendMessageUsingEvent()).contains(true)
        assertThat(searchDto.sendMessageUsingGroup()).contains(true)
        assertThat(searchDto.sopGoal()).contains("sopGoal")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val searchDto =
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

        val roundtrippedSearchDto =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(searchDto),
                jacksonTypeRef<SearchDto>(),
            )

        assertThat(roundtrippedSearchDto).isEqualTo(searchDto)
    }
}
