// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.models.addsingleprospect.AddSingleProspectCreateParams
import com.salesrobot_docs.api.models.updatesingleprospect.SingleProspectSearchParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class AddSingleProspectServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val addSingleProspectService = client.addSingleProspect()

        val baseApiResponseDtoString =
            addSingleProspectService.create(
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

        baseApiResponseDtoString.validate()
    }
}
