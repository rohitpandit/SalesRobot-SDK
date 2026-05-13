// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns.prospects

import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.models.campaigns.LinkedinProspect
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProspectListParamsTest {

    @Test
    fun create() {
        ProspectListParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .p(Pageable.builder().page(0).size(1).addSort("string").build())
            .params(
                ProspectListParams.Params.builder()
                    .blacklisted(true)
                    .bulkCampaignProspect(true)
                    .addCampaignUuid("string")
                    .addCompanyName("string")
                    .emailAvailable(true)
                    .addExecutableStatusList("string")
                    .addJobTitle("string")
                    .addLastActivityList(ProspectListParams.Params.LastActivityList.CONNECTED)
                    .addLastActivityListOrg("string")
                    .noReplyYet(true)
                    .premiumOnly(true)
                    .addProspectIdList(0L)
                    .addProspectList(
                        LinkedinProspect.builder()
                            .id(0L)
                            .bulkCampaignUuid("bulkCampaignUuid")
                            .campaignUuid("campaignUUID")
                            .canBeSentUsingEmail(true)
                            .chatImageUrl("chatImageUrl")
                            .companyDomain("companyDomain")
                            .companyName("companyName")
                            .connectionLevel("connectionLevel")
                            .contactInfoScraped(true)
                            .createdTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .currentExecutionStep(0)
                            .description("description")
                            .firstName("firstName")
                            .fullName("fullName")
                            .groupMessageAccepted(true)
                            .hasBeenAddedToAnExecutableSequence(true)
                            .hasBeenScrapped(true)
                            .inMailRejected(true)
                            .inMailSent(true)
                            .isBlackListed(true)
                            .isConnected(true)
                            .isDemoProspect(true)
                            .isEmailReplied(true)
                            .isOpen(true)
                            .isOpportunity(true)
                            .isPremium(true)
                            .isReplied(true)
                            .jobTitle("jobTitle")
                            .lastName("lastName")
                            .linkedinAccountUuid("linkedinAccountUuid")
                            .linkedinEmailId("linkedinEmailId")
                            .mappedCustomStringFields("mappedCustomStringFields")
                            .nylasAccountUuid("nylasAccountUuid")
                            .profilePhoto("profilePhoto")
                            .profileUrl("profileUrl")
                            .prospectUuid("prospectUuid")
                            .salesNavProfileUrl("salesNavProfileUrl")
                            .secondUniqueLinkedinId("secondUniqueLinkedinId")
                            .sentUsingEmail(true)
                            .smartleadLeadId("smartleadLeadId")
                            .unipileInvitationId("unipileInvitationId")
                            .uniqueLinkedinId("uniqueLinkedinId")
                            .build()
                    )
                    .addProspectUuid("string")
                    .searchAcrossCampaigns(true)
                    .addSearchedTag("string")
                    .searchTerm("searchTerm")
                    .addSequenceStep(0)
                    .addUnwantedTag("string")
                    .build()
            )
            .campaignUuid("campaignUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            ProspectListParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .p(Pageable.builder().page(0).size(1).addSort("string").build())
                .params(
                    ProspectListParams.Params.builder()
                        .blacklisted(true)
                        .bulkCampaignProspect(true)
                        .addCampaignUuid("string")
                        .addCompanyName("string")
                        .emailAvailable(true)
                        .addExecutableStatusList("string")
                        .addJobTitle("string")
                        .addLastActivityList(ProspectListParams.Params.LastActivityList.CONNECTED)
                        .addLastActivityListOrg("string")
                        .noReplyYet(true)
                        .premiumOnly(true)
                        .addProspectIdList(0L)
                        .addProspectList(
                            LinkedinProspect.builder()
                                .id(0L)
                                .bulkCampaignUuid("bulkCampaignUuid")
                                .campaignUuid("campaignUUID")
                                .canBeSentUsingEmail(true)
                                .chatImageUrl("chatImageUrl")
                                .companyDomain("companyDomain")
                                .companyName("companyName")
                                .connectionLevel("connectionLevel")
                                .contactInfoScraped(true)
                                .createdTime(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .currentExecutionStep(0)
                                .description("description")
                                .firstName("firstName")
                                .fullName("fullName")
                                .groupMessageAccepted(true)
                                .hasBeenAddedToAnExecutableSequence(true)
                                .hasBeenScrapped(true)
                                .inMailRejected(true)
                                .inMailSent(true)
                                .isBlackListed(true)
                                .isConnected(true)
                                .isDemoProspect(true)
                                .isEmailReplied(true)
                                .isOpen(true)
                                .isOpportunity(true)
                                .isPremium(true)
                                .isReplied(true)
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .linkedinAccountUuid("linkedinAccountUuid")
                                .linkedinEmailId("linkedinEmailId")
                                .mappedCustomStringFields("mappedCustomStringFields")
                                .nylasAccountUuid("nylasAccountUuid")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .prospectUuid("prospectUuid")
                                .salesNavProfileUrl("salesNavProfileUrl")
                                .secondUniqueLinkedinId("secondUniqueLinkedinId")
                                .sentUsingEmail(true)
                                .smartleadLeadId("smartleadLeadId")
                                .unipileInvitationId("unipileInvitationId")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .addProspectUuid("string")
                        .searchAcrossCampaigns(true)
                        .addSearchedTag("string")
                        .searchTerm("searchTerm")
                        .addSequenceStep(0)
                        .addUnwantedTag("string")
                        .build()
                )
                .campaignUuid("campaignUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("p[page]", "0")
                    .put("p[size]", "1")
                    .put("p[sort]", listOf("string").joinToString(","))
                    .put("params[blacklisted]", "true")
                    .put("params[bulkCampaignProspect]", "true")
                    .put("params[campaignUuids]", listOf("string").joinToString(","))
                    .put("params[companyNames]", listOf("string").joinToString(","))
                    .put("params[emailAvailable]", "true")
                    .put("params[executableStatusList]", listOf("string").joinToString(","))
                    .put("params[jobTitles]", listOf("string").joinToString(","))
                    .put("params[lastActivityList]", listOf("CONNECTED").joinToString(","))
                    .put("params[lastActivityListOrg]", listOf("string").joinToString(","))
                    .put("params[noReplyYet]", "true")
                    .put("params[premiumOnly]", "true")
                    .put("params[prospectIdList]", listOf("0").joinToString(","))
                    .put(
                        "params[prospectList]",
                        listOf(
                                "0",
                                "bulkCampaignUuid",
                                "campaignUUID",
                                "true",
                                "chatImageUrl",
                                "companyDomain",
                                "companyName",
                                "connectionLevel",
                                "true",
                                "2019-12-27T18:11:19.117Z",
                                "0",
                                "description",
                                "firstName",
                                "fullName",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "true",
                                "jobTitle",
                                "lastName",
                                "linkedinAccountUuid",
                                "linkedinEmailId",
                                "mappedCustomStringFields",
                                "nylasAccountUuid",
                                "profilePhoto",
                                "profileUrl",
                                "prospectUuid",
                                "salesNavProfileUrl",
                                "secondUniqueLinkedinId",
                                "true",
                                "smartleadLeadId",
                                "unipileInvitationId",
                                "uniqueLinkedinId",
                            )
                            .joinToString(","),
                    )
                    .put("params[prospectUuids]", listOf("string").joinToString(","))
                    .put("params[searchAcrossCampaigns]", "true")
                    .put("params[searchedTags]", listOf("string").joinToString(","))
                    .put("params[searchTerm]", "searchTerm")
                    .put("params[sequenceSteps]", listOf("0").joinToString(","))
                    .put("params[unwantedTags]", listOf("string").joinToString(","))
                    .put("campaignUuid", "campaignUuid")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            ProspectListParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .p(Pageable.builder().build())
                .params(ProspectListParams.Params.builder().build())
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }
}
