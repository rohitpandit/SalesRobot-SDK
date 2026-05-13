// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.client

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.getPackageVersion
import com.salesrobot_docs.api.services.blocking.AddFromCsvService
import com.salesrobot_docs.api.services.blocking.AddFromCsvServiceImpl
import com.salesrobot_docs.api.services.blocking.AddFromLisalesnavSearchService
import com.salesrobot_docs.api.services.blocking.AddFromLisalesnavSearchServiceImpl
import com.salesrobot_docs.api.services.blocking.AddSingleProspectService
import com.salesrobot_docs.api.services.blocking.AddSingleProspectServiceImpl
import com.salesrobot_docs.api.services.blocking.AiVideoPersonalizationService
import com.salesrobot_docs.api.services.blocking.AiVideoPersonalizationServiceImpl
import com.salesrobot_docs.api.services.blocking.AiVoicePersonalizationService
import com.salesrobot_docs.api.services.blocking.AiVoicePersonalizationServiceImpl
import com.salesrobot_docs.api.services.blocking.BlacklistService
import com.salesrobot_docs.api.services.blocking.BlacklistServiceImpl
import com.salesrobot_docs.api.services.blocking.CampaignService
import com.salesrobot_docs.api.services.blocking.CampaignServiceImpl
import com.salesrobot_docs.api.services.blocking.CampaignTimeWiseStatService
import com.salesrobot_docs.api.services.blocking.CampaignTimeWiseStatServiceImpl
import com.salesrobot_docs.api.services.blocking.DeleteSingleProspectService
import com.salesrobot_docs.api.services.blocking.DeleteSingleProspectServiceImpl
import com.salesrobot_docs.api.services.blocking.LinkedinAccountService
import com.salesrobot_docs.api.services.blocking.LinkedinAccountServiceImpl
import com.salesrobot_docs.api.services.blocking.LinkedinService
import com.salesrobot_docs.api.services.blocking.LinkedinServiceImpl
import com.salesrobot_docs.api.services.blocking.MessageTagService
import com.salesrobot_docs.api.services.blocking.MessageTagServiceImpl
import com.salesrobot_docs.api.services.blocking.ScheduleService
import com.salesrobot_docs.api.services.blocking.ScheduleServiceImpl
import com.salesrobot_docs.api.services.blocking.SendAMessageService
import com.salesrobot_docs.api.services.blocking.SendAMessageServiceImpl
import com.salesrobot_docs.api.services.blocking.SequenceService
import com.salesrobot_docs.api.services.blocking.SequenceServiceImpl
import com.salesrobot_docs.api.services.blocking.SettingService
import com.salesrobot_docs.api.services.blocking.SettingServiceImpl
import com.salesrobot_docs.api.services.blocking.StartService
import com.salesrobot_docs.api.services.blocking.StartServiceImpl
import com.salesrobot_docs.api.services.blocking.SyncedMessageService
import com.salesrobot_docs.api.services.blocking.SyncedMessageServiceImpl
import com.salesrobot_docs.api.services.blocking.UpdateSingleProspectService
import com.salesrobot_docs.api.services.blocking.UpdateSingleProspectServiceImpl
import java.util.function.Consumer

class SalesrobotDocsClientImpl(private val clientOptions: ClientOptions) : SalesrobotDocsClient {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val async: SalesrobotDocsClientAsync by lazy {
        SalesrobotDocsClientAsyncImpl(clientOptions)
    }

    private val withRawResponse: SalesrobotDocsClient.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val updateSingleProspect: UpdateSingleProspectService by lazy {
        UpdateSingleProspectServiceImpl(clientOptionsWithUserAgent)
    }

    private val syncedMessages: SyncedMessageService by lazy {
        SyncedMessageServiceImpl(clientOptionsWithUserAgent)
    }

    private val start: StartService by lazy { StartServiceImpl(clientOptionsWithUserAgent) }

    private val settings: SettingService by lazy { SettingServiceImpl(clientOptionsWithUserAgent) }

    private val sequence: SequenceService by lazy {
        SequenceServiceImpl(clientOptionsWithUserAgent)
    }

    private val sendAMessage: SendAMessageService by lazy {
        SendAMessageServiceImpl(clientOptionsWithUserAgent)
    }

