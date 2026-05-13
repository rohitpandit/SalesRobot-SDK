// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.campaigns.CampaignCreateParams
import com.salesrobot_docs.api.models.campaigns.CampaignDeleteProspectsParams
import com.salesrobot_docs.api.models.campaigns.CampaignGetStatsParams
import com.salesrobot_docs.api.models.campaigns.CampaignListParams
import com.salesrobot_docs.api.models.campaigns.CampaignPauseForProspectParams
import com.salesrobot_docs.api.models.campaigns.CampaignPauseResumeParams
import com.salesrobot_docs.api.models.campaigns.CampaignUpdateProspectParams
import com.salesrobot_docs.api.models.campaigns.LinkedinProspect
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class CampaignServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val campaignServiceAsync = client.campaigns()

        val baseApiResponseDtoStringFuture =
            campaignServiceAsync.create(
                CampaignCreateParams.builder()
                    .queryLinkedinAccountUuid("linkedinAccountUuid")
                    .allSelected(true)
                    .campaignFamily(CampaignCreateParams.CampaignFamily.HYBRID)
                    .campaignName("campaignName")
                    .campaignType(CampaignCreateParams.CampaignType.SALES_GPT_SCRATCH)
                    .collectContactInfo(true)
                    .addCompanyName("string")
                    .addConnectionLevel("string")
                    .enrichData(true)
                    .fetchFinished(true)
                    .groupUrl("groupUrl")
                    .isBulkCampaign(true)
                    .addJobTitle("string")
                    .bodyLinkedinAccountUuid("linkedinAccountUuid")
                    .nylasAccountUuid("nylasAccountUuid")
                    .addPoolProspectUuidList("string")
                    .premiumOnly(true)
                    .prospectParams(
                        CampaignUpdateProspectParams.builder()
                            .allSelected(true)
                            .blacklisted(true)
                            .bulkCampaignProspect(true)
                            .addCampaignUuid("string")
                            .addCompanyName("string")
                            .emailAvailable(true)
                            .addExecutableStatusList("string")
                            .addJobTitle("string")
                            .addLastActivityList(
                                CampaignUpdateProspectParams.LastActivityList.CONNECTED
                            )
                            .addLastActivityListOrg("string")
                            .noReplyYet(true)
                            .pause(true)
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
                            .searchAcrossCampaigns(true)
                            .addSearchedTag("string")
                            .searchTerm("searchTerm")
                            .addSelectedProspectUuid("string")
                            .addSequenceStep(0)
                            .addUnwantedTag("string")
                            .build()
                    )
                    .addRunnerAccountUuidList("string")
                    .addRunnerLinkedinAccountUuidList("string")
                    .addRunnerNylasAccountUuidList("string")
                    .searchStr("searchStr")
                    .skipDuplicate(true)
                    .source("source")
                    .startCampaignNow(true)
                    .tags("tags")
                    .templateUuid("templateUuid")
                    .unwantedTags("unwantedTags")
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val campaignServiceAsync = client.campaigns()

        val baseApiResponseDtoPagenationFuture =
            campaignServiceAsync.list(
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
                            .addSource(
                                CampaignListParams.Params.Source.IMPORTED_FROM_LINKEDIN_SEARCH
                            )
                            .build()
                    )
                    .build()
            )

        val baseApiResponseDtoPagenation = baseApiResponseDtoPagenationFuture.get()
        baseApiResponseDtoPagenation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deleteProspects() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val campaignServiceAsync = client.campaigns()

        val baseApiResponseDtoStringFuture =
            campaignServiceAsync.deleteProspects(
                CampaignDeleteProspectsParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .campaignUpdateProspectParams(
                        CampaignUpdateProspectParams.builder()
                            .allSelected(true)
                            .blacklisted(true)
                            .bulkCampaignProspect(true)
                            .addCampaignUuid("string")
                            .addCompanyName("string")
                            .emailAvailable(true)
                            .addExecutableStatusList("string")
                            .addJobTitle("string")
                            .addLastActivityList(
                                CampaignUpdateProspectParams.LastActivityList.CONNECTED
                            )
                            .addLastActivityListOrg("string")
                            .noReplyYet(true)
                            .pause(true)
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
                            .searchAcrossCampaigns(true)
                            .addSearchedTag("string")
                            .searchTerm("searchTerm")
                            .addSelectedProspectUuid("string")
                            .addSequenceStep(0)
                            .addUnwantedTag("string")
                            .build()
                    )
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun getStats() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val campaignServiceAsync = client.campaigns()

        val responseFuture =
            campaignServiceAsync.getStats(
                CampaignGetStatsParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .addCampaignUuid("string")
                    .date("date")
                    .endDate("endDate")
                    .addLinkedinAccount("string")
                    .startDate("startDate")
                    .weeksBack(0)
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun pauseForProspect() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val campaignServiceAsync = client.campaigns()

        val baseApiResponseDtoStringFuture =
            campaignServiceAsync.pauseForProspect(
                CampaignPauseForProspectParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .pause(true)
                    .prospectUuid("prospectUuid")
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun pauseResume() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val campaignServiceAsync = client.campaigns()

        val baseApiResponseDtoStringFuture =
            campaignServiceAsync.pauseResume(
                CampaignPauseResumeParams.builder()
                    .campaignUuid("campaignUuid")
                    .continueStartedCampaign(true)
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .pause(true)
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
