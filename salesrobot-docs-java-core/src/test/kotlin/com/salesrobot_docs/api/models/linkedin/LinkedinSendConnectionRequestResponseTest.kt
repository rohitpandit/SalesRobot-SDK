// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinSendConnectionRequestResponseTest {

    @Test
    fun create() {
        val linkedinSendConnectionRequestResponse =
            LinkedinSendConnectionRequestResponse.builder()
                .data(
                    LinkedinSendConnectionRequestResponse.Data.builder()
                        .failureReason("failureReason")
                        .invitationId("invitationId")
                        .profileData(
                            LinkedinSendConnectionRequestResponse.Data.ProfileData.builder()
                                .connectionLevel("connectionLevel")
                                .firstName("firstName")
                                .headline("headline")
                                .lastName("lastName")
                                .build()
                        )
                        .resolvedMessage("resolvedMessage")
                        .status("status")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(linkedinSendConnectionRequestResponse.data())
            .contains(
                LinkedinSendConnectionRequestResponse.Data.builder()
                    .failureReason("failureReason")
                    .invitationId("invitationId")
                    .profileData(
                        LinkedinSendConnectionRequestResponse.Data.ProfileData.builder()
                            .connectionLevel("connectionLevel")
                            .firstName("firstName")
                            .headline("headline")
                            .lastName("lastName")
                            .build()
                    )
                    .resolvedMessage("resolvedMessage")
                    .status("status")
                    .build()
            )
        assertThat(linkedinSendConnectionRequestResponse.message()).contains("message")
        assertThat(linkedinSendConnectionRequestResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val linkedinSendConnectionRequestResponse =
            LinkedinSendConnectionRequestResponse.builder()
                .data(
                    LinkedinSendConnectionRequestResponse.Data.builder()
                        .failureReason("failureReason")
                        .invitationId("invitationId")
                        .profileData(
                            LinkedinSendConnectionRequestResponse.Data.ProfileData.builder()
                                .connectionLevel("connectionLevel")
                                .firstName("firstName")
                                .headline("headline")
                                .lastName("lastName")
                                .build()
                        )
                        .resolvedMessage("resolvedMessage")
                        .status("status")
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedLinkedinSendConnectionRequestResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(linkedinSendConnectionRequestResponse),
                jacksonTypeRef<LinkedinSendConnectionRequestResponse>(),
            )

        assertThat(roundtrippedLinkedinSendConnectionRequestResponse)
            .isEqualTo(linkedinSendConnectionRequestResponse)
    }
}
