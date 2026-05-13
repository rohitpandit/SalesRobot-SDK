// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.updatesingleprospect

import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UpdateSingleProspectUpdateParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun queryParams() {
        val params =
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

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("prospectUuid", "prospectUuid")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            UpdateSingleProspectUpdateParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .prospectUuid("prospectUuid")
                .singleProspectSearchParams(SingleProspectSearchParams.builder().build())
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("prospectUuid", "prospectUuid")
                    .build()
            )
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body)
            .isEqualTo(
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
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            UpdateSingleProspectUpdateParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .prospectUuid("prospectUuid")
                .singleProspectSearchParams(SingleProspectSearchParams.builder().build())
                .build()

        val body = params._body()

        assertThat(body).isEqualTo(SingleProspectSearchParams.builder().build())
    }
}
