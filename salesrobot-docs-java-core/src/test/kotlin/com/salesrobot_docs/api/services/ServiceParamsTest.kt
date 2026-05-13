// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.equalTo
import com.github.tomakehurst.wiremock.client.WireMock.ok
import com.github.tomakehurst.wiremock.client.WireMock.put
import com.github.tomakehurst.wiremock.client.WireMock.putRequestedFor
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.client.WireMock.verify
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.salesrobot_docs.api.client.SalesrobotDocsClient
import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.models.updatesingleprospect.SingleProspectSearchParams
import com.salesrobot_docs.api.models.updatesingleprospect.UpdateSingleProspectUpdateParams
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class ServiceParamsTest {

    private lateinit var client: SalesrobotDocsClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        client =
            SalesrobotDocsOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(put(anyUrl()).willReturn(ok("{}")))

        updateSingleProspectService.update(
            UpdateSingleProspectUpdateParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .prospectUuid("prospectUuid")
                .singleProspectSearchParams(
                    SingleProspectSearchParams.builder()
                        .companyName("companyName")
                        .customMap(
                            SingleProspectSearchParams.CustomMap.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .emailId("emailId")
                        .firstName("firstName")
                        .fullName("fullName")
                        .jobTitle("jobTitle")
                        .lastName("lastName")
                        .phoneNo("phoneNo")
                        .profilePhoto("profilePhoto")
                        .profileUrl("profileUrl")
                        .salesNavUrl("salesNavUrl")
                        .uniqueLinkedinId("uniqueLinkedinId")
                        .build()
                )
                .putAdditionalHeader("Secret-Header", "42")
                .putAdditionalQueryParam("secret_query_param", "42")
                .build()
        )

        verify(
            putRequestedFor(anyUrl())
                .withHeader("Secret-Header", equalTo("42"))
                .withQueryParam("secret_query_param", equalTo("42"))
        )
    }
}
