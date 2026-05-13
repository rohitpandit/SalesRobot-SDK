// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.client

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.services.blocking.AddFromCsvService
import com.salesrobot_docs.api.services.blocking.AddFromLisalesnavSearchService
import com.salesrobot_docs.api.services.blocking.AddSingleProspectService
import com.salesrobot_docs.api.services.blocking.AiVideoPersonalizationService
import com.salesrobot_docs.api.services.blocking.AiVoicePersonalizationService
import com.salesrobot_docs.api.services.blocking.BlacklistService
import com.salesrobot_docs.api.services.blocking.CampaignService
import com.salesrobot_docs.api.services.blocking.CampaignTimeWiseStatService
import com.salesrobot_docs.api.services.blocking.DeleteSingleProspectService
import com.salesrobot_docs.api.services.blocking.LinkedinAccountService
import com.salesrobot_docs.api.services.blocking.LinkedinService
import com.salesrobot_docs.api.services.blocking.MessageTagService
import com.salesrobot_docs.api.services.blocking.ScheduleService
import com.salesrobot_docs.api.services.blocking.SendAMessageService
import com.salesrobot_docs.api.services.blocking.SequenceService
import com.salesrobot_docs.api.services.blocking.SettingService
import com.salesrobot_docs.api.services.blocking.StartService
import com.salesrobot_docs.api.services.blocking.SyncedMessageService
import com.salesrobot_docs.api.services.blocking.UpdateSingleProspectService
import java.util.function.Consumer

/**
 * A client for interacting with the Salesrobot Docs REST API synchronously. You can also switch to
 * asynchronous execution via the [async] method.
 *
 * This client performs best when you create a single instance and reuse it for all interactions
 * with the REST API. This is because each client holds its own connection pool and thread pools.
 * Reusing connections and threads reduces latency and saves memory. The client also handles rate
 * limiting per client. This means that creating and using multiple instances at the same time will
 * not respect rate limits.
 *
 * The threads and connections that are held will be released automatically if they remain idle. But
 * if you are writing an application that needs to aggressively release unused resources, then you
 * may call [close].
 */
interface SalesrobotDocsClient {

    /**
     * Returns a version of this client that uses asynchronous execution.
     *
     * The returned client shares its resources, like its connection pool and thread pools, with
     * this client.
     */
    fun async(): SalesrobotDocsClientAsync

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SalesrobotDocsClient

    /** Prospect management — add, update, delete, and query individual prospects */
    fun updateSingleProspect(): UpdateSingleProspectService

    /** Inbox management — synced messages, chat tagging, and sending messages */
    fun syncedMessages(): SyncedMessageService

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun start(): StartService

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    fun settings(): SettingService

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun sequence(): SequenceService

    /** Inbox management — synced messages, chat tagging, and sending messages */
    fun sendAMessage(): SendAMessageService

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    fun schedule(): ScheduleService

    /** Inbox management — synced messages, chat tagging, and sending messages */
    fun messageTags(): MessageTagService

    /** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
    fun linkedin(): LinkedinService

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    fun blacklist(): BlacklistService

    /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
    fun aiVoicePersonalization(): AiVoicePersonalizationService

    /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
    fun aiVideoPersonalization(): AiVideoPersonalizationService

    /** Prospect management — add, update, delete, and query individual prospects */
    fun addSingleProspect(): AddSingleProspectService

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun addFromLisalesnavSearch(): AddFromLisalesnavSearchService

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun addFromCsv(): AddFromCsvService

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun campaignTimeWiseStats(): CampaignTimeWiseStatService

    /** Prospect management — add, update, delete, and query individual prospects */
    fun deleteSingleProspect(): DeleteSingleProspectService

    /** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
    fun linkedinAccounts(): LinkedinAccountService

    fun campaigns(): CampaignService

    /**
     * Closes this client, relinquishing any underlying resources.
     *
     * This is purposefully not inherited from [AutoCloseable] because the client is long-lived and
     * usually should not be synchronously closed via try-with-resources.
     *
     * It's also usually not necessary to call this method at all. the default HTTP client
     * automatically releases threads and connections if they remain idle, but if you are writing an
     * application that needs to aggressively release unused resources, then you may call this
     * method.
     */
    fun close()

    /**
     * A view of [SalesrobotDocsClient] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SalesrobotDocsClient.WithRawResponse

        /** Prospect management — add, update, delete, and query individual prospects */
        fun updateSingleProspect(): UpdateSingleProspectService.WithRawResponse

        /** Inbox management — synced messages, chat tagging, and sending messages */
        fun syncedMessages(): SyncedMessageService.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun start(): StartService.WithRawResponse

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        fun settings(): SettingService.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun sequence(): SequenceService.WithRawResponse

        /** Inbox management — synced messages, chat tagging, and sending messages */
        fun sendAMessage(): SendAMessageService.WithRawResponse

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        fun schedule(): ScheduleService.WithRawResponse

        /** Inbox management — synced messages, chat tagging, and sending messages */
        fun messageTags(): MessageTagService.WithRawResponse

        /** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
        fun linkedin(): LinkedinService.WithRawResponse

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        fun blacklist(): BlacklistService.WithRawResponse

        /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
        fun aiVoicePersonalization(): AiVoicePersonalizationService.WithRawResponse

        /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
        fun aiVideoPersonalization(): AiVideoPersonalizationService.WithRawResponse

        /** Prospect management — add, update, delete, and query individual prospects */
        fun addSingleProspect(): AddSingleProspectService.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun addFromLisalesnavSearch(): AddFromLisalesnavSearchService.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun addFromCsv(): AddFromCsvService.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun campaignTimeWiseStats(): CampaignTimeWiseStatService.WithRawResponse

        /** Prospect management — add, update, delete, and query individual prospects */
        fun deleteSingleProspect(): DeleteSingleProspectService.WithRawResponse

        /**
         * LinkedIn account management — list accounts, check emails, authenticate, and tag accounts
         */
        fun linkedinAccounts(): LinkedinAccountService.WithRawResponse

        fun campaigns(): CampaignService.WithRawResponse
    }
}
