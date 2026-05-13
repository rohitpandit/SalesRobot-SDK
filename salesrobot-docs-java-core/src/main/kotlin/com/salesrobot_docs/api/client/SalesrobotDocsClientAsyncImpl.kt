// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.client

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.getPackageVersion
import com.salesrobot_docs.api.services.async.AddFromCsvServiceAsync
import com.salesrobot_docs.api.services.async.AddFromCsvServiceAsyncImpl
import com.salesrobot_docs.api.services.async.AddFromLisalesnavSearchServiceAsync
import com.salesrobot_docs.api.services.async.AddFromLisalesnavSearchServiceAsyncImpl
import com.salesrobot_docs.api.services.async.AddSingleProspectServiceAsync
import com.salesrobot_docs.api.services.async.AddSingleProspectServiceAsyncImpl
import com.salesrobot_docs.api.services.async.AiVideoPersonalizationServiceAsync
import com.salesrobot_docs.api.services.async.AiVideoPersonalizationServiceAsyncImpl
import com.salesrobot_docs.api.services.async.AiVoicePersonalizationServiceAsync
import com.salesrobot_docs.api.services.async.AiVoicePersonalizationServiceAsyncImpl
import com.salesrobot_docs.api.services.async.BlacklistServiceAsync
import com.salesrobot_docs.api.services.async.BlacklistServiceAsyncImpl
import com.salesrobot_docs.api.services.async.CampaignServiceAsync
import com.salesrobot_docs.api.services.async.CampaignServiceAsyncImpl
import com.salesrobot_docs.api.services.async.CampaignTimeWiseStatServiceAsync
import com.salesrobot_docs.api.services.async.CampaignTimeWiseStatServiceAsyncImpl
import com.salesrobot_docs.api.services.async.DeleteSingleProspectServiceAsync
import com.salesrobot_docs.api.services.async.DeleteSingleProspectServiceAsyncImpl
import com.salesrobot_docs.api.services.async.LinkedinAccountServiceAsync
import com.salesrobot_docs.api.services.async.LinkedinAccountServiceAsyncImpl
import com.salesrobot_docs.api.services.async.LinkedinServiceAsync
import com.salesrobot_docs.api.services.async.LinkedinServiceAsyncImpl
import com.salesrobot_docs.api.services.async.MessageTagServiceAsync
import com.salesrobot_docs.api.services.async.MessageTagServiceAsyncImpl
import com.salesrobot_docs.api.services.async.ScheduleServiceAsync
import com.salesrobot_docs.api.services.async.ScheduleServiceAsyncImpl
import com.salesrobot_docs.api.services.async.SendAMessageServiceAsync
import com.salesrobot_docs.api.services.async.SendAMessageServiceAsyncImpl
import com.salesrobot_docs.api.services.async.SequenceServiceAsync
import com.salesrobot_docs.api.services.async.SequenceServiceAsyncImpl
import com.salesrobot_docs.api.services.async.SettingServiceAsync
import com.salesrobot_docs.api.services.async.SettingServiceAsyncImpl
import com.salesrobot_docs.api.services.async.StartServiceAsync
import com.salesrobot_docs.api.services.async.StartServiceAsyncImpl
import com.salesrobot_docs.api.services.async.SyncedMessageServiceAsync
import com.salesrobot_docs.api.services.async.SyncedMessageServiceAsyncImpl
import com.salesrobot_docs.api.services.async.UpdateSingleProspectServiceAsync
import com.salesrobot_docs.api.services.async.UpdateSingleProspectServiceAsyncImpl
import java.util.function.Consumer

