// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.syncedmessages

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.Enum
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Sync Inbox */
class SyncedMessageSyncInboxParams
private constructor(
    private val linkedinAccountUuid: String,
    private val pg: Pageable,
    private val inboxType: String?,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    fun pg(): Pageable = pg

    fun inboxType(): Optional<String> = Optional.ofNullable(inboxType)

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignUuid(): Optional<String> = body.campaignUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun currentLinkedinAccountTag(): Optional<String> = body.currentLinkedinAccountTag()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun failedMessage(): Optional<Boolean> = body.failedMessage()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isArchived(): Optional<Boolean> = body.isArchived()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isCompleted(): Optional<Boolean> = body.isCompleted()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isPaused(): Optional<Boolean> = body.isPaused()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isUnread(): Optional<Boolean> = body.isUnread()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun lastActivityList(): Optional<List<LastActivityList>> = body.lastActivityList()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun lastActivityListOrg(): Optional<List<String>> = body.lastActivityListOrg()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun noReplyYet(): Optional<Boolean> = body.noReplyYet()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun onlyUpdatedThreads(): Optional<Boolean> = body.onlyUpdatedThreads()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectOnly(): Optional<Boolean> = body.prospectOnly()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun replySequenceEnabled(): Optional<Boolean> = body.replySequenceEnabled()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun searchedTags(): Optional<List<String>> = body.searchedTags()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun searchTerm(): Optional<String> = body.searchTerm()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun stepList(): Optional<List<Int>> = body.stepList()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun threadId(): Optional<String> = body.threadId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun unwantedTags(): Optional<List<String>> = body.unwantedTags()

    /**
     * Returns the raw JSON value of [campaignUuid].
     *
     * Unlike [campaignUuid], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _campaignUuid(): JsonField<String> = body._campaignUuid()

    /**
     * Returns the raw JSON value of [currentLinkedinAccountTag].
     *
     * Unlike [currentLinkedinAccountTag], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _currentLinkedinAccountTag(): JsonField<String> = body._currentLinkedinAccountTag()

    /**
     * Returns the raw JSON value of [failedMessage].
     *
     * Unlike [failedMessage], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _failedMessage(): JsonField<Boolean> = body._failedMessage()

    /**
     * Returns the raw JSON value of [isArchived].
     *
     * Unlike [isArchived], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isArchived(): JsonField<Boolean> = body._isArchived()

    /**
     * Returns the raw JSON value of [isCompleted].
     *
     * Unlike [isCompleted], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isCompleted(): JsonField<Boolean> = body._isCompleted()

    /**
     * Returns the raw JSON value of [isPaused].
     *
     * Unlike [isPaused], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isPaused(): JsonField<Boolean> = body._isPaused()

    /**
     * Returns the raw JSON value of [isUnread].
     *
     * Unlike [isUnread], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _isUnread(): JsonField<Boolean> = body._isUnread()

    /**
     * Returns the raw JSON value of [lastActivityList].
     *
     * Unlike [lastActivityList], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _lastActivityList(): JsonField<List<LastActivityList>> = body._lastActivityList()

    /**
     * Returns the raw JSON value of [lastActivityListOrg].
     *
     * Unlike [lastActivityListOrg], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _lastActivityListOrg(): JsonField<List<String>> = body._lastActivityListOrg()

    /**
     * Returns the raw JSON value of [noReplyYet].
     *
     * Unlike [noReplyYet], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _noReplyYet(): JsonField<Boolean> = body._noReplyYet()

    /**
     * Returns the raw JSON value of [onlyUpdatedThreads].
     *
     * Unlike [onlyUpdatedThreads], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _onlyUpdatedThreads(): JsonField<Boolean> = body._onlyUpdatedThreads()

    /**
     * Returns the raw JSON value of [prospectOnly].
     *
     * Unlike [prospectOnly], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _prospectOnly(): JsonField<Boolean> = body._prospectOnly()

    /**
     * Returns the raw JSON value of [replySequenceEnabled].
     *
     * Unlike [replySequenceEnabled], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _replySequenceEnabled(): JsonField<Boolean> = body._replySequenceEnabled()

    /**
     * Returns the raw JSON value of [searchedTags].
     *
     * Unlike [searchedTags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _searchedTags(): JsonField<List<String>> = body._searchedTags()

    /**
     * Returns the raw JSON value of [searchTerm].
     *
     * Unlike [searchTerm], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _searchTerm(): JsonField<String> = body._searchTerm()

    /**
     * Returns the raw JSON value of [stepList].
     *
     * Unlike [stepList], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _stepList(): JsonField<List<Int>> = body._stepList()

    /**
     * Returns the raw JSON value of [threadId].
     *
     * Unlike [threadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _threadId(): JsonField<String> = body._threadId()

    /**
     * Returns the raw JSON value of [unwantedTags].
     *
     * Unlike [unwantedTags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _unwantedTags(): JsonField<List<String>> = body._unwantedTags()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [SyncedMessageSyncInboxParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * .pg()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [SyncedMessageSyncInboxParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var pg: Pageable? = null
        private var inboxType: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(syncedMessageSyncInboxParams: SyncedMessageSyncInboxParams) = apply {
            linkedinAccountUuid = syncedMessageSyncInboxParams.linkedinAccountUuid
            pg = syncedMessageSyncInboxParams.pg
            inboxType = syncedMessageSyncInboxParams.inboxType
            body = syncedMessageSyncInboxParams.body.toBuilder()
            additionalHeaders = syncedMessageSyncInboxParams.additionalHeaders.toBuilder()
            additionalQueryParams = syncedMessageSyncInboxParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        fun pg(pg: Pageable) = apply { this.pg = pg }

        fun inboxType(inboxType: String?) = apply { this.inboxType = inboxType }

        /** Alias for calling [Builder.inboxType] with `inboxType.orElse(null)`. */
        fun inboxType(inboxType: Optional<String>) = inboxType(inboxType.getOrNull())

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [campaignUuid]
         * - [currentLinkedinAccountTag]
         * - [failedMessage]
         * - [isArchived]
         * - [isCompleted]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun campaignUuid(campaignUuid: String) = apply { body.campaignUuid(campaignUuid) }

        /**
         * Sets [Builder.campaignUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignUuid] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun campaignUuid(campaignUuid: JsonField<String>) = apply {
            body.campaignUuid(campaignUuid)
        }

        fun currentLinkedinAccountTag(currentLinkedinAccountTag: String) = apply {
            body.currentLinkedinAccountTag(currentLinkedinAccountTag)
        }

        /**
         * Sets [Builder.currentLinkedinAccountTag] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currentLinkedinAccountTag] with a well-typed [String]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun currentLinkedinAccountTag(currentLinkedinAccountTag: JsonField<String>) = apply {
            body.currentLinkedinAccountTag(currentLinkedinAccountTag)
        }

        fun failedMessage(failedMessage: Boolean) = apply { body.failedMessage(failedMessage) }

        /**
         * Sets [Builder.failedMessage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.failedMessage] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun failedMessage(failedMessage: JsonField<Boolean>) = apply {
            body.failedMessage(failedMessage)
        }

        fun isArchived(isArchived: Boolean) = apply { body.isArchived(isArchived) }

        /**
         * Sets [Builder.isArchived] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isArchived] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isArchived(isArchived: JsonField<Boolean>) = apply { body.isArchived(isArchived) }

        fun isCompleted(isCompleted: Boolean) = apply { body.isCompleted(isCompleted) }

        /**
         * Sets [Builder.isCompleted] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isCompleted] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isCompleted(isCompleted: JsonField<Boolean>) = apply { body.isCompleted(isCompleted) }

        fun isPaused(isPaused: Boolean) = apply { body.isPaused(isPaused) }

        /**
         * Sets [Builder.isPaused] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isPaused] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isPaused(isPaused: JsonField<Boolean>) = apply { body.isPaused(isPaused) }

        fun isUnread(isUnread: Boolean) = apply { body.isUnread(isUnread) }

        /**
         * Sets [Builder.isUnread] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isUnread] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun isUnread(isUnread: JsonField<Boolean>) = apply { body.isUnread(isUnread) }

        fun lastActivityList(lastActivityList: List<LastActivityList>) = apply {
            body.lastActivityList(lastActivityList)
        }

        /**
         * Sets [Builder.lastActivityList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastActivityList] with a well-typed
         * `List<LastActivityList>` value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun lastActivityList(lastActivityList: JsonField<List<LastActivityList>>) = apply {
            body.lastActivityList(lastActivityList)
        }

        /**
         * Adds a single [LastActivityList] to [Builder.lastActivityList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLastActivityList(lastActivityList: LastActivityList) = apply {
            body.addLastActivityList(lastActivityList)
        }

        fun lastActivityListOrg(lastActivityListOrg: List<String>) = apply {
            body.lastActivityListOrg(lastActivityListOrg)
        }

        /**
         * Sets [Builder.lastActivityListOrg] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastActivityListOrg] with a well-typed `List<String>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun lastActivityListOrg(lastActivityListOrg: JsonField<List<String>>) = apply {
            body.lastActivityListOrg(lastActivityListOrg)
        }

        /**
         * Adds a single [String] to [Builder.lastActivityListOrg].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addLastActivityListOrg(lastActivityListOrg: String) = apply {
            body.addLastActivityListOrg(lastActivityListOrg)
        }

        fun noReplyYet(noReplyYet: Boolean) = apply { body.noReplyYet(noReplyYet) }

        /**
         * Sets [Builder.noReplyYet] to an arbitrary JSON value.
         *
         * You should usually call [Builder.noReplyYet] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun noReplyYet(noReplyYet: JsonField<Boolean>) = apply { body.noReplyYet(noReplyYet) }

        fun onlyUpdatedThreads(onlyUpdatedThreads: Boolean) = apply {
            body.onlyUpdatedThreads(onlyUpdatedThreads)
        }

        /**
         * Sets [Builder.onlyUpdatedThreads] to an arbitrary JSON value.
         *
         * You should usually call [Builder.onlyUpdatedThreads] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun onlyUpdatedThreads(onlyUpdatedThreads: JsonField<Boolean>) = apply {
            body.onlyUpdatedThreads(onlyUpdatedThreads)
        }

        fun prospectOnly(prospectOnly: Boolean) = apply { body.prospectOnly(prospectOnly) }

        /**
         * Sets [Builder.prospectOnly] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectOnly] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun prospectOnly(prospectOnly: JsonField<Boolean>) = apply {
            body.prospectOnly(prospectOnly)
        }

        fun replySequenceEnabled(replySequenceEnabled: Boolean) = apply {
            body.replySequenceEnabled(replySequenceEnabled)
        }

        /**
         * Sets [Builder.replySequenceEnabled] to an arbitrary JSON value.
         *
         * You should usually call [Builder.replySequenceEnabled] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun replySequenceEnabled(replySequenceEnabled: JsonField<Boolean>) = apply {
            body.replySequenceEnabled(replySequenceEnabled)
        }

        fun searchedTags(searchedTags: List<String>) = apply { body.searchedTags(searchedTags) }

        /**
         * Sets [Builder.searchedTags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.searchedTags] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun searchedTags(searchedTags: JsonField<List<String>>) = apply {
            body.searchedTags(searchedTags)
        }

        /**
         * Adds a single [String] to [searchedTags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addSearchedTag(searchedTag: String) = apply { body.addSearchedTag(searchedTag) }

        fun searchTerm(searchTerm: String) = apply { body.searchTerm(searchTerm) }

        /**
         * Sets [Builder.searchTerm] to an arbitrary JSON value.
         *
         * You should usually call [Builder.searchTerm] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun searchTerm(searchTerm: JsonField<String>) = apply { body.searchTerm(searchTerm) }

        fun stepList(stepList: List<Int>) = apply { body.stepList(stepList) }

        /**
         * Sets [Builder.stepList] to an arbitrary JSON value.
         *
         * You should usually call [Builder.stepList] with a well-typed `List<Int>` value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun stepList(stepList: JsonField<List<Int>>) = apply { body.stepList(stepList) }

        /**
         * Adds a single [Int] to [Builder.stepList].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addStepList(stepList: Int) = apply { body.addStepList(stepList) }

        fun threadId(threadId: String) = apply { body.threadId(threadId) }

        /**
         * Sets [Builder.threadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.threadId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun threadId(threadId: JsonField<String>) = apply { body.threadId(threadId) }

        fun unwantedTags(unwantedTags: List<String>) = apply { body.unwantedTags(unwantedTags) }

        /**
         * Sets [Builder.unwantedTags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.unwantedTags] with a well-typed `List<String>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun unwantedTags(unwantedTags: JsonField<List<String>>) = apply {
            body.unwantedTags(unwantedTags)
        }

        /**
         * Adds a single [String] to [unwantedTags].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addUnwantedTag(unwantedTag: String) = apply { body.addUnwantedTag(unwantedTag) }

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            body.additionalProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            body.putAdditionalProperty(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                body.putAllAdditionalProperties(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply { body.removeAdditionalProperty(key) }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            body.removeAllAdditionalProperties(keys)
        }

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [SyncedMessageSyncInboxParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * .pg()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): SyncedMessageSyncInboxParams =
            SyncedMessageSyncInboxParams(
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
                checkRequired("pg", pg),
                inboxType,
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("linkedinAccountUuid", linkedinAccountUuid)
                pg.page().ifPresent { put("pg[page]", it.toString()) }
                pg.size().ifPresent { put("pg[size]", it.toString()) }
                pg.sort().ifPresent { put("pg[sort]", it.joinToString(",")) }
                pg._additionalProperties().forEach { (key, value) -> put(key, value) }
                inboxType?.let { put("inboxType", it) }
                putAll(additionalQueryParams)
            }
            .build()

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val campaignUuid: JsonField<String>,
        private val currentLinkedinAccountTag: JsonField<String>,
        private val failedMessage: JsonField<Boolean>,
        private val isArchived: JsonField<Boolean>,
        private val isCompleted: JsonField<Boolean>,
        private val isPaused: JsonField<Boolean>,
        private val isUnread: JsonField<Boolean>,
        private val lastActivityList: JsonField<List<LastActivityList>>,
        private val lastActivityListOrg: JsonField<List<String>>,
        private val noReplyYet: JsonField<Boolean>,
        private val onlyUpdatedThreads: JsonField<Boolean>,
        private val prospectOnly: JsonField<Boolean>,
        private val replySequenceEnabled: JsonField<Boolean>,
        private val searchedTags: JsonField<List<String>>,
        private val searchTerm: JsonField<String>,
        private val stepList: JsonField<List<Int>>,
        private val threadId: JsonField<String>,
        private val unwantedTags: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("campaignUuid")
            @ExcludeMissing
            campaignUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("currentLinkedinAccountTag")
            @ExcludeMissing
            currentLinkedinAccountTag: JsonField<String> = JsonMissing.of(),
            @JsonProperty("failedMessage")
            @ExcludeMissing
            failedMessage: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("isArchived")
            @ExcludeMissing
            isArchived: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("isCompleted")
            @ExcludeMissing
            isCompleted: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("isPaused")
            @ExcludeMissing
            isPaused: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("isUnread")
            @ExcludeMissing
            isUnread: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("lastActivityList")
            @ExcludeMissing
            lastActivityList: JsonField<List<LastActivityList>> = JsonMissing.of(),
            @JsonProperty("lastActivityListOrg")
            @ExcludeMissing
            lastActivityListOrg: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("noReplyYet")
            @ExcludeMissing
            noReplyYet: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("onlyUpdatedThreads")
            @ExcludeMissing
            onlyUpdatedThreads: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("prospectOnly")
            @ExcludeMissing
            prospectOnly: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("replySequenceEnabled")
            @ExcludeMissing
            replySequenceEnabled: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("searchedTags")
            @ExcludeMissing
            searchedTags: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("searchTerm")
            @ExcludeMissing
            searchTerm: JsonField<String> = JsonMissing.of(),
            @JsonProperty("stepList")
            @ExcludeMissing
            stepList: JsonField<List<Int>> = JsonMissing.of(),
            @JsonProperty("threadId")
            @ExcludeMissing
            threadId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("unwantedTags")
            @ExcludeMissing
            unwantedTags: JsonField<List<String>> = JsonMissing.of(),
        ) : this(
            campaignUuid,
            currentLinkedinAccountTag,
            failedMessage,
            isArchived,
            isCompleted,
            isPaused,
            isUnread,
            lastActivityList,
            lastActivityListOrg,
            noReplyYet,
            onlyUpdatedThreads,
            prospectOnly,
            replySequenceEnabled,
            searchedTags,
            searchTerm,
            stepList,
            threadId,
            unwantedTags,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun campaignUuid(): Optional<String> = campaignUuid.getOptional("campaignUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun currentLinkedinAccountTag(): Optional<String> =
            currentLinkedinAccountTag.getOptional("currentLinkedinAccountTag")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun failedMessage(): Optional<Boolean> = failedMessage.getOptional("failedMessage")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isArchived(): Optional<Boolean> = isArchived.getOptional("isArchived")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isCompleted(): Optional<Boolean> = isCompleted.getOptional("isCompleted")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isPaused(): Optional<Boolean> = isPaused.getOptional("isPaused")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isUnread(): Optional<Boolean> = isUnread.getOptional("isUnread")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun lastActivityList(): Optional<List<LastActivityList>> =
            lastActivityList.getOptional("lastActivityList")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun lastActivityListOrg(): Optional<List<String>> =
            lastActivityListOrg.getOptional("lastActivityListOrg")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun noReplyYet(): Optional<Boolean> = noReplyYet.getOptional("noReplyYet")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun onlyUpdatedThreads(): Optional<Boolean> =
            onlyUpdatedThreads.getOptional("onlyUpdatedThreads")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun prospectOnly(): Optional<Boolean> = prospectOnly.getOptional("prospectOnly")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun replySequenceEnabled(): Optional<Boolean> =
            replySequenceEnabled.getOptional("replySequenceEnabled")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun searchedTags(): Optional<List<String>> = searchedTags.getOptional("searchedTags")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun searchTerm(): Optional<String> = searchTerm.getOptional("searchTerm")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun stepList(): Optional<List<Int>> = stepList.getOptional("stepList")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun threadId(): Optional<String> = threadId.getOptional("threadId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun unwantedTags(): Optional<List<String>> = unwantedTags.getOptional("unwantedTags")

        /**
         * Returns the raw JSON value of [campaignUuid].
         *
         * Unlike [campaignUuid], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("campaignUuid")
        @ExcludeMissing
        fun _campaignUuid(): JsonField<String> = campaignUuid

        /**
         * Returns the raw JSON value of [currentLinkedinAccountTag].
         *
         * Unlike [currentLinkedinAccountTag], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("currentLinkedinAccountTag")
        @ExcludeMissing
        fun _currentLinkedinAccountTag(): JsonField<String> = currentLinkedinAccountTag

        /**
         * Returns the raw JSON value of [failedMessage].
         *
         * Unlike [failedMessage], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("failedMessage")
        @ExcludeMissing
        fun _failedMessage(): JsonField<Boolean> = failedMessage

        /**
         * Returns the raw JSON value of [isArchived].
         *
         * Unlike [isArchived], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("isArchived")
        @ExcludeMissing
        fun _isArchived(): JsonField<Boolean> = isArchived

        /**
         * Returns the raw JSON value of [isCompleted].
         *
         * Unlike [isCompleted], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("isCompleted")
        @ExcludeMissing
        fun _isCompleted(): JsonField<Boolean> = isCompleted

        /**
         * Returns the raw JSON value of [isPaused].
         *
         * Unlike [isPaused], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("isPaused") @ExcludeMissing fun _isPaused(): JsonField<Boolean> = isPaused

        /**
         * Returns the raw JSON value of [isUnread].
         *
         * Unlike [isUnread], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("isUnread") @ExcludeMissing fun _isUnread(): JsonField<Boolean> = isUnread

        /**
         * Returns the raw JSON value of [lastActivityList].
         *
         * Unlike [lastActivityList], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("lastActivityList")
        @ExcludeMissing
        fun _lastActivityList(): JsonField<List<LastActivityList>> = lastActivityList

        /**
         * Returns the raw JSON value of [lastActivityListOrg].
         *
         * Unlike [lastActivityListOrg], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("lastActivityListOrg")
        @ExcludeMissing
        fun _lastActivityListOrg(): JsonField<List<String>> = lastActivityListOrg

        /**
         * Returns the raw JSON value of [noReplyYet].
         *
         * Unlike [noReplyYet], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("noReplyYet")
        @ExcludeMissing
        fun _noReplyYet(): JsonField<Boolean> = noReplyYet

        /**
         * Returns the raw JSON value of [onlyUpdatedThreads].
         *
         * Unlike [onlyUpdatedThreads], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("onlyUpdatedThreads")
        @ExcludeMissing
        fun _onlyUpdatedThreads(): JsonField<Boolean> = onlyUpdatedThreads

        /**
         * Returns the raw JSON value of [prospectOnly].
         *
         * Unlike [prospectOnly], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("prospectOnly")
        @ExcludeMissing
        fun _prospectOnly(): JsonField<Boolean> = prospectOnly

        /**
         * Returns the raw JSON value of [replySequenceEnabled].
         *
         * Unlike [replySequenceEnabled], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("replySequenceEnabled")
        @ExcludeMissing
        fun _replySequenceEnabled(): JsonField<Boolean> = replySequenceEnabled

        /**
         * Returns the raw JSON value of [searchedTags].
         *
         * Unlike [searchedTags], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("searchedTags")
        @ExcludeMissing
        fun _searchedTags(): JsonField<List<String>> = searchedTags

        /**
         * Returns the raw JSON value of [searchTerm].
         *
         * Unlike [searchTerm], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("searchTerm")
        @ExcludeMissing
        fun _searchTerm(): JsonField<String> = searchTerm

        /**
         * Returns the raw JSON value of [stepList].
         *
         * Unlike [stepList], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("stepList") @ExcludeMissing fun _stepList(): JsonField<List<Int>> = stepList

        /**
         * Returns the raw JSON value of [threadId].
         *
         * Unlike [threadId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("threadId") @ExcludeMissing fun _threadId(): JsonField<String> = threadId

        /**
         * Returns the raw JSON value of [unwantedTags].
         *
         * Unlike [unwantedTags], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("unwantedTags")
        @ExcludeMissing
        fun _unwantedTags(): JsonField<List<String>> = unwantedTags

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Body]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Body]. */
        class Builder internal constructor() {

            private var campaignUuid: JsonField<String> = JsonMissing.of()
            private var currentLinkedinAccountTag: JsonField<String> = JsonMissing.of()
            private var failedMessage: JsonField<Boolean> = JsonMissing.of()
            private var isArchived: JsonField<Boolean> = JsonMissing.of()
            private var isCompleted: JsonField<Boolean> = JsonMissing.of()
            private var isPaused: JsonField<Boolean> = JsonMissing.of()
            private var isUnread: JsonField<Boolean> = JsonMissing.of()
            private var lastActivityList: JsonField<MutableList<LastActivityList>>? = null
            private var lastActivityListOrg: JsonField<MutableList<String>>? = null
            private var noReplyYet: JsonField<Boolean> = JsonMissing.of()
            private var onlyUpdatedThreads: JsonField<Boolean> = JsonMissing.of()
            private var prospectOnly: JsonField<Boolean> = JsonMissing.of()
            private var replySequenceEnabled: JsonField<Boolean> = JsonMissing.of()
            private var searchedTags: JsonField<MutableList<String>>? = null
            private var searchTerm: JsonField<String> = JsonMissing.of()
            private var stepList: JsonField<MutableList<Int>>? = null
            private var threadId: JsonField<String> = JsonMissing.of()
            private var unwantedTags: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                campaignUuid = body.campaignUuid
                currentLinkedinAccountTag = body.currentLinkedinAccountTag
                failedMessage = body.failedMessage
                isArchived = body.isArchived
                isCompleted = body.isCompleted
                isPaused = body.isPaused
                isUnread = body.isUnread
                lastActivityList = body.lastActivityList.map { it.toMutableList() }
                lastActivityListOrg = body.lastActivityListOrg.map { it.toMutableList() }
                noReplyYet = body.noReplyYet
                onlyUpdatedThreads = body.onlyUpdatedThreads
                prospectOnly = body.prospectOnly
                replySequenceEnabled = body.replySequenceEnabled
                searchedTags = body.searchedTags.map { it.toMutableList() }
                searchTerm = body.searchTerm
                stepList = body.stepList.map { it.toMutableList() }
                threadId = body.threadId
                unwantedTags = body.unwantedTags.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun campaignUuid(campaignUuid: String) = campaignUuid(JsonField.of(campaignUuid))

            /**
             * Sets [Builder.campaignUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.campaignUuid] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun campaignUuid(campaignUuid: JsonField<String>) = apply {
                this.campaignUuid = campaignUuid
            }

            fun currentLinkedinAccountTag(currentLinkedinAccountTag: String) =
                currentLinkedinAccountTag(JsonField.of(currentLinkedinAccountTag))

            /**
             * Sets [Builder.currentLinkedinAccountTag] to an arbitrary JSON value.
             *
             * You should usually call [Builder.currentLinkedinAccountTag] with a well-typed
             * [String] value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun currentLinkedinAccountTag(currentLinkedinAccountTag: JsonField<String>) = apply {
                this.currentLinkedinAccountTag = currentLinkedinAccountTag
            }

            fun failedMessage(failedMessage: Boolean) = failedMessage(JsonField.of(failedMessage))

            /**
             * Sets [Builder.failedMessage] to an arbitrary JSON value.
             *
             * You should usually call [Builder.failedMessage] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun failedMessage(failedMessage: JsonField<Boolean>) = apply {
                this.failedMessage = failedMessage
            }

            fun isArchived(isArchived: Boolean) = isArchived(JsonField.of(isArchived))

            /**
             * Sets [Builder.isArchived] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isArchived] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isArchived(isArchived: JsonField<Boolean>) = apply { this.isArchived = isArchived }

            fun isCompleted(isCompleted: Boolean) = isCompleted(JsonField.of(isCompleted))

            /**
             * Sets [Builder.isCompleted] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isCompleted] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isCompleted(isCompleted: JsonField<Boolean>) = apply {
                this.isCompleted = isCompleted
            }

            fun isPaused(isPaused: Boolean) = isPaused(JsonField.of(isPaused))

            /**
             * Sets [Builder.isPaused] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isPaused] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isPaused(isPaused: JsonField<Boolean>) = apply { this.isPaused = isPaused }

            fun isUnread(isUnread: Boolean) = isUnread(JsonField.of(isUnread))

            /**
             * Sets [Builder.isUnread] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isUnread] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isUnread(isUnread: JsonField<Boolean>) = apply { this.isUnread = isUnread }

            fun lastActivityList(lastActivityList: List<LastActivityList>) =
                lastActivityList(JsonField.of(lastActivityList))

            /**
             * Sets [Builder.lastActivityList] to an arbitrary JSON value.
             *
             * You should usually call [Builder.lastActivityList] with a well-typed
             * `List<LastActivityList>` value instead. This method is primarily for setting the
             * field to an undocumented or not yet supported value.
             */
            fun lastActivityList(lastActivityList: JsonField<List<LastActivityList>>) = apply {
                this.lastActivityList = lastActivityList.map { it.toMutableList() }
            }

            /**
             * Adds a single [LastActivityList] to [Builder.lastActivityList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLastActivityList(lastActivityList: LastActivityList) = apply {
                this.lastActivityList =
                    (this.lastActivityList ?: JsonField.of(mutableListOf())).also {
                        checkKnown("lastActivityList", it).add(lastActivityList)
                    }
            }

            fun lastActivityListOrg(lastActivityListOrg: List<String>) =
                lastActivityListOrg(JsonField.of(lastActivityListOrg))

            /**
             * Sets [Builder.lastActivityListOrg] to an arbitrary JSON value.
             *
             * You should usually call [Builder.lastActivityListOrg] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun lastActivityListOrg(lastActivityListOrg: JsonField<List<String>>) = apply {
                this.lastActivityListOrg = lastActivityListOrg.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [Builder.lastActivityListOrg].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLastActivityListOrg(lastActivityListOrg: String) = apply {
                this.lastActivityListOrg =
                    (this.lastActivityListOrg ?: JsonField.of(mutableListOf())).also {
                        checkKnown("lastActivityListOrg", it).add(lastActivityListOrg)
                    }
            }

            fun noReplyYet(noReplyYet: Boolean) = noReplyYet(JsonField.of(noReplyYet))

            /**
             * Sets [Builder.noReplyYet] to an arbitrary JSON value.
             *
             * You should usually call [Builder.noReplyYet] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun noReplyYet(noReplyYet: JsonField<Boolean>) = apply { this.noReplyYet = noReplyYet }

            fun onlyUpdatedThreads(onlyUpdatedThreads: Boolean) =
                onlyUpdatedThreads(JsonField.of(onlyUpdatedThreads))

            /**
             * Sets [Builder.onlyUpdatedThreads] to an arbitrary JSON value.
             *
             * You should usually call [Builder.onlyUpdatedThreads] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun onlyUpdatedThreads(onlyUpdatedThreads: JsonField<Boolean>) = apply {
                this.onlyUpdatedThreads = onlyUpdatedThreads
            }

            fun prospectOnly(prospectOnly: Boolean) = prospectOnly(JsonField.of(prospectOnly))

            /**
             * Sets [Builder.prospectOnly] to an arbitrary JSON value.
             *
             * You should usually call [Builder.prospectOnly] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun prospectOnly(prospectOnly: JsonField<Boolean>) = apply {
                this.prospectOnly = prospectOnly
            }

            fun replySequenceEnabled(replySequenceEnabled: Boolean) =
                replySequenceEnabled(JsonField.of(replySequenceEnabled))

            /**
             * Sets [Builder.replySequenceEnabled] to an arbitrary JSON value.
             *
             * You should usually call [Builder.replySequenceEnabled] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun replySequenceEnabled(replySequenceEnabled: JsonField<Boolean>) = apply {
                this.replySequenceEnabled = replySequenceEnabled
            }

            fun searchedTags(searchedTags: List<String>) = searchedTags(JsonField.of(searchedTags))

            /**
             * Sets [Builder.searchedTags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.searchedTags] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun searchedTags(searchedTags: JsonField<List<String>>) = apply {
                this.searchedTags = searchedTags.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [searchedTags].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSearchedTag(searchedTag: String) = apply {
                searchedTags =
                    (searchedTags ?: JsonField.of(mutableListOf())).also {
                        checkKnown("searchedTags", it).add(searchedTag)
                    }
            }

            fun searchTerm(searchTerm: String) = searchTerm(JsonField.of(searchTerm))

            /**
             * Sets [Builder.searchTerm] to an arbitrary JSON value.
             *
             * You should usually call [Builder.searchTerm] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun searchTerm(searchTerm: JsonField<String>) = apply { this.searchTerm = searchTerm }

            fun stepList(stepList: List<Int>) = stepList(JsonField.of(stepList))

            /**
             * Sets [Builder.stepList] to an arbitrary JSON value.
             *
             * You should usually call [Builder.stepList] with a well-typed `List<Int>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun stepList(stepList: JsonField<List<Int>>) = apply {
                this.stepList = stepList.map { it.toMutableList() }
            }

            /**
             * Adds a single [Int] to [Builder.stepList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addStepList(stepList: Int) = apply {
                this.stepList =
                    (this.stepList ?: JsonField.of(mutableListOf())).also {
                        checkKnown("stepList", it).add(stepList)
                    }
            }

            fun threadId(threadId: String) = threadId(JsonField.of(threadId))

            /**
             * Sets [Builder.threadId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.threadId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun threadId(threadId: JsonField<String>) = apply { this.threadId = threadId }

            fun unwantedTags(unwantedTags: List<String>) = unwantedTags(JsonField.of(unwantedTags))

            /**
             * Sets [Builder.unwantedTags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.unwantedTags] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun unwantedTags(unwantedTags: JsonField<List<String>>) = apply {
                this.unwantedTags = unwantedTags.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [unwantedTags].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addUnwantedTag(unwantedTag: String) = apply {
                unwantedTags =
                    (unwantedTags ?: JsonField.of(mutableListOf())).also {
                        checkKnown("unwantedTags", it).add(unwantedTag)
                    }
            }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Body].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Body =
                Body(
                    campaignUuid,
                    currentLinkedinAccountTag,
                    failedMessage,
                    isArchived,
                    isCompleted,
                    isPaused,
                    isUnread,
                    (lastActivityList ?: JsonMissing.of()).map { it.toImmutable() },
                    (lastActivityListOrg ?: JsonMissing.of()).map { it.toImmutable() },
                    noReplyYet,
                    onlyUpdatedThreads,
                    prospectOnly,
                    replySequenceEnabled,
                    (searchedTags ?: JsonMissing.of()).map { it.toImmutable() },
                    searchTerm,
                    (stepList ?: JsonMissing.of()).map { it.toImmutable() },
                    threadId,
                    (unwantedTags ?: JsonMissing.of()).map { it.toImmutable() },
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): Body = apply {
            if (validated) {
                return@apply
            }

            campaignUuid()
            currentLinkedinAccountTag()
            failedMessage()
            isArchived()
            isCompleted()
            isPaused()
            isUnread()
            lastActivityList().ifPresent { it.forEach { it.validate() } }
            lastActivityListOrg()
            noReplyYet()
            onlyUpdatedThreads()
            prospectOnly()
            replySequenceEnabled()
            searchedTags()
            searchTerm()
            stepList()
            threadId()
            unwantedTags()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SalesrobotDocsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (campaignUuid.asKnown().isPresent) 1 else 0) +
                (if (currentLinkedinAccountTag.asKnown().isPresent) 1 else 0) +
                (if (failedMessage.asKnown().isPresent) 1 else 0) +
                (if (isArchived.asKnown().isPresent) 1 else 0) +
                (if (isCompleted.asKnown().isPresent) 1 else 0) +
                (if (isPaused.asKnown().isPresent) 1 else 0) +
                (if (isUnread.asKnown().isPresent) 1 else 0) +
                (lastActivityList.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (lastActivityListOrg.asKnown().getOrNull()?.size ?: 0) +
                (if (noReplyYet.asKnown().isPresent) 1 else 0) +
                (if (onlyUpdatedThreads.asKnown().isPresent) 1 else 0) +
                (if (prospectOnly.asKnown().isPresent) 1 else 0) +
                (if (replySequenceEnabled.asKnown().isPresent) 1 else 0) +
                (searchedTags.asKnown().getOrNull()?.size ?: 0) +
                (if (searchTerm.asKnown().isPresent) 1 else 0) +
                (stepList.asKnown().getOrNull()?.size ?: 0) +
                (if (threadId.asKnown().isPresent) 1 else 0) +
                (unwantedTags.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                campaignUuid == other.campaignUuid &&
                currentLinkedinAccountTag == other.currentLinkedinAccountTag &&
                failedMessage == other.failedMessage &&
                isArchived == other.isArchived &&
                isCompleted == other.isCompleted &&
                isPaused == other.isPaused &&
                isUnread == other.isUnread &&
                lastActivityList == other.lastActivityList &&
                lastActivityListOrg == other.lastActivityListOrg &&
                noReplyYet == other.noReplyYet &&
                onlyUpdatedThreads == other.onlyUpdatedThreads &&
                prospectOnly == other.prospectOnly &&
                replySequenceEnabled == other.replySequenceEnabled &&
                searchedTags == other.searchedTags &&
                searchTerm == other.searchTerm &&
                stepList == other.stepList &&
                threadId == other.threadId &&
                unwantedTags == other.unwantedTags &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                campaignUuid,
                currentLinkedinAccountTag,
                failedMessage,
                isArchived,
                isCompleted,
                isPaused,
                isUnread,
                lastActivityList,
                lastActivityListOrg,
                noReplyYet,
                onlyUpdatedThreads,
                prospectOnly,
                replySequenceEnabled,
                searchedTags,
                searchTerm,
                stepList,
                threadId,
                unwantedTags,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{campaignUuid=$campaignUuid, currentLinkedinAccountTag=$currentLinkedinAccountTag, failedMessage=$failedMessage, isArchived=$isArchived, isCompleted=$isCompleted, isPaused=$isPaused, isUnread=$isUnread, lastActivityList=$lastActivityList, lastActivityListOrg=$lastActivityListOrg, noReplyYet=$noReplyYet, onlyUpdatedThreads=$onlyUpdatedThreads, prospectOnly=$prospectOnly, replySequenceEnabled=$replySequenceEnabled, searchedTags=$searchedTags, searchTerm=$searchTerm, stepList=$stepList, threadId=$threadId, unwantedTags=$unwantedTags, additionalProperties=$additionalProperties}"
    }

    class LastActivityList @JsonCreator private constructor(private val value: JsonField<String>) :
        Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val CONNECTED = of("CONNECTED")

            @JvmField val OPENED = of("OPENED")

            @JvmField val REPLIED = of("REPLIED")

            @JvmField val REPLIED_AFTER_UNPAUSING = of("REPLIED_AFTER_UNPAUSING")

            @JvmField val GROUP_MESSAGE_ACCEPTED = of("GROUP_MESSAGE_ACCEPTED")

            @JvmField val INMAIL_REJECTED = of("INMAIL_REJECTED")

            @JvmField val REPLIED_TO_EMAIL = of("REPLIED_TO_EMAIL")

            @JvmField val REPLIED_TO_EMAIL_AFTER_UNPAUSING = of("REPLIED_TO_EMAIL_AFTER_UNPAUSING")

            @JvmStatic fun of(value: String) = LastActivityList(JsonField.of(value))
        }

        /** An enum containing [LastActivityList]'s known values. */
        enum class Known {
            CONNECTED,
            OPENED,
            REPLIED,
            REPLIED_AFTER_UNPAUSING,
            GROUP_MESSAGE_ACCEPTED,
            INMAIL_REJECTED,
            REPLIED_TO_EMAIL,
            REPLIED_TO_EMAIL_AFTER_UNPAUSING,
        }

        /**
         * An enum containing [LastActivityList]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [LastActivityList] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            CONNECTED,
            OPENED,
            REPLIED,
            REPLIED_AFTER_UNPAUSING,
            GROUP_MESSAGE_ACCEPTED,
            INMAIL_REJECTED,
            REPLIED_TO_EMAIL,
            REPLIED_TO_EMAIL_AFTER_UNPAUSING,
            /**
             * An enum member indicating that [LastActivityList] was instantiated with an unknown
             * value.
             */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                CONNECTED -> Value.CONNECTED
                OPENED -> Value.OPENED
                REPLIED -> Value.REPLIED
                REPLIED_AFTER_UNPAUSING -> Value.REPLIED_AFTER_UNPAUSING
                GROUP_MESSAGE_ACCEPTED -> Value.GROUP_MESSAGE_ACCEPTED
                INMAIL_REJECTED -> Value.INMAIL_REJECTED
                REPLIED_TO_EMAIL -> Value.REPLIED_TO_EMAIL
                REPLIED_TO_EMAIL_AFTER_UNPAUSING -> Value.REPLIED_TO_EMAIL_AFTER_UNPAUSING
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
         *   known member.
         */
        fun known(): Known =
            when (this) {
                CONNECTED -> Known.CONNECTED
                OPENED -> Known.OPENED
                REPLIED -> Known.REPLIED
                REPLIED_AFTER_UNPAUSING -> Known.REPLIED_AFTER_UNPAUSING
                GROUP_MESSAGE_ACCEPTED -> Known.GROUP_MESSAGE_ACCEPTED
                INMAIL_REJECTED -> Known.INMAIL_REJECTED
                REPLIED_TO_EMAIL -> Known.REPLIED_TO_EMAIL
                REPLIED_TO_EMAIL_AFTER_UNPAUSING -> Known.REPLIED_TO_EMAIL_AFTER_UNPAUSING
                else -> throw SalesrobotDocsInvalidDataException("Unknown LastActivityList: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws SalesrobotDocsInvalidDataException if this class instance's value does not have
         *   the expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                SalesrobotDocsInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match
         *   its expected type.
         */
        fun validate(): LastActivityList = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: SalesrobotDocsInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is LastActivityList && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is SyncedMessageSyncInboxParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            pg == other.pg &&
            inboxType == other.inboxType &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            linkedinAccountUuid,
            pg,
            inboxType,
            body,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "SyncedMessageSyncInboxParams{linkedinAccountUuid=$linkedinAccountUuid, pg=$pg, inboxType=$inboxType, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
