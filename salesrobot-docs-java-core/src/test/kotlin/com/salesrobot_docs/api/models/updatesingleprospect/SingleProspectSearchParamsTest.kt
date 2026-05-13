// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.updatesingleprospect

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SingleProspectSearchParamsTest {

    @Test
    fun create() {
        val singleProspectSearchParams =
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

        assertThat(singleProspectSearchParams.companyName()).contains("companyName")
        assertThat(singleProspectSearchParams.customMap())
            .contains(
                SingleProspectSearchParams.CustomMap.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(singleProspectSearchParams.emailId()).contains("emailId")
        assertThat(singleProspectSearchParams.firstName()).contains("firstName")
        assertThat(singleProspectSearchParams.fullName()).contains("fullName")
        assertThat(singleProspectSearchParams.jobTitle()).contains("jobTitle")
        assertThat(singleProspectSearchParams.lastName()).contains("lastName")
        assertThat(singleProspectSearchParams.phoneNo()).contains("phoneNo")
        assertThat(singleProspectSearchParams.profilePhoto()).contains("profilePhoto")
        assertThat(singleProspectSearchParams.profileUrl()).contains("profileUrl")
        assertThat(singleProspectSearchParams.salesNavUrl()).contains("salesNavUrl")
        assertThat(singleProspectSearchParams.uniqueLinkedinId()).contains("uniqueLinkedinId")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val singleProspectSearchParams =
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

        val roundtrippedSingleProspectSearchParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(singleProspectSearchParams),
                jacksonTypeRef<SingleProspectSearchParams>(),
            )

        assertThat(roundtrippedSingleProspectSearchParams).isEqualTo(singleProspectSearchParams)
    }
}