class SalesrobotDocsClientAsyncImpl(private val clientOptions: ClientOptions) :
    SalesrobotDocsClientAsync {

    private val clientOptionsWithUserAgent =
        if (clientOptions.headers.names().contains("User-Agent")) clientOptions
        else
            clientOptions
                .toBuilder()
                .putHeader("User-Agent", "${javaClass.simpleName}/Java ${getPackageVersion()}")
                .build()

    // Pass the original clientOptions so that this client sets its own User-Agent.
    private val sync: SalesrobotDocsClient by lazy { SalesrobotDocsClientImpl(clientOptions) }

    private val withRawResponse: SalesrobotDocsClientAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val updateSingleProspect: UpdateSingleProspectServiceAsync by lazy {
        UpdateSingleProspectServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val syncedMessages: SyncedMessageServiceAsync by lazy {
        SyncedMessageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val start: StartServiceAsync by lazy {
        StartServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val settings: SettingServiceAsync by lazy {
        SettingServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val sequence: SequenceServiceAsync by lazy {
        SequenceServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val sendAMessage: SendAMessageServiceAsync by lazy {
        SendAMessageServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val schedule: ScheduleServiceAsync by lazy {
        ScheduleServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val messageTags: MessageTagServiceAsync by lazy {
        MessageTagServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val linkedin: LinkedinServiceAsync by lazy {
        LinkedinServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val blacklist: BlacklistServiceAsync by lazy {
        BlacklistServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val aiVoicePersonalization: AiVoicePersonalizationServiceAsync by lazy {
        AiVoicePersonalizationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val aiVideoPersonalization: AiVideoPersonalizationServiceAsync by lazy {
        AiVideoPersonalizationServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val addSingleProspect: AddSingleProspectServiceAsync by lazy {
        AddSingleProspectServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val addFromLisalesnavSearch: AddFromLisalesnavSearchServiceAsync by lazy {
        AddFromLisalesnavSearchServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val addFromCsv: AddFromCsvServiceAsync by lazy {
        AddFromCsvServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val campaignTimeWiseStats: CampaignTimeWiseStatServiceAsync by lazy {
        CampaignTimeWiseStatServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val deleteSingleProspect: DeleteSingleProspectServiceAsync by lazy {
        DeleteSingleProspectServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val linkedinAccounts: LinkedinAccountServiceAsync by lazy {
        LinkedinAccountServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    private val campaigns: CampaignServiceAsync by lazy {
        CampaignServiceAsyncImpl(clientOptionsWithUserAgent)
    }

    override fun sync(): SalesrobotDocsClient = sync

    override fun withRawResponse(): SalesrobotDocsClientAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): SalesrobotDocsClientAsync =
        SalesrobotDocsClientAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** Prospect management — add, update, delete, and query individual prospects */
    override fun updateSingleProspect(): UpdateSingleProspectServiceAsync = updateSingleProspect

    /** Inbox management — synced messages, chat tagging, and sending messages */
    override fun syncedMessages(): SyncedMessageServiceAsync = syncedMessages

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun start(): StartServiceAsync = start

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    override fun settings(): SettingServiceAsync = settings

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun sequence(): SequenceServiceAsync = sequence

    /** Inbox management — synced messages, chat tagging, and sending messages */
    override fun sendAMessage(): SendAMessageServiceAsync = sendAMessage

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    override fun schedule(): ScheduleServiceAsync = schedule

    /** Inbox management — synced messages, chat tagging, and sending messages */
    override fun messageTags(): MessageTagServiceAsync = messageTags

    /** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
    override fun linkedin(): LinkedinServiceAsync = linkedin

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    override fun blacklist(): BlacklistServiceAsync = blacklist

    /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
    override fun aiVoicePersonalization(): AiVoicePersonalizationServiceAsync =
        aiVoicePersonalization

    /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
    override fun aiVideoPersonalization(): AiVideoPersonalizationServiceAsync =
        aiVideoPersonalization

    /** Prospect management — add, update, delete, and query individual prospects */
    override fun addSingleProspect(): AddSingleProspectServiceAsync = addSingleProspect

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun addFromLisalesnavSearch(): AddFromLisalesnavSearchServiceAsync =
        addFromLisalesnavSearch

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun addFromCsv(): AddFromCsvServiceAsync = addFromCsv

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    override fun campaignTimeWiseStats(): CampaignTimeWiseStatServiceAsync = campaignTimeWiseStats

    /** Prospect management — add, update, delete, and query individual prospects */
    override fun deleteSingleProspect(): DeleteSingleProspectServiceAsync = deleteSingleProspect

    /** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
    override fun linkedinAccounts(): LinkedinAccountServiceAsync = linkedinAccounts

    override fun campaigns(): CampaignServiceAsync = campaigns

    override fun close() = clientOptions.close()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        SalesrobotDocsClientAsync.WithRawResponse {

        private val updateSingleProspect: UpdateSingleProspectServiceAsync.WithRawResponse by lazy {
            UpdateSingleProspectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val syncedMessages: SyncedMessageServiceAsync.WithRawResponse by lazy {
            SyncedMessageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val start: StartServiceAsync.WithRawResponse by lazy {
            StartServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val settings: SettingServiceAsync.WithRawResponse by lazy {
            SettingServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sequence: SequenceServiceAsync.WithRawResponse by lazy {
            SequenceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val sendAMessage: SendAMessageServiceAsync.WithRawResponse by lazy {
            SendAMessageServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val schedule: ScheduleServiceAsync.WithRawResponse by lazy {
            ScheduleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val messageTags: MessageTagServiceAsync.WithRawResponse by lazy {
            MessageTagServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val linkedin: LinkedinServiceAsync.WithRawResponse by lazy {
            LinkedinServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val blacklist: BlacklistServiceAsync.WithRawResponse by lazy {
            BlacklistServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val aiVoicePersonalization:
            AiVoicePersonalizationServiceAsync.WithRawResponse by lazy {
            AiVoicePersonalizationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val aiVideoPersonalization:
            AiVideoPersonalizationServiceAsync.WithRawResponse by lazy {
            AiVideoPersonalizationServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val addSingleProspect: AddSingleProspectServiceAsync.WithRawResponse by lazy {
            AddSingleProspectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val addFromLisalesnavSearch:
            AddFromLisalesnavSearchServiceAsync.WithRawResponse by lazy {
            AddFromLisalesnavSearchServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val addFromCsv: AddFromCsvServiceAsync.WithRawResponse by lazy {
            AddFromCsvServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val campaignTimeWiseStats:
            CampaignTimeWiseStatServiceAsync.WithRawResponse by lazy {
            CampaignTimeWiseStatServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val deleteSingleProspect: DeleteSingleProspectServiceAsync.WithRawResponse by lazy {
            DeleteSingleProspectServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val linkedinAccounts: LinkedinAccountServiceAsync.WithRawResponse by lazy {
            LinkedinAccountServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val campaigns: CampaignServiceAsync.WithRawResponse by lazy {
            CampaignServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SalesrobotDocsClientAsync.WithRawResponse =
            SalesrobotDocsClientAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /** Prospect management — add, update, delete, and query individual prospects */
        override fun updateSingleProspect(): UpdateSingleProspectServiceAsync.WithRawResponse =
            updateSingleProspect

        /** Inbox management — synced messages, chat tagging, and sending messages */
        override fun syncedMessages(): SyncedMessageServiceAsync.WithRawResponse = syncedMessages

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun start(): StartServiceAsync.WithRawResponse = start

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        override fun settings(): SettingServiceAsync.WithRawResponse = settings

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun sequence(): SequenceServiceAsync.WithRawResponse = sequence

        /** Inbox management — synced messages, chat tagging, and sending messages */
        override fun sendAMessage(): SendAMessageServiceAsync.WithRawResponse = sendAMessage

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        override fun schedule(): ScheduleServiceAsync.WithRawResponse = schedule

        /** Inbox management — synced messages, chat tagging, and sending messages */
        override fun messageTags(): MessageTagServiceAsync.WithRawResponse = messageTags

        /** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
        override fun linkedin(): LinkedinServiceAsync.WithRawResponse = linkedin

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        override fun blacklist(): BlacklistServiceAsync.WithRawResponse = blacklist

        /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
        override fun aiVoicePersonalization(): AiVoicePersonalizationServiceAsync.WithRawResponse =
            aiVoicePersonalization

        /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
        override fun aiVideoPersonalization(): AiVideoPersonalizationServiceAsync.WithRawResponse =
            aiVideoPersonalization

        /** Prospect management — add, update, delete, and query individual prospects */
        override fun addSingleProspect(): AddSingleProspectServiceAsync.WithRawResponse =
            addSingleProspect

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun addFromLisalesnavSearch():
            AddFromLisalesnavSearchServiceAsync.WithRawResponse = addFromLisalesnavSearch

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun addFromCsv(): AddFromCsvServiceAsync.WithRawResponse = addFromCsv

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        override fun campaignTimeWiseStats(): CampaignTimeWiseStatServiceAsync.WithRawResponse =
            campaignTimeWiseStats

        /** Prospect management — add, update, delete, and query individual prospects */
        override fun deleteSingleProspect(): DeleteSingleProspectServiceAsync.WithRawResponse =
            deleteSingleProspect

        /**
         * LinkedIn account management — list accounts, check emails, authenticate, and tag accounts
         */
        override fun linkedinAccounts(): LinkedinAccountServiceAsync.WithRawResponse =
            linkedinAccounts

        override fun campaigns(): CampaignServiceAsync.WithRawResponse = campaigns
    }
}