    private val schedule: ScheduleService by lazy {
        ScheduleServiceImpl(clientOptionsWithUserAgent)
    }

    private val messageTags: MessageTagService by lazy {
        MessageTagServiceImpl(clientOptionsWithUserAgent)
    }

    private val linkedin: LinkedinService by lazy {
        LinkedinServiceImpl(clientOptionsWithUserAgent)
    }

    private val blacklist: BlacklistService by lazy {
        BlacklistServiceImpl(clientOptionsWithUserAgent)
    }

    private val aiVoicePersonalization: AiVoicePersonalizationService by lazy {
        AiVoicePersonalizationServiceImpl(clientOptionsWithUserAgent)
    }

    private val aiVideoPersonalization: AiVideoPersonalizationService by lazy {
        AiVideoPersonalizationServiceImpl(clientOptionsWithUserAgent)
    }

    private val addSingleProspect: AddSingleProspectService by lazy {
        AddSingleProspectServiceImpl(clientOptionsWithUserAgent)
    }

    private val addFromLisalesnavSearch: AddFromLisalesnavSearchService by lazy {
        AddFromLisalesnavSearchServiceImpl(clientOptionsWithUserAgent)
    }

    private val addFromCsv: AddFromCsvService by lazy {
        AddFromCsvServiceImpl(clientOptionsWithUserAgent)
    }

    private val campaignTimeWiseStats: CampaignTimeWiseStatService by lazy {
        CampaignTimeWiseStatServiceImpl(clientOptionsWithUserAgent)
    }

    private val deleteSingleProspect: DeleteSingleProspectService by lazy {
        DeleteSingleProspectServiceImpl(clientOptionsWithUserAgent)
    }

    private val linkedinAccounts: LinkedinAccountService by lazy {
        LinkedinAccountServiceImpl(clientOptionsWithUserAgent)
    }

    private val campaigns: CampaignService by lazy {
        CampaignServiceImpl(clientOptionsWithUserAgent)
    }

    override fun async(): SalesrobotDocsClientAsync = async

    override fun withRawResponse(): SalesrobotDocsClient.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SalesrobotDocsClient =
        SalesrobotDocsClientImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Prospect management — add, update, delete, and query individual prospects */
    override fun updateSingleProspect(): UpdateSingleProspectService = updateSingleProspect

    /** Inbox management — synced messages, chat tagging, and sending messages */
    override fun syncedMessages(): SyncedMessageService = syncedMessages

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun start(): StartService = start

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    override fun settings(): SettingService = settings

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun sequence(): SequenceService = sequence

    /** Inbox management — synced messages, chat tagging, and sending messages */
    override fun sendAMessage(): SendAMessageService = sendAMessage

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    override fun schedule(): ScheduleService = schedule

    /** Inbox management — synced messages, chat tagging, and sending messages */
    override fun messageTags(): MessageTagService = messageTags

    /** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
    override fun linkedin(): LinkedinService = linkedin

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    override fun blacklist(): BlacklistService = blacklist

    /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
    override fun aiVoicePersonalization(): AiVoicePersonalizationService = aiVoicePersonalization

    /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
    override fun aiVideoPersonalization(): AiVideoPersonalizationService = aiVideoPersonalization

    /** Prospect management — add, update, delete, and query individual prospects */
    override fun addSingleProspect(): AddSingleProspectService = addSingleProspect

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun addFromLisalesnavSearch(): AddFromLisalesnavSearchService = addFromLisalesnavSearch

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun addFromCsv(): AddFromCsvService = addFromCsv

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun campaignTimeWiseStats(): CampaignTimeWiseStatService = campaignTimeWiseStats

    /** Prospect management — add, update, delete, and query individual prospects */
    override fun deleteSingleProspect(): DeleteSingleProspectService = deleteSingleProspect

