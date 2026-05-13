// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinAccountCheckEmailParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.billAccount()).contains(true)
        assertThat(body.cookies()).contains("cookies")
        assertThat(body.disconnectedAccountUuids().getOrNull()).containsExactly("string")
        assertThat(body.editAccount()).contains(true)
        assertThat(body.emailId()).contains("emailId")
        assertThat(body.isRecruiterLogin()).contains(true)
        assertThat(body.isSalesNavActive()).contains(true)
        assertThat(body.liAtCookie()).contains("liAtCookie")
        assertThat(body.linkedinAccountUuid()).contains("linkedinAccountUuid")
        assertThat(body.nameOnLinkedinAccount()).contains("nameOnLinkedinAccount")
        assertThat(body.password()).contains("password")
        assertThat(body.profilePictureUrl()).contains("profilePictureUrl")
        assertThat(body.profileUrl()).contains("profileUrl")
        assertThat(body.proxyLocation()).contains("proxyLocation")
        assertThat(body.proxyUrl()).contains("proxyUrl")
        assertThat(body.userAgent()).contains("userAgent")
        assertThat(body.watcherName()).contains("watcherName")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = LinkedinAccountCheckEmailParams.builder().build()

        val body = params._body()
    }
}
