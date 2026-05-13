// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountGetAuthUrlParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountListParams
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class LinkedinAccountServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun list() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val linkedinAccountServiceAsync = client.linkedinAccounts()

        val baseApiResponseDtoPagenationFuture =
            linkedinAccountServiceAsync.list(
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

        val baseApiResponseDtoPagenation = baseApiResponseDtoPagenationFuture.get()
        baseApiResponseDtoPagenation.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun checkEmail() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val linkedinAccountServiceAsync = client.linkedinAccounts()

        val responseFuture =
            linkedinAccountServiceAsync.checkEmail(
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

        val response = responseFuture.get()
        response.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun getAuthUrl() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val linkedinAccountServiceAsync = client.linkedinAccounts()

        val baseApiResponseDtoStringFuture =
            linkedinAccountServiceAsync.getAuthUrl(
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

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