    /** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
    override fun linkedinAccounts(): LinkedinAccountService = linkedinAccounts

    override fun campaigns(): CampaignService = campaigns

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SalesrobotDocsClient.WithRawResponse {

        private val updateSingleProspect: UpdateSingleProspectService.WithRawResponse by lazy {
            UpdateSingleProspectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val syncedMessages: SyncedMessageService.WithRawResponse by lazy {
            SyncedMessageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val start: StartService.WithRawResponse by lazy {
            StartServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val settings: SettingService.WithRawResponse by lazy {
            SettingServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sequence: SequenceService.WithRawResponse by lazy {
            SequenceServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val sendAMessage: SendAMessageService.WithRawResponse by lazy {
            SendAMessageServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val schedule: ScheduleService.WithRawResponse by lazy {
            ScheduleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val messageTags: MessageTagService.WithRawResponse by lazy {
            MessageTagServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val linkedin: LinkedinService.WithRawResponse by lazy {
            LinkedinServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val blacklist: BlacklistService.WithRawResponse by lazy {
            BlacklistServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val aiVoicePersonalization: AiVoicePersonalizationService.WithRawResponse by lazy {
            AiVoicePersonalizationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val aiVideoPersonalization: AiVideoPersonalizationService.WithRawResponse by lazy {
            AiVideoPersonalizationServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val addSingleProspect: AddSingleProspectService.WithRawResponse by lazy {
            AddSingleProspectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val addFromLisalesnavSearch:
            AddFromLisalesnavSearchService.WithRawResponse by lazy {
            AddFromLisalesnavSearchServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val addFromCsv: AddFromCsvService.WithRawResponse by lazy {
            AddFromCsvServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val campaignTimeWiseStats: CampaignTimeWiseStatService.WithRawResponse by lazy {
            CampaignTimeWiseStatServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val deleteSingleProspect: DeleteSingleProspectService.WithRawResponse by lazy {
            DeleteSingleProspectServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val linkedinAccounts: LinkedinAccountService.WithRawResponse by lazy {
            LinkedinAccountServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val campaigns: CampaignService.WithRawResponse by lazy {
            CampaignServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SalesrobotDocsClient.WithRawResponse =
            SalesrobotDocsClientImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Prospect management — add, update, delete, and query individual prospects */
        override fun updateSingleProspect(): UpdateSingleProspectService.WithRawResponse =
            updateSingleProspect

        /** Inbox management — synced messages, chat tagging, and sending messages */
        override fun syncedMessages(): SyncedMessageService.WithRawResponse = syncedMessages

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun start(): StartService.WithRawResponse = start

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        override fun settings(): SettingService.WithRawResponse = settings

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun sequence(): SequenceService.WithRawResponse = sequence

        /** Inbox management — synced messages, chat tagging, and sending messages */
        override fun sendAMessage(): SendAMessageService.WithRawResponse = sendAMessage

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        override fun schedule(): ScheduleService.WithRawResponse = schedule

        /** Inbox management — synced messages, chat tagging, and sending messages */
        override fun messageTags(): MessageTagService.WithRawResponse = messageTags

        /** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
        override fun linkedin(): LinkedinService.WithRawResponse = linkedin

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        override fun blacklist(): BlacklistService.WithRawResponse = blacklist

        /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
        override fun aiVoicePersonalization(): AiVoicePersonalizationService.WithRawResponse =
            aiVoicePersonalization

        /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
        override fun aiVideoPersonalization(): AiVideoPersonalizationService.WithRawResponse =
            aiVideoPersonalization

        /** Prospect management — add, update, delete, and query individual prospects */
        override fun addSingleProspect(): AddSingleProspectService.WithRawResponse =
            addSingleProspect

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun addFromLisalesnavSearch(): AddFromLisalesnavSearchService.WithRawResponse =
            addFromLisalesnavSearch

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun addFromCsv(): AddFromCsvService.WithRawResponse = addFromCsv

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun campaignTimeWiseStats(): CampaignTimeWiseStatService.WithRawResponse =
            campaignTimeWiseStats

        /** Prospect management — add, update, delete, and query individual prospects */
        override fun deleteSingleProspect(): DeleteSingleProspectService.WithRawResponse =
            deleteSingleProspect

        /**
         * LinkedIn account management — list accounts, check emails, authenticate, and tag accounts
         */
        override fun linkedinAccounts(): LinkedinAccountService.WithRawResponse = linkedinAccounts

        override fun campaigns(): CampaignService.WithRawResponse = campaigns
    }
}
