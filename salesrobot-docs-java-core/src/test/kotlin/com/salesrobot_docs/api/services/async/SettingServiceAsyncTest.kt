// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.settings.LinkedinAccountSettings
import com.salesrobot_docs.api.models.settings.SettingCreateQuotaParams
import com.salesrobot_docs.api.models.settings.SettingDeletePendingInviteParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class SettingServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun createQuota() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val settingServiceAsync = client.settings()

        val baseApiResponseDtoStringFuture =
            settingServiceAsync.createQuota(
                SettingCreateQuotaParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .linkedinAccountSettings(
                        LinkedinAccountSettings.builder()
                            .automatedAcceptConnections(true)
                            .automatedConnectSuggested(true)
                            .automatedWarmUp(true)
                            .automatedWarmUpEndValue(0)
                            .automatedWarmUpEndValueInMail(0)
                            .automatedWarmUpFrequency(0)
                            .automatedWarmUpFrequencyInMail(0)
                            .automatedWarmUpInMail(true)
                            .automatedWarmUpStepValue(0)
                            .automatedWarmUpStepValueInMail(0)
                            .customerSuccessReportSendAll(true)
                            .dailyConnectQuota(0)
                            .dailyEmailMessageQuota(0)
                            .dailyEndorsementQuota(0)
                            .dailyFollowQuota(0)
                            .dailyInMailMessageQuota(0)
                            .dailyInviteToEventQuota(0)
                            .dailyLikeCommentQuota(0)
                            .dailyMailQuota(0)
                            .dailyMessageFromEventsQuota(0)
                            .dailyMessageFromGroupsQuota(0)
                            .dailyMessageQuota(0)
                            .dailyVideoMessageQuota(0)
                            .dailyViewQuota(0)
                            .dailyVoiceMessageQuota(0)
                            .dailyWithdrawConnectionQuota(0)
                            .deleteLastValue(0)
                            .deleteOldPending(true)
                            .disableDataEnrichment(true)
                            .dontAddIfInSameCustomer(true)
                            .dontAddIfInSameLinkedinTag(true)
                            .maxNoOfActions(0)
                            .maxNoOfDays(0)
                            .maxNoOfHours(0)
                            .reportEmail("reportEmail")
                            .safeLimits("safeLimits")
                            .safeModeEnabled(true)
                            .sendConnectionRequestWithoutMessage(true)
                            .sendCustomerSuccessReport(true)
                            .sendIntegryEmailNotification(true)
                            .sendUsingSalesNav(true)
                            .skipProfilesWithoutProfilePhotos(true)
                            .superSafeMode(true)
                            .build()
                    )
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun deletePendingInvite() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val settingServiceAsync = client.settings()

        val baseApiResponseDtoStringFuture =
            settingServiceAsync.deletePendingInvite(
                SettingDeletePendingInviteParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .linkedinAccountSettings(
                        LinkedinAccountSettings.builder()
                            .automatedAcceptConnections(true)
                            .automatedConnectSuggested(true)
                            .automatedWarmUp(true)
                            .automatedWarmUpEndValue(0)
                            .automatedWarmUpEndValueInMail(0)
                            .automatedWarmUpFrequency(0)
                            .automatedWarmUpFrequencyInMail(0)
                            .automatedWarmUpInMail(true)
                            .automatedWarmUpStepValue(0)
                            .automatedWarmUpStepValueInMail(0)
                            .customerSuccessReportSendAll(true)
                            .dailyConnectQuota(0)
                            .dailyEmailMessageQuota(0)
                            .dailyEndorsementQuota(0)
                            .dailyFollowQuota(0)
                            .dailyInMailMessageQuota(0)
                            .dailyInviteToEventQuota(0)
                            .dailyLikeCommentQuota(0)
                            .dailyMailQuota(0)
                            .dailyMessageFromEventsQuota(0)
                            .dailyMessageFromGroupsQuota(0)
                            .dailyMessageQuota(0)
                            .dailyVideoMessageQuota(0)
                            .dailyViewQuota(0)
                            .dailyVoiceMessageQuota(0)
                            .dailyWithdrawConnectionQuota(0)
                            .deleteLastValue(0)
                            .deleteOldPending(true)
                            .disableDataEnrichment(true)
                            .dontAddIfInSameCustomer(true)
                            .dontAddIfInSameLinkedinTag(true)
                            .maxNoOfActions(0)
                            .maxNoOfDays(0)
                            .maxNoOfHours(0)
                            .reportEmail("reportEmail")
                            .safeLimits("safeLimits")
                            .safeModeEnabled(true)
                            .sendConnectionRequestWithoutMessage(true)
                            .sendCustomerSuccessReport(true)
                            .sendIntegryEmailNotification(true)
                            .sendUsingSalesNav(true)
                            .skipProfilesWithoutProfilePhotos(true)
                            .superSafeMode(true)
                            .build()
                    )
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
