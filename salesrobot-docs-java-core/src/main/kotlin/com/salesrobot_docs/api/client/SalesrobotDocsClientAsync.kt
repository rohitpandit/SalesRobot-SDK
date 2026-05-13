// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.client

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.services.async.AddFromCsvServiceAsync
import com.salesrobot_docs.api.services.async.AddFromLisalesnavSearchServiceAsync
import com.salesrobot_docs.api.services.async.AddSingleProspectServiceAsync
import com.salesrobot_docs.api.services.async.AiVideoPersonalizationServiceAsync
import com.salesrobot_docs.api.services.async.AiVoicePersonalizationServiceAsync
import com.salesrobot_docs.api.services.async.BlacklistServiceAsync
import com.salesrobot_docs.api.services.async.CampaignServiceAsync
import com.salesrobot_docs.api.services.async.CampaignTimeWiseStatServiceAsync
import com.salesrobot_docs.api.services.async.DeleteSingleProspectServiceAsync
import com.salesrobot_docs.api.services.async.LinkedinAccountServiceAsync
import com.salesrobot_docs.api.services.async.LinkedinServiceAsync
import com.salesrobot_docs.api.services.async.MessageTagServiceAsync
import com.salesrobot_docs.api.services.async.ScheduleServiceAsync
import com.salesrobot_docs.api.services.async.SendAMessageServiceAsync
import com.salesrobot_docs.api.services.async.SequenceServiceAsync
import com.salesrobot_docs.api.services.async.SettingServiceAsync
import com.salesrobot_docs.api.services.async.StartServiceAsync
import com.salesrobot_docs.api.services.async.SyncedMessageServiceAsync
import com.salesrobot_docs.api.services.async.UpdateSingleProspectServiceAsync
import java.util.function.Consumer

/**
 * A client for interacting with the Salesrobot Docs REST API asynchronously. You can also switch to
 * synchronous execution via the [sync] method.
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
interface SalesrobotDocsClientAsync {

    /**
     * Returns a version of this client that uses synchronous execution.
     *
     * The returned client shares its resources, like its connection pool and thread pools, with
     * this client.
     */
    fun sync(): SalesrobotDocsClient

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): SalesrobotDocsClientAsync

    /** Prospect management — add, update, delete, and query individual prospects */
    fun updateSingleProspect(): UpdateSingleProspectServiceAsync

    /** Inbox management — synced messages, chat tagging, and sending messages */
    fun syncedMessages(): SyncedMessageServiceAsync

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun start(): StartServiceAsync

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    fun settings(): SettingServiceAsync

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun sequence(): SequenceServiceAsync

    /** Inbox management — synced messages, chat tagging, and sending messages */
    fun sendAMessage(): SendAMessageServiceAsync

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    fun schedule(): ScheduleServiceAsync

    /** Inbox management — synced messages, chat tagging, and sending messages */
    fun messageTags(): MessageTagServiceAsync

    /** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
    fun linkedin(): LinkedinServiceAsync

    /** Account settings — blacklist, schedule, quota, and pending invite management */
    fun blacklist(): BlacklistServiceAsync

    /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
    fun aiVoicePersonalization(): AiVoicePersonalizationServiceAsync

    /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
    fun aiVideoPersonalization(): AiVideoPersonalizationServiceAsync

    /** Prospect management — add, update, delete, and query individual prospects */
    fun addSingleProspect(): AddSingleProspectServiceAsync

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun addFromLisalesnavSearch(): AddFromLisalesnavSearchServiceAsync

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun addFromCsv(): AddFromCsvServiceAsync

    /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
    fun campaignTimeWiseStats(): CampaignTimeWiseStatServiceAsync

    /** Prospect management — add, update, delete, and query individual prospects */
    fun deleteSingleProspect(): DeleteSingleProspectServiceAsync

    /** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
    fun linkedinAccounts(): LinkedinAccountServiceAsync

    fun campaigns(): CampaignServiceAsync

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
     * A view of [SalesrobotDocsClientAsync] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): SalesrobotDocsClientAsync.WithRawResponse

        /** Prospect management — add, update, delete, and query individual prospects */
        fun updateSingleProspect(): UpdateSingleProspectServiceAsync.WithRawResponse

        /** Inbox management — synced messages, chat tagging, and sending messages */
        fun syncedMessages(): SyncedMessageServiceAsync.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun start(): StartServiceAsync.WithRawResponse

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        fun settings(): SettingServiceAsync.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun sequence(): SequenceServiceAsync.WithRawResponse

        /** Inbox management — synced messages, chat tagging, and sending messages */
        fun sendAMessage(): SendAMessageServiceAsync.WithRawResponse

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        fun schedule(): ScheduleServiceAsync.WithRawResponse

        /** Inbox management — synced messages, chat tagging, and sending messages */
        fun messageTags(): MessageTagServiceAsync.WithRawResponse

        /** Raw LinkedIn APIs — profile data, connection requests, and post retrieval */
        fun linkedin(): LinkedinServiceAsync.WithRawResponse

        /** Account settings — blacklist, schedule, quota, and pending invite management */
        fun blacklist(): BlacklistServiceAsync.WithRawResponse

        /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
        fun aiVoicePersonalization(): AiVoicePersonalizationServiceAsync.WithRawResponse

        /** AI-powered features — AI variables, smart comments, voice clones, and video avatars */
        fun aiVideoPersonalization(): AiVideoPersonalizationServiceAsync.WithRawResponse

        /** Prospect management — add, update, delete, and query individual prospects */
        fun addSingleProspect(): AddSingleProspectServiceAsync.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun addFromLisalesnavSearch(): AddFromLisalesnavSearchServiceAsync.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun addFromCsv(): AddFromCsvServiceAsync.WithRawResponse

        /** Campaign management — create, list, configure, start, pause, and monitor campaigns */
        fun campaignTimeWiseStats(): CampaignTimeWiseStatServiceAsync.WithRawResponse

        /** Prospect management — add, update, delete, and query individual prospects */
        fun deleteSingleProspect(): DeleteSingleProspectServiceAsync.WithRawResponse

        /**
         * LinkedIn account management — list accounts, check emails, authenticate, and tag accounts
         */
        fun linkedinAccounts(): LinkedinAccountServiceAsync.WithRawResponse

        fun campaigns(): CampaignServiceAsync.WithRawResponse
    }
}
