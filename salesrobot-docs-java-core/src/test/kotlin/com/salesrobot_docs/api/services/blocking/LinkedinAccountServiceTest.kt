// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountGetAuthUrlParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountListParams
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class LinkedinAccountServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val linkedinAccountService = client.linkedinAccounts()

        val baseApiResponseDtoPagenation =
            linkedinAccountService.list(
                LinkedinAccountListParams.builder()
                    .p(Pageable.builder().page(0).size(1).addSort("string").build())
                    .params(
                        LinkedinAccountListParams.Params.builder()
                            .cookieExpired(true)
                            .addEmailAccountUuid("string")
                            .emailDisconnected(true)
                            .addExcludeTagList("string")
                            .addHealthStatusList(
                                LinkedinAccountListParams.Params.HealthStatusList.HEALTHY
                            )
                            .addLicenceStatusList(
                                LinkedinAccountListParams.Params.LicenceStatusList.TRIAL_ACTIVE
                            )
                            .addLinkedinAccountName("string")
                            .addLinkedinAccountUuid("string")
                            .maxRange(0)
                            .minRange(0)
                            .noLinkedinAccount(true)
                            .searchTerm("searchTerm")
                            .addSmartleadAccountId(0L)
                            .addTagList("string")
                            .build()
                    )
                    .build()
            )

        baseApiResponseDtoPagenation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun checkEmail() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val linkedinAccountService = client.linkedinAccounts()

        val response =
            linkedinAccountService.checkEmail(
                LinkedinAccountCheckEmailParams.builder()
                    .billAccount(true)
                    .cookies("cookies")
                    .addDisconnectedAccountUuid("string")
                    .editAccount(true)
                    .emailId("emailId")
                    .isRecruiterLogin(true)
                    .isSalesNavActive(true)
                    .liAtCookie("liAtCookie")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .nameOnLinkedinAccount("nameOnLinkedinAccount")
                    .password("password")
                    .profilePictureUrl("profilePictureUrl")
                    .profileUrl("profileUrl")
                    .proxyLocation("proxyLocation")
                    .proxyUrl("proxyUrl")
                    .userAgent("userAgent")
                    .watcherName("watcherName")
                    .build()
            )

        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun getAuthUrl() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val linkedinAccountService = client.linkedinAccounts()

        val baseApiResponseDtoString =
            linkedinAccountService.getAuthUrl(
                LinkedinAccountGetAuthUrlParams.builder()
                    .billAccount(true)
                    .domain("domain")
                    .editAccount(true)
                    .emailId("emailId")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .path("path")
                    .timeZone("timeZone")
                    .build()
            )

        baseApiResponseDtoString.validate()
    }
}
