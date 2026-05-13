// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async.campaigns

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.campaigns.LinkedinProspect
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectGetExecutionDetailsParams
import com.salesrobot_docs.api.models.campaigns.prospects.ProspectListParams
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ProspectServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val prospectServiceAsync = client.campaigns().prospects()

        val baseApiResponseDtoPagenationFuture =
            prospectServiceAsync.list(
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
                            .addLastActivityList(
                                ProspectListParams.Params.LastActivityList.CONNECTED
                            )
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
            )

        val baseApiResponseDtoPagenation = baseApiResponseDtoPagenationFuture.get()
        baseApiResponseDtoPagenation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun getExecutionDetails() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val prospectServiceAsync = client.campaigns().prospects()

        val responseFuture =
            prospectServiceAsync.getExecutionDetails(
                ProspectGetExecutionDetailsParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .prospectUuid("prospectUuid")
                    .build()
            )

        val response = responseFuture.get()
        response.validate()
    }
}
