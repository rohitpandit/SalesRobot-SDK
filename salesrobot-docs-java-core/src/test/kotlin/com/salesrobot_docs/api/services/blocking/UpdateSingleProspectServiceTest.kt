// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.models.updatesingleprospect.SingleProspectSearchParams
import com.salesrobot_docs.api.models.updatesingleprospect.UpdateSingleProspectUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class UpdateSingleProspectServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val updateSingleProspectService = client.updateSingleProspect()

        val baseApiResponseDtoString =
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
                    .build()
            )

        baseApiResponseDtoString.validate()
    }
}
