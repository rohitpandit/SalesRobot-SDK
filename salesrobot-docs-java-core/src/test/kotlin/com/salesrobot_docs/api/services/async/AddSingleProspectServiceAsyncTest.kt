// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.models.addsingleprospect.AddSingleProspectCreateParams
import com.salesrobot_docs.api.models.updatesingleprospect.SingleProspectSearchParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AddSingleProspectServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val addSingleProspectServiceAsync = client.addSingleProspect()

        val baseApiResponseDtoStringFuture =
            addSingleProspectServiceAsync.create(
                AddSingleProspectCreateParams.builder()
                    .campaignUuid("campaignUuid")
                    .linkedinAccountUuid("linkedinAccountUuid")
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
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
