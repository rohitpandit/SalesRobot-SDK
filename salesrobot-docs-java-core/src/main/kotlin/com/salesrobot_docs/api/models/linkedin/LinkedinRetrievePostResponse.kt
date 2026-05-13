// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class LinkedinRetrievePostResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<Data>,
    private val message: JsonField<String>,
    private val success: JsonField<Boolean>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of(),
        @JsonProperty("message") @ExcludeMissing message: JsonField<String> = JsonMissing.of(),
        @JsonProperty("success") @ExcludeMissing success: JsonField<Boolean> = JsonMissing.of(),
    ) : this(data, message, success, mutableMapOf())

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun data(): Optional<Data> = data.getOptional("data")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun message(): Optional<String> = message.getOptional("message")

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun success(): Optional<Boolean> = success.getOptional("success")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<Data> = data

    /**
     * Returns the raw JSON value of [message].
     *
     * Unlike [message], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message") @ExcludeMissing fun _message(): JsonField<String> = message

    /**
     * Returns the raw JSON value of [success].
     *
     * Unlike [success], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("success") @ExcludeMissing fun _success(): JsonField<Boolean> = success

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

        /**
         * Returns a mutable builder for constructing an instance of [LinkedinRetrievePostResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinRetrievePostResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(linkedinRetrievePostResponse: LinkedinRetrievePostResponse) = apply {
            data = linkedinRetrievePostResponse.data
            message = linkedinRetrievePostResponse.message
            success = linkedinRetrievePostResponse.success
            additionalProperties = linkedinRetrievePostResponse.additionalProperties.toMutableMap()
        }

        fun data(data: Data) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<Data>) = apply { this.data = data }

        fun message(message: String) = message(JsonField.of(message))

        /**
         * Sets [Builder.message] to an arbitrary JSON value.
         *
         * You should usually call [Builder.message] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun message(message: JsonField<String>) = apply { this.message = message }

        fun success(success: Boolean) = success(JsonField.of(success))

        /**
         * Sets [Builder.success] to an arbitrary JSON value.
         *
         * You should usually call [Builder.success] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun success(success: JsonField<Boolean>) = apply { this.success = success }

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
         * Returns an immutable instance of [LinkedinRetrievePostResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): LinkedinRetrievePostResponse =
            LinkedinRetrievePostResponse(
                data,
                message,
                success,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): LinkedinRetrievePostResponse = apply {
        if (validated) {
            return@apply
        }

        data().ifPresent { it.validate() }
        message()
        success()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (data.asKnown().getOrNull()?.validity() ?: 0) +
            (if (message.asKnown().isPresent) 1 else 0) +
            (if (success.asKnown().isPresent) 1 else 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val analytics: JsonField<Analytics>,
        private val attachments: JsonField<List<Attachment>>,
        private val author: JsonField<Author>,
        private val commentCounter: JsonField<Int>,
        private val date: JsonField<String>,
        private val group: JsonField<Group>,
        private val impressionsCounter: JsonField<Int>,
        private val isRepost: JsonField<Boolean>,
        private val mentions: JsonField<List<Mention>>,
        private val object_: JsonField<String>,
        private val parsedDatetime: JsonField<String>,
        private val permissions: JsonField<Permissions>,
        private val poll: JsonField<Poll>,
        private val provider: JsonField<String>,
        private val reactionCounter: JsonField<Int>,
        private val repostContent: JsonField<RepostContent>,
        private val repostCounter: JsonField<Int>,
        private val repostId: JsonField<String>,
        private val repostedBy: JsonField<RepostedBy>,
        private val shareUrl: JsonField<String>,
        private val socialId: JsonField<String>,
        private val text: JsonField<String>,
        private val title: JsonField<String>,
        private val userReacted: JsonField<String>,
        private val writtenBy: JsonField<WrittenBy>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("analytics")
            @ExcludeMissing
            analytics: JsonField<Analytics> = JsonMissing.of(),
            @JsonProperty("attachments")
            @ExcludeMissing
            attachments: JsonField<List<Attachment>> = JsonMissing.of(),
            @JsonProperty("author") @ExcludeMissing author: JsonField<Author> = JsonMissing.of(),
            @JsonProperty("comment_counter")
            @ExcludeMissing
            commentCounter: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("date") @ExcludeMissing date: JsonField<String> = JsonMissing.of(),
            @JsonProperty("group") @ExcludeMissing group: JsonField<Group> = JsonMissing.of(),
            @JsonProperty("impressions_counter")
            @ExcludeMissing
            impressionsCounter: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("is_repost")
            @ExcludeMissing
            isRepost: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("mentions")
            @ExcludeMissing
            mentions: JsonField<List<Mention>> = JsonMissing.of(),
            @JsonProperty("object") @ExcludeMissing object_: JsonField<String> = JsonMissing.of(),
            @JsonProperty("parsed_datetime")
            @ExcludeMissing
            parsedDatetime: JsonField<String> = JsonMissing.of(),
            @JsonProperty("permissions")
            @ExcludeMissing
            permissions: JsonField<Permissions> = JsonMissing.of(),
            @JsonProperty("poll") @ExcludeMissing poll: JsonField<Poll> = JsonMissing.of(),
            @JsonProperty("provider")
            @ExcludeMissing
            provider: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reaction_counter")
            @ExcludeMissing
            reactionCounter: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("repost_content")
            @ExcludeMissing
            repostContent: JsonField<RepostContent> = JsonMissing.of(),
            @JsonProperty("repost_counter")
            @ExcludeMissing
            repostCounter: JsonField<Int> = JsonMissing.of(),
            @JsonProperty("repost_id")
            @ExcludeMissing
            repostId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("reposted_by")
            @ExcludeMissing
            repostedBy: JsonField<RepostedBy> = JsonMissing.of(),
            @JsonProperty("share_url")
            @ExcludeMissing
            shareUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("social_id")
            @ExcludeMissing
            socialId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("text") @ExcludeMissing text: JsonField<String> = JsonMissing.of(),
            @JsonProperty("title") @ExcludeMissing title: JsonField<String> = JsonMissing.of(),
            @JsonProperty("user_reacted")
            @ExcludeMissing
            userReacted: JsonField<String> = JsonMissing.of(),
            @JsonProperty("written_by")
            @ExcludeMissing
            writtenBy: JsonField<WrittenBy> = JsonMissing.of(),
        ) : this(
            id,
            analytics,
            attachments,
            author,
            commentCounter,
            date,
            group,
            impressionsCounter,
            isRepost,
            mentions,
            object_,
            parsedDatetime,
            permissions,
            poll,
            provider,
            reactionCounter,
            repostContent,
            repostCounter,
            repostId,
            repostedBy,
            shareUrl,
            socialId,
            text,
            title,
            userReacted,
            writtenBy,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun id(): Optional<String> = id.getOptional("id")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun analytics(): Optional<Analytics> = analytics.getOptional("analytics")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun attachments(): Optional<List<Attachment>> = attachments.getOptional("attachments")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun author(): Optional<Author> = author.getOptional("author")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun commentCounter(): Optional<Int> = commentCounter.getOptional("comment_counter")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun date(): Optional<String> = date.getOptional("date")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun group(): Optional<Group> = group.getOptional("group")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun impressionsCounter(): Optional<Int> =
            impressionsCounter.getOptional("impressions_counter")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isRepost(): Optional<Boolean> = isRepost.getOptional("is_repost")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun mentions(): Optional<List<Mention>> = mentions.getOptional("mentions")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun object_(): Optional<String> = object_.getOptional("object")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun parsedDatetime(): Optional<String> = parsedDatetime.getOptional("parsed_datetime")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun permissions(): Optional<Permissions> = permissions.getOptional("permissions")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun poll(): Optional<Poll> = poll.getOptional("poll")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun provider(): Optional<String> = provider.getOptional("provider")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun reactionCounter(): Optional<Int> = reactionCounter.getOptional("reaction_counter")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun repostContent(): Optional<RepostContent> = repostContent.getOptional("repost_content")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun repostCounter(): Optional<Int> = repostCounter.getOptional("repost_counter")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun repostId(): Optional<String> = repostId.getOptional("repost_id")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun repostedBy(): Optional<RepostedBy> = repostedBy.getOptional("reposted_by")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun shareUrl(): Optional<String> = shareUrl.getOptional("share_url")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun socialId(): Optional<String> = socialId.getOptional("social_id")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun text(): Optional<String> = text.getOptional("text")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun title(): Optional<String> = title.getOptional("title")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun userReacted(): Optional<String> = userReacted.getOptional("user_reacted")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun writtenBy(): Optional<WrittenBy> = writtenBy.getOptional("written_by")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [analytics].
         *
         * Unlike [analytics], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("analytics")
        @ExcludeMissing
        fun _analytics(): JsonField<Analytics> = analytics

        /**
         * Returns the raw JSON value of [attachments].
         *
         * Unlike [attachments], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("attachments")
        @ExcludeMissing
        fun _attachments(): JsonField<List<Attachment>> = attachments

        /**
         * Returns the raw JSON value of [author].
         *
         * Unlike [author], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("author") @ExcludeMissing fun _author(): JsonField<Author> = author

        /**
         * Returns the raw JSON value of [commentCounter].
         *
         * Unlike [commentCounter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("comment_counter")
        @ExcludeMissing
        fun _commentCounter(): JsonField<Int> = commentCounter

        /**
         * Returns the raw JSON value of [date].
         *
         * Unlike [date], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("date") @ExcludeMissing fun _date(): JsonField<String> = date

        /**
         * Returns the raw JSON value of [group].
         *
         * Unlike [group], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("group") @ExcludeMissing fun _group(): JsonField<Group> = group

        /**
         * Returns the raw JSON value of [impressionsCounter].
         *
         * Unlike [impressionsCounter], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("impressions_counter")
        @ExcludeMissing
        fun _impressionsCounter(): JsonField<Int> = impressionsCounter

        /**
         * Returns the raw JSON value of [isRepost].
         *
         * Unlike [isRepost], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("is_repost") @ExcludeMissing fun _isRepost(): JsonField<Boolean> = isRepost

        /**
         * Returns the raw JSON value of [mentions].
         *
         * Unlike [mentions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("mentions")
        @ExcludeMissing
        fun _mentions(): JsonField<List<Mention>> = mentions

        /**
         * Returns the raw JSON value of [object_].
         *
         * Unlike [object_], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<String> = object_

        /**
         * Returns the raw JSON value of [parsedDatetime].
         *
         * Unlike [parsedDatetime], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("parsed_datetime")
        @ExcludeMissing
        fun _parsedDatetime(): JsonField<String> = parsedDatetime

        /**
         * Returns the raw JSON value of [permissions].
         *
         * Unlike [permissions], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("permissions")
        @ExcludeMissing
        fun _permissions(): JsonField<Permissions> = permissions

        /**
         * Returns the raw JSON value of [poll].
         *
         * Unlike [poll], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("poll") @ExcludeMissing fun _poll(): JsonField<Poll> = poll

        /**
         * Returns the raw JSON value of [provider].
         *
         * Unlike [provider], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("provider") @ExcludeMissing fun _provider(): JsonField<String> = provider

        /**
         * Returns the raw JSON value of [reactionCounter].
         *
         * Unlike [reactionCounter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("reaction_counter")
        @ExcludeMissing
        fun _reactionCounter(): JsonField<Int> = reactionCounter

        /**
         * Returns the raw JSON value of [repostContent].
         *
         * Unlike [repostContent], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("repost_content")
        @ExcludeMissing
        fun _repostContent(): JsonField<RepostContent> = repostContent

        /**
         * Returns the raw JSON value of [repostCounter].
         *
         * Unlike [repostCounter], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("repost_counter")
        @ExcludeMissing
        fun _repostCounter(): JsonField<Int> = repostCounter

        /**
         * Returns the raw JSON value of [repostId].
         *
         * Unlike [repostId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("repost_id") @ExcludeMissing fun _repostId(): JsonField<String> = repostId

        /**
         * Returns the raw JSON value of [repostedBy].
         *
         * Unlike [repostedBy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("reposted_by")
        @ExcludeMissing
        fun _repostedBy(): JsonField<RepostedBy> = repostedBy

        /**
         * Returns the raw JSON value of [shareUrl].
         *
         * Unlike [shareUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("share_url") @ExcludeMissing fun _shareUrl(): JsonField<String> = shareUrl

        /**
         * Returns the raw JSON value of [socialId].
         *
         * Unlike [socialId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("social_id") @ExcludeMissing fun _socialId(): JsonField<String> = socialId

        /**
         * Returns the raw JSON value of [text].
         *
         * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<String> = text

        /**
         * Returns the raw JSON value of [title].
         *
         * Unlike [title], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("title") @ExcludeMissing fun _title(): JsonField<String> = title

        /**
         * Returns the raw JSON value of [userReacted].
         *
         * Unlike [userReacted], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("user_reacted")
        @ExcludeMissing
        fun _userReacted(): JsonField<String> = userReacted

        /**
         * Returns the raw JSON value of [writtenBy].
         *
         * Unlike [writtenBy], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("written_by")
        @ExcludeMissing
        fun _writtenBy(): JsonField<WrittenBy> = writtenBy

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

            /** Returns a mutable builder for constructing an instance of [Data]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var id: JsonField<String> = JsonMissing.of()
            private var analytics: JsonField<Analytics> = JsonMissing.of()
            private var attachments: JsonField<MutableList<Attachment>>? = null
            private var author: JsonField<Author> = JsonMissing.of()
            private var commentCounter: JsonField<Int> = JsonMissing.of()
            private var date: JsonField<String> = JsonMissing.of()
            private var group: JsonField<Group> = JsonMissing.of()
            private var impressionsCounter: JsonField<Int> = JsonMissing.of()
            private var isRepost: JsonField<Boolean> = JsonMissing.of()
            private var mentions: JsonField<MutableList<Mention>>? = null
            private var object_: JsonField<String> = JsonMissing.of()
            private var parsedDatetime: JsonField<String> = JsonMissing.of()
            private var permissions: JsonField<Permissions> = JsonMissing.of()
            private var poll: JsonField<Poll> = JsonMissing.of()
            private var provider: JsonField<String> = JsonMissing.of()
            private var reactionCounter: JsonField<Int> = JsonMissing.of()
            private var repostContent: JsonField<RepostContent> = JsonMissing.of()
            private var repostCounter: JsonField<Int> = JsonMissing.of()
            private var repostId: JsonField<String> = JsonMissing.of()
            private var repostedBy: JsonField<RepostedBy> = JsonMissing.of()
            private var shareUrl: JsonField<String> = JsonMissing.of()
            private var socialId: JsonField<String> = JsonMissing.of()
            private var text: JsonField<String> = JsonMissing.of()
            private var title: JsonField<String> = JsonMissing.of()
            private var userReacted: JsonField<String> = JsonMissing.of()
            private var writtenBy: JsonField<WrittenBy> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                id = data.id
                analytics = data.analytics
                attachments = data.attachments.map { it.toMutableList() }
                author = data.author
                commentCounter = data.commentCounter
                date = data.date
                group = data.group
                impressionsCounter = data.impressionsCounter
                isRepost = data.isRepost
                mentions = data.mentions.map { it.toMutableList() }
                object_ = data.object_
                parsedDatetime = data.parsedDatetime
                permissions = data.permissions
                poll = data.poll
                provider = data.provider
                reactionCounter = data.reactionCounter
                repostContent = data.repostContent
                repostCounter = data.repostCounter
                repostId = data.repostId
                repostedBy = data.repostedBy
                shareUrl = data.shareUrl
                socialId = data.socialId
                text = data.text
                title = data.title
                userReacted = data.userReacted
                writtenBy = data.writtenBy
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            fun analytics(analytics: Analytics) = analytics(JsonField.of(analytics))

            /**
             * Sets [Builder.analytics] to an arbitrary JSON value.
             *
             * You should usually call [Builder.analytics] with a well-typed [Analytics] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun analytics(analytics: JsonField<Analytics>) = apply { this.analytics = analytics }

            fun attachments(attachments: List<Attachment>) = attachments(JsonField.of(attachments))

            /**
             * Sets [Builder.attachments] to an arbitrary JSON value.
             *
             * You should usually call [Builder.attachments] with a well-typed `List<Attachment>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun attachments(attachments: JsonField<List<Attachment>>) = apply {
                this.attachments = attachments.map { it.toMutableList() }
            }

            /**
             * Adds a single [Attachment] to [attachments].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addAttachment(attachment: Attachment) = apply {
                attachments =
                    (attachments ?: JsonField.of(mutableListOf())).also {
                        checkKnown("attachments", it).add(attachment)
                    }
            }

            fun author(author: Author) = author(JsonField.of(author))

            /**
             * Sets [Builder.author] to an arbitrary JSON value.
             *
             * You should usually call [Builder.author] with a well-typed [Author] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun author(author: JsonField<Author>) = apply { this.author = author }

            fun commentCounter(commentCounter: Int) = commentCounter(JsonField.of(commentCounter))

            /**
             * Sets [Builder.commentCounter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.commentCounter] with a well-typed [Int] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun commentCounter(commentCounter: JsonField<Int>) = apply {
                this.commentCounter = commentCounter
            }

            fun date(date: String) = date(JsonField.of(date))

            /**
             * Sets [Builder.date] to an arbitrary JSON value.
             *
             * You should usually call [Builder.date] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun date(date: JsonField<String>) = apply { this.date = date }

            fun group(group: Group) = group(JsonField.of(group))

            /**
             * Sets [Builder.group] to an arbitrary JSON value.
             *
             * You should usually call [Builder.group] with a well-typed [Group] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun group(group: JsonField<Group>) = apply { this.group = group }

            fun impressionsCounter(impressionsCounter: Int) =
                impressionsCounter(JsonField.of(impressionsCounter))

            /**
             * Sets [Builder.impressionsCounter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.impressionsCounter] with a well-typed [Int] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun impressionsCounter(impressionsCounter: JsonField<Int>) = apply {
                this.impressionsCounter = impressionsCounter
            }

            fun isRepost(isRepost: Boolean) = isRepost(JsonField.of(isRepost))

            /**
             * Sets [Builder.isRepost] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isRepost] with a well-typed [Boolean] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isRepost(isRepost: JsonField<Boolean>) = apply { this.isRepost = isRepost }

            fun mentions(mentions: List<Mention>) = mentions(JsonField.of(mentions))

            /**
             * Sets [Builder.mentions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.mentions] with a well-typed `List<Mention>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun mentions(mentions: JsonField<List<Mention>>) = apply {
                this.mentions = mentions.map { it.toMutableList() }
            }

            /**
             * Adds a single [Mention] to [mentions].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addMention(mention: Mention) = apply {
                mentions =
                    (mentions ?: JsonField.of(mutableListOf())).also {
                        checkKnown("mentions", it).add(mention)
                    }
            }

            fun object_(object_: String) = object_(JsonField.of(object_))

            /**
             * Sets [Builder.object_] to an arbitrary JSON value.
             *
             * You should usually call [Builder.object_] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun object_(object_: JsonField<String>) = apply { this.object_ = object_ }

            fun parsedDatetime(parsedDatetime: String) =
                parsedDatetime(JsonField.of(parsedDatetime))

            /**
             * Sets [Builder.parsedDatetime] to an arbitrary JSON value.
             *
             * You should usually call [Builder.parsedDatetime] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun parsedDatetime(parsedDatetime: JsonField<String>) = apply {
                this.parsedDatetime = parsedDatetime
            }

            fun permissions(permissions: Permissions) = permissions(JsonField.of(permissions))

            /**
             * Sets [Builder.permissions] to an arbitrary JSON value.
             *
             * You should usually call [Builder.permissions] with a well-typed [Permissions] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun permissions(permissions: JsonField<Permissions>) = apply {
                this.permissions = permissions
            }

            fun poll(poll: Poll) = poll(JsonField.of(poll))

            /**
             * Sets [Builder.poll] to an arbitrary JSON value.
             *
             * You should usually call [Builder.poll] with a well-typed [Poll] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun poll(poll: JsonField<Poll>) = apply { this.poll = poll }

            fun provider(provider: String) = provider(JsonField.of(provider))

            /**
             * Sets [Builder.provider] to an arbitrary JSON value.
             *
             * You should usually call [Builder.provider] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun provider(provider: JsonField<String>) = apply { this.provider = provider }

            fun reactionCounter(reactionCounter: Int) =
                reactionCounter(JsonField.of(reactionCounter))

            /**
             * Sets [Builder.reactionCounter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.reactionCounter] with a well-typed [Int] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun reactionCounter(reactionCounter: JsonField<Int>) = apply {
                this.reactionCounter = reactionCounter
            }

            fun repostContent(repostContent: RepostContent) =
                repostContent(JsonField.of(repostContent))

            /**
             * Sets [Builder.repostContent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.repostContent] with a well-typed [RepostContent]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun repostContent(repostContent: JsonField<RepostContent>) = apply {
                this.repostContent = repostContent
            }

            fun repostCounter(repostCounter: Int) = repostCounter(JsonField.of(repostCounter))

            /**
             * Sets [Builder.repostCounter] to an arbitrary JSON value.
             *
             * You should usually call [Builder.repostCounter] with a well-typed [Int] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun repostCounter(repostCounter: JsonField<Int>) = apply {
                this.repostCounter = repostCounter
            }

            fun repostId(repostId: String) = repostId(JsonField.of(repostId))

            /**
             * Sets [Builder.repostId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.repostId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun repostId(repostId: JsonField<String>) = apply { this.repostId = repostId }

            fun repostedBy(repostedBy: RepostedBy) = repostedBy(JsonField.of(repostedBy))

            /**
             * Sets [Builder.repostedBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.repostedBy] with a well-typed [RepostedBy] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun repostedBy(repostedBy: JsonField<RepostedBy>) = apply {
                this.repostedBy = repostedBy
            }

            fun shareUrl(shareUrl: String) = shareUrl(JsonField.of(shareUrl))

            /**
             * Sets [Builder.shareUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.shareUrl] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun shareUrl(shareUrl: JsonField<String>) = apply { this.shareUrl = shareUrl }

            fun socialId(socialId: String) = socialId(JsonField.of(socialId))

            /**
             * Sets [Builder.socialId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.socialId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun socialId(socialId: JsonField<String>) = apply { this.socialId = socialId }

            fun text(text: String) = text(JsonField.of(text))

            /**
             * Sets [Builder.text] to an arbitrary JSON value.
             *
             * You should usually call [Builder.text] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun text(text: JsonField<String>) = apply { this.text = text }

            fun title(title: String) = title(JsonField.of(title))

            /**
             * Sets [Builder.title] to an arbitrary JSON value.
             *
             * You should usually call [Builder.title] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun title(title: JsonField<String>) = apply { this.title = title }

            fun userReacted(userReacted: String) = userReacted(JsonField.of(userReacted))

            /**
             * Sets [Builder.userReacted] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userReacted] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun userReacted(userReacted: JsonField<String>) = apply {
                this.userReacted = userReacted
            }

            fun writtenBy(writtenBy: WrittenBy) = writtenBy(JsonField.of(writtenBy))

            /**
             * Sets [Builder.writtenBy] to an arbitrary JSON value.
             *
             * You should usually call [Builder.writtenBy] with a well-typed [WrittenBy] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun writtenBy(writtenBy: JsonField<WrittenBy>) = apply { this.writtenBy = writtenBy }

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
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Data =
                Data(
                    id,
                    analytics,
                    (attachments ?: JsonMissing.of()).map { it.toImmutable() },
                    author,
                    commentCounter,
                    date,
                    group,
                    impressionsCounter,
                    isRepost,
                    (mentions ?: JsonMissing.of()).map { it.toImmutable() },
                    object_,
                    parsedDatetime,
                    permissions,
                    poll,
                    provider,
                    reactionCounter,
                    repostContent,
                    repostCounter,
                    repostId,
                    repostedBy,
                    shareUrl,
                    socialId,
                    text,
                    title,
                    userReacted,
                    writtenBy,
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
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            id()
            analytics().ifPresent { it.validate() }
            attachments().ifPresent { it.forEach { it.validate() } }
            author().ifPresent { it.validate() }
            commentCounter()
            date()
            group().ifPresent { it.validate() }
            impressionsCounter()
            isRepost()
            mentions().ifPresent { it.forEach { it.validate() } }
            object_()
            parsedDatetime()
            permissions().ifPresent { it.validate() }
            poll().ifPresent { it.validate() }
            provider()
            reactionCounter()
            repostContent().ifPresent { it.validate() }
            repostCounter()
            repostId()
            repostedBy().ifPresent { it.validate() }
            shareUrl()
            socialId()
            text()
            title()
            userReacted()
            writtenBy().ifPresent { it.validate() }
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
            (if (id.asKnown().isPresent) 1 else 0) +
                (analytics.asKnown().getOrNull()?.validity() ?: 0) +
                (attachments.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (author.asKnown().getOrNull()?.validity() ?: 0) +
                (if (commentCounter.asKnown().isPresent) 1 else 0) +
                (if (date.asKnown().isPresent) 1 else 0) +
                (group.asKnown().getOrNull()?.validity() ?: 0) +
                (if (impressionsCounter.asKnown().isPresent) 1 else 0) +
                (if (isRepost.asKnown().isPresent) 1 else 0) +
                (mentions.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (object_.asKnown().isPresent) 1 else 0) +
                (if (parsedDatetime.asKnown().isPresent) 1 else 0) +
                (permissions.asKnown().getOrNull()?.validity() ?: 0) +
                (poll.asKnown().getOrNull()?.validity() ?: 0) +
                (if (provider.asKnown().isPresent) 1 else 0) +
                (if (reactionCounter.asKnown().isPresent) 1 else 0) +
                (repostContent.asKnown().getOrNull()?.validity() ?: 0) +
                (if (repostCounter.asKnown().isPresent) 1 else 0) +
                (if (repostId.asKnown().isPresent) 1 else 0) +
                (repostedBy.asKnown().getOrNull()?.validity() ?: 0) +
                (if (shareUrl.asKnown().isPresent) 1 else 0) +
                (if (socialId.asKnown().isPresent) 1 else 0) +
                (if (text.asKnown().isPresent) 1 else 0) +
                (if (title.asKnown().isPresent) 1 else 0) +
                (if (userReacted.asKnown().isPresent) 1 else 0) +
                (writtenBy.asKnown().getOrNull()?.validity() ?: 0)

        class Analytics
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val clicks: JsonField<Int>,
            private val clickthroughRate: JsonField<Double>,
            private val engagementRate: JsonField<Double>,
            private val engagements: JsonField<Int>,
            private val followersGainedFromThisPost: JsonField<Int>,
            private val impressions: JsonField<Int>,
            private val membersReached: JsonField<Int>,
            private val pageViewersFromThisPost: JsonField<Int>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("clicks") @ExcludeMissing clicks: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("clickthrough_rate")
                @ExcludeMissing
                clickthroughRate: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("engagement_rate")
                @ExcludeMissing
                engagementRate: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("engagements")
                @ExcludeMissing
                engagements: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("followers_gained_from_this_post")
                @ExcludeMissing
                followersGainedFromThisPost: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("impressions")
                @ExcludeMissing
                impressions: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("members_reached")
                @ExcludeMissing
                membersReached: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("page_viewers_from_this_post")
                @ExcludeMissing
                pageViewersFromThisPost: JsonField<Int> = JsonMissing.of(),
            ) : this(
                clicks,
                clickthroughRate,
                engagementRate,
                engagements,
                followersGainedFromThisPost,
                impressions,
                membersReached,
                pageViewersFromThisPost,
                mutableMapOf(),
            )

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun clicks(): Optional<Int> = clicks.getOptional("clicks")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun clickthroughRate(): Optional<Double> =
                clickthroughRate.getOptional("clickthrough_rate")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun engagementRate(): Optional<Double> = engagementRate.getOptional("engagement_rate")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun engagements(): Optional<Int> = engagements.getOptional("engagements")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun followersGainedFromThisPost(): Optional<Int> =
                followersGainedFromThisPost.getOptional("followers_gained_from_this_post")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun impressions(): Optional<Int> = impressions.getOptional("impressions")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun membersReached(): Optional<Int> = membersReached.getOptional("members_reached")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun pageViewersFromThisPost(): Optional<Int> =
                pageViewersFromThisPost.getOptional("page_viewers_from_this_post")

            /**
             * Returns the raw JSON value of [clicks].
             *
             * Unlike [clicks], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("clicks") @ExcludeMissing fun _clicks(): JsonField<Int> = clicks

            /**
             * Returns the raw JSON value of [clickthroughRate].
             *
             * Unlike [clickthroughRate], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("clickthrough_rate")
            @ExcludeMissing
            fun _clickthroughRate(): JsonField<Double> = clickthroughRate

            /**
             * Returns the raw JSON value of [engagementRate].
             *
             * Unlike [engagementRate], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("engagement_rate")
            @ExcludeMissing
            fun _engagementRate(): JsonField<Double> = engagementRate

            /**
             * Returns the raw JSON value of [engagements].
             *
             * Unlike [engagements], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("engagements")
            @ExcludeMissing
            fun _engagements(): JsonField<Int> = engagements

            /**
             * Returns the raw JSON value of [followersGainedFromThisPost].
             *
             * Unlike [followersGainedFromThisPost], this method doesn't throw if the JSON field has
             * an unexpected type.
             */
            @JsonProperty("followers_gained_from_this_post")
            @ExcludeMissing
            fun _followersGainedFromThisPost(): JsonField<Int> = followersGainedFromThisPost

            /**
             * Returns the raw JSON value of [impressions].
             *
             * Unlike [impressions], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("impressions")
            @ExcludeMissing
            fun _impressions(): JsonField<Int> = impressions

            /**
             * Returns the raw JSON value of [membersReached].
             *
             * Unlike [membersReached], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("members_reached")
            @ExcludeMissing
            fun _membersReached(): JsonField<Int> = membersReached

            /**
             * Returns the raw JSON value of [pageViewersFromThisPost].
             *
             * Unlike [pageViewersFromThisPost], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("page_viewers_from_this_post")
            @ExcludeMissing
            fun _pageViewersFromThisPost(): JsonField<Int> = pageViewersFromThisPost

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

                /** Returns a mutable builder for constructing an instance of [Analytics]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Analytics]. */
            class Builder internal constructor() {

                private var clicks: JsonField<Int> = JsonMissing.of()
                private var clickthroughRate: JsonField<Double> = JsonMissing.of()
                private var engagementRate: JsonField<Double> = JsonMissing.of()
                private var engagements: JsonField<Int> = JsonMissing.of()
                private var followersGainedFromThisPost: JsonField<Int> = JsonMissing.of()
                private var impressions: JsonField<Int> = JsonMissing.of()
                private var membersReached: JsonField<Int> = JsonMissing.of()
                private var pageViewersFromThisPost: JsonField<Int> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(analytics: Analytics) = apply {
                    clicks = analytics.clicks
                    clickthroughRate = analytics.clickthroughRate
                    engagementRate = analytics.engagementRate
                    engagements = analytics.engagements
                    followersGainedFromThisPost = analytics.followersGainedFromThisPost
                    impressions = analytics.impressions
                    membersReached = analytics.membersReached
                    pageViewersFromThisPost = analytics.pageViewersFromThisPost
                    additionalProperties = analytics.additionalProperties.toMutableMap()
                }

                fun clicks(clicks: Int) = clicks(JsonField.of(clicks))

                /**
                 * Sets [Builder.clicks] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.clicks] with a well-typed [Int] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun clicks(clicks: JsonField<Int>) = apply { this.clicks = clicks }

                fun clickthroughRate(clickthroughRate: Double) =
                    clickthroughRate(JsonField.of(clickthroughRate))

                /**
                 * Sets [Builder.clickthroughRate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.clickthroughRate] with a well-typed [Double]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun clickthroughRate(clickthroughRate: JsonField<Double>) = apply {
                    this.clickthroughRate = clickthroughRate
                }

                fun engagementRate(engagementRate: Double) =
                    engagementRate(JsonField.of(engagementRate))

                /**
                 * Sets [Builder.engagementRate] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.engagementRate] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun engagementRate(engagementRate: JsonField<Double>) = apply {
                    this.engagementRate = engagementRate
                }

                fun engagements(engagements: Int) = engagements(JsonField.of(engagements))

                /**
                 * Sets [Builder.engagements] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.engagements] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun engagements(engagements: JsonField<Int>) = apply {
                    this.engagements = engagements
                }

                fun followersGainedFromThisPost(followersGainedFromThisPost: Int) =
                    followersGainedFromThisPost(JsonField.of(followersGainedFromThisPost))

                /**
                 * Sets [Builder.followersGainedFromThisPost] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.followersGainedFromThisPost] with a well-typed
                 * [Int] value instead. This method is primarily for setting the field to an
                 * undocumented or not yet supported value.
                 */
                fun followersGainedFromThisPost(followersGainedFromThisPost: JsonField<Int>) =
                    apply {
                        this.followersGainedFromThisPost = followersGainedFromThisPost
                    }

                fun impressions(impressions: Int) = impressions(JsonField.of(impressions))

                /**
                 * Sets [Builder.impressions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.impressions] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun impressions(impressions: JsonField<Int>) = apply {
                    this.impressions = impressions
                }

                fun membersReached(membersReached: Int) =
                    membersReached(JsonField.of(membersReached))

                /**
                 * Sets [Builder.membersReached] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.membersReached] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun membersReached(membersReached: JsonField<Int>) = apply {
                    this.membersReached = membersReached
                }

                fun pageViewersFromThisPost(pageViewersFromThisPost: Int) =
                    pageViewersFromThisPost(JsonField.of(pageViewersFromThisPost))

                /**
                 * Sets [Builder.pageViewersFromThisPost] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pageViewersFromThisPost] with a well-typed [Int]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun pageViewersFromThisPost(pageViewersFromThisPost: JsonField<Int>) = apply {
                    this.pageViewersFromThisPost = pageViewersFromThisPost
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Analytics].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Analytics =
                    Analytics(
                        clicks,
                        clickthroughRate,
                        engagementRate,
                        engagements,
                        followersGainedFromThisPost,
                        impressions,
                        membersReached,
                        pageViewersFromThisPost,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Analytics = apply {
                if (validated) {
                    return@apply
                }

                clicks()
                clickthroughRate()
                engagementRate()
                engagements()
                followersGainedFromThisPost()
                impressions()
                membersReached()
                pageViewersFromThisPost()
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
                (if (clicks.asKnown().isPresent) 1 else 0) +
                    (if (clickthroughRate.asKnown().isPresent) 1 else 0) +
                    (if (engagementRate.asKnown().isPresent) 1 else 0) +
                    (if (engagements.asKnown().isPresent) 1 else 0) +
                    (if (followersGainedFromThisPost.asKnown().isPresent) 1 else 0) +
                    (if (impressions.asKnown().isPresent) 1 else 0) +
                    (if (membersReached.asKnown().isPresent) 1 else 0) +
                    (if (pageViewersFromThisPost.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Analytics &&
                    clicks == other.clicks &&
                    clickthroughRate == other.clickthroughRate &&
                    engagementRate == other.engagementRate &&
                    engagements == other.engagements &&
                    followersGainedFromThisPost == other.followersGainedFromThisPost &&
                    impressions == other.impressions &&
                    membersReached == other.membersReached &&
                    pageViewersFromThisPost == other.pageViewersFromThisPost &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    clicks,
                    clickthroughRate,
                    engagementRate,
                    engagements,
                    followersGainedFromThisPost,
                    impressions,
                    membersReached,
                    pageViewersFromThisPost,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Analytics{clicks=$clicks, clickthroughRate=$clickthroughRate, engagementRate=$engagementRate, engagements=$engagements, followersGainedFromThisPost=$followersGainedFromThisPost, impressions=$impressions, membersReached=$membersReached, pageViewersFromThisPost=$pageViewersFromThisPost, additionalProperties=$additionalProperties}"
        }

        class Attachment
        @JsonCreator
        private constructor(
            @com.fasterxml.jackson.annotation.JsonValue
            private val additionalProperties: Map<String, JsonValue>
        ) {

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> = additionalProperties

            fun toBuilder() = Builder().from(this)

            companion object {

                /** Returns a mutable builder for constructing an instance of [Attachment]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Attachment]. */
            class Builder internal constructor() {

                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(attachment: Attachment) = apply {
                    additionalProperties = attachment.additionalProperties.toMutableMap()
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Attachment].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Attachment = Attachment(additionalProperties.toImmutable())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Attachment = apply {
                if (validated) {
                    return@apply
                }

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
                additionalProperties.count { (_, value) -> !value.isNull() && !value.isMissing() }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Attachment && additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() = "Attachment{additionalProperties=$additionalProperties}"
        }

        class Group
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val name: JsonField<String>,
            private val private_: JsonField<Boolean>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("private")
                @ExcludeMissing
                private_: JsonField<Boolean> = JsonMissing.of(),
            ) : this(id, name, private_, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun id(): Optional<String> = id.getOptional("id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun name(): Optional<String> = name.getOptional("name")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun private_(): Optional<Boolean> = private_.getOptional("private")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [private_].
             *
             * Unlike [private_], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("private") @ExcludeMissing fun _private_(): JsonField<Boolean> = private_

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

                /** Returns a mutable builder for constructing an instance of [Group]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Group]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var name: JsonField<String> = JsonMissing.of()
                private var private_: JsonField<Boolean> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(group: Group) = apply {
                    id = group.id
                    name = group.name
                    private_ = group.private_
                    additionalProperties = group.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun name(name: String) = name(JsonField.of(name))

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                fun private_(private_: Boolean) = private_(JsonField.of(private_))

                /**
                 * Sets [Builder.private_] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.private_] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun private_(private_: JsonField<Boolean>) = apply { this.private_ = private_ }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Group].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Group = Group(id, name, private_, additionalProperties.toMutableMap())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Group = apply {
                if (validated) {
                    return@apply
                }

                id()
                name()
                private_()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (name.asKnown().isPresent) 1 else 0) +
                    (if (private_.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Group &&
                    id == other.id &&
                    name == other.name &&
                    private_ == other.private_ &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(id, name, private_, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Group{id=$id, name=$name, private_=$private_, additionalProperties=$additionalProperties}"
        }

        class Mention
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val length: JsonField<Int>,
            private val start: JsonField<Int>,
            private val url: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("length") @ExcludeMissing length: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("start") @ExcludeMissing start: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
            ) : this(length, start, url, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun length(): Optional<Int> = length.getOptional("length")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun start(): Optional<Int> = start.getOptional("start")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun url(): Optional<String> = url.getOptional("url")

            /**
             * Returns the raw JSON value of [length].
             *
             * Unlike [length], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("length") @ExcludeMissing fun _length(): JsonField<Int> = length

            /**
             * Returns the raw JSON value of [start].
             *
             * Unlike [start], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("start") @ExcludeMissing fun _start(): JsonField<Int> = start

            /**
             * Returns the raw JSON value of [url].
             *
             * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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

                /** Returns a mutable builder for constructing an instance of [Mention]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Mention]. */
            class Builder internal constructor() {

                private var length: JsonField<Int> = JsonMissing.of()
                private var start: JsonField<Int> = JsonMissing.of()
                private var url: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(mention: Mention) = apply {
                    length = mention.length
                    start = mention.start
                    url = mention.url
                    additionalProperties = mention.additionalProperties.toMutableMap()
                }

                fun length(length: Int) = length(JsonField.of(length))

                /**
                 * Sets [Builder.length] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.length] with a well-typed [Int] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun length(length: JsonField<Int>) = apply { this.length = length }

                fun start(start: Int) = start(JsonField.of(start))

                /**
                 * Sets [Builder.start] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.start] with a well-typed [Int] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun start(start: JsonField<Int>) = apply { this.start = start }

                fun url(url: String) = url(JsonField.of(url))

                /**
                 * Sets [Builder.url] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.url] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun url(url: JsonField<String>) = apply { this.url = url }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Mention].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Mention =
                    Mention(length, start, url, additionalProperties.toMutableMap())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Mention = apply {
                if (validated) {
                    return@apply
                }

                length()
                start()
                url()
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
                (if (length.asKnown().isPresent) 1 else 0) +
                    (if (start.asKnown().isPresent) 1 else 0) +
                    (if (url.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Mention &&
                    length == other.length &&
                    start == other.start &&
                    url == other.url &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(length, start, url, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Mention{length=$length, start=$start, url=$url, additionalProperties=$additionalProperties}"
        }

        class Poll
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val isOpen: JsonField<Boolean>,
            private val options: JsonField<List<Option>>,
            private val question: JsonField<String>,
            private val totalVotesCount: JsonField<Int>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("is_open")
                @ExcludeMissing
                isOpen: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("options")
                @ExcludeMissing
                options: JsonField<List<Option>> = JsonMissing.of(),
                @JsonProperty("question")
                @ExcludeMissing
                question: JsonField<String> = JsonMissing.of(),
                @JsonProperty("total_votes_count")
                @ExcludeMissing
                totalVotesCount: JsonField<Int> = JsonMissing.of(),
            ) : this(id, isOpen, options, question, totalVotesCount, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun id(): Optional<String> = id.getOptional("id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun isOpen(): Optional<Boolean> = isOpen.getOptional("is_open")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun options(): Optional<List<Option>> = options.getOptional("options")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun question(): Optional<String> = question.getOptional("question")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun totalVotesCount(): Optional<Int> = totalVotesCount.getOptional("total_votes_count")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [isOpen].
             *
             * Unlike [isOpen], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("is_open") @ExcludeMissing fun _isOpen(): JsonField<Boolean> = isOpen

            /**
             * Returns the raw JSON value of [options].
             *
             * Unlike [options], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("options")
            @ExcludeMissing
            fun _options(): JsonField<List<Option>> = options

            /**
             * Returns the raw JSON value of [question].
             *
             * Unlike [question], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("question") @ExcludeMissing fun _question(): JsonField<String> = question

            /**
             * Returns the raw JSON value of [totalVotesCount].
             *
             * Unlike [totalVotesCount], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("total_votes_count")
            @ExcludeMissing
            fun _totalVotesCount(): JsonField<Int> = totalVotesCount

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

                /** Returns a mutable builder for constructing an instance of [Poll]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Poll]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var isOpen: JsonField<Boolean> = JsonMissing.of()
                private var options: JsonField<MutableList<Option>>? = null
                private var question: JsonField<String> = JsonMissing.of()
                private var totalVotesCount: JsonField<Int> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(poll: Poll) = apply {
                    id = poll.id
                    isOpen = poll.isOpen
                    options = poll.options.map { it.toMutableList() }
                    question = poll.question
                    totalVotesCount = poll.totalVotesCount
                    additionalProperties = poll.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun isOpen(isOpen: Boolean) = isOpen(JsonField.of(isOpen))

                /**
                 * Sets [Builder.isOpen] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isOpen] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isOpen(isOpen: JsonField<Boolean>) = apply { this.isOpen = isOpen }

                fun options(options: List<Option>) = options(JsonField.of(options))

                /**
                 * Sets [Builder.options] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.options] with a well-typed `List<Option>` value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun options(options: JsonField<List<Option>>) = apply {
                    this.options = options.map { it.toMutableList() }
                }

                /**
                 * Adds a single [Option] to [options].
                 *
                 * @throws IllegalStateException if the field was previously set to a non-list.
                 */
                fun addOption(option: Option) = apply {
                    options =
                        (options ?: JsonField.of(mutableListOf())).also {
                            checkKnown("options", it).add(option)
                        }
                }

                fun question(question: String) = question(JsonField.of(question))

                /**
                 * Sets [Builder.question] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.question] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun question(question: JsonField<String>) = apply { this.question = question }

                fun totalVotesCount(totalVotesCount: Int) =
                    totalVotesCount(JsonField.of(totalVotesCount))

                /**
                 * Sets [Builder.totalVotesCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.totalVotesCount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun totalVotesCount(totalVotesCount: JsonField<Int>) = apply {
                    this.totalVotesCount = totalVotesCount
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [Poll].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Poll =
                    Poll(
                        id,
                        isOpen,
                        (options ?: JsonMissing.of()).map { it.toImmutable() },
                        question,
                        totalVotesCount,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): Poll = apply {
                if (validated) {
                    return@apply
                }

                id()
                isOpen()
                options().ifPresent { it.forEach { it.validate() } }
                question()
                totalVotesCount()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (isOpen.asKnown().isPresent) 1 else 0) +
                    (options.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (if (question.asKnown().isPresent) 1 else 0) +
                    (if (totalVotesCount.asKnown().isPresent) 1 else 0)

            class Option
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val id: JsonField<String>,
                private val text: JsonField<String>,
                private val votesCount: JsonField<Int>,
                private val win: JsonField<Boolean>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("text")
                    @ExcludeMissing
                    text: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("votes_count")
                    @ExcludeMissing
                    votesCount: JsonField<Int> = JsonMissing.of(),
                    @JsonProperty("win") @ExcludeMissing win: JsonField<Boolean> = JsonMissing.of(),
                ) : this(id, text, votesCount, win, mutableMapOf())

                /**
                 * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected
                 *   type (e.g. if the server responded with an unexpected value).
                 */
                fun id(): Optional<String> = id.getOptional("id")

                /**
                 * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected
                 *   type (e.g. if the server responded with an unexpected value).
                 */
                fun text(): Optional<String> = text.getOptional("text")

                /**
                 * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected
                 *   type (e.g. if the server responded with an unexpected value).
                 */
                fun votesCount(): Optional<Int> = votesCount.getOptional("votes_count")

                /**
                 * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected
                 *   type (e.g. if the server responded with an unexpected value).
                 */
                fun win(): Optional<Boolean> = win.getOptional("win")

                /**
                 * Returns the raw JSON value of [id].
                 *
                 * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

                /**
                 * Returns the raw JSON value of [text].
                 *
                 * Unlike [text], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<String> = text

                /**
                 * Returns the raw JSON value of [votesCount].
                 *
                 * Unlike [votesCount], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("votes_count")
                @ExcludeMissing
                fun _votesCount(): JsonField<Int> = votesCount

                /**
                 * Returns the raw JSON value of [win].
                 *
                 * Unlike [win], this method doesn't throw if the JSON field has an unexpected type.
                 */
                @JsonProperty("win") @ExcludeMissing fun _win(): JsonField<Boolean> = win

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

                    /** Returns a mutable builder for constructing an instance of [Option]. */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [Option]. */
                class Builder internal constructor() {

                    private var id: JsonField<String> = JsonMissing.of()
                    private var text: JsonField<String> = JsonMissing.of()
                    private var votesCount: JsonField<Int> = JsonMissing.of()
                    private var win: JsonField<Boolean> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(option: Option) = apply {
                        id = option.id
                        text = option.text
                        votesCount = option.votesCount
                        win = option.win
                        additionalProperties = option.additionalProperties.toMutableMap()
                    }

                    fun id(id: String) = id(JsonField.of(id))

                    /**
                     * Sets [Builder.id] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.id] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun id(id: JsonField<String>) = apply { this.id = id }

                    fun text(text: String) = text(JsonField.of(text))

                    /**
                     * Sets [Builder.text] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.text] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun text(text: JsonField<String>) = apply { this.text = text }

                    fun votesCount(votesCount: Int) = votesCount(JsonField.of(votesCount))

                    /**
                     * Sets [Builder.votesCount] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.votesCount] with a well-typed [Int] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun votesCount(votesCount: JsonField<Int>) = apply {
                        this.votesCount = votesCount
                    }

                    fun win(win: Boolean) = win(JsonField.of(win))

                    /**
                     * Sets [Builder.win] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.win] with a well-typed [Boolean] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun win(win: JsonField<Boolean>) = apply { this.win = win }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [Option].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     */
                    fun build(): Option =
                        Option(id, text, votesCount, win, additionalProperties.toMutableMap())
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws SalesrobotDocsInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
                 */
                fun validate(): Option = apply {
                    if (validated) {
                        return@apply
                    }

                    id()
                    text()
                    votesCount()
                    win()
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
                    (if (id.asKnown().isPresent) 1 else 0) +
                        (if (text.asKnown().isPresent) 1 else 0) +
                        (if (votesCount.asKnown().isPresent) 1 else 0) +
                        (if (win.asKnown().isPresent) 1 else 0)

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Option &&
                        id == other.id &&
                        text == other.text &&
                        votesCount == other.votesCount &&
                        win == other.win &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(id, text, votesCount, win, additionalProperties)
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "Option{id=$id, text=$text, votesCount=$votesCount, win=$win, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Poll &&
                    id == other.id &&
                    isOpen == other.isOpen &&
                    options == other.options &&
                    question == other.question &&
                    totalVotesCount == other.totalVotesCount &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(id, isOpen, options, question, totalVotesCount, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Poll{id=$id, isOpen=$isOpen, options=$options, question=$question, totalVotesCount=$totalVotesCount, additionalProperties=$additionalProperties}"
        }

        class RepostedBy
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val headline: JsonField<String>,
            private val isCompany: JsonField<Boolean>,
            private val name: JsonField<String>,
            private val profilePictureUrl: JsonField<String>,
            private val publicIdentifier: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("headline")
                @ExcludeMissing
                headline: JsonField<String> = JsonMissing.of(),
                @JsonProperty("is_company")
                @ExcludeMissing
                isCompany: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("profile_picture_url")
                @ExcludeMissing
                profilePictureUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("public_identifier")
                @ExcludeMissing
                publicIdentifier: JsonField<String> = JsonMissing.of(),
            ) : this(
                id,
                headline,
                isCompany,
                name,
                profilePictureUrl,
                publicIdentifier,
                mutableMapOf(),
            )

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun id(): Optional<String> = id.getOptional("id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun headline(): Optional<String> = headline.getOptional("headline")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun isCompany(): Optional<Boolean> = isCompany.getOptional("is_company")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun name(): Optional<String> = name.getOptional("name")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun profilePictureUrl(): Optional<String> =
                profilePictureUrl.getOptional("profile_picture_url")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun publicIdentifier(): Optional<String> =
                publicIdentifier.getOptional("public_identifier")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [headline].
             *
             * Unlike [headline], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("headline") @ExcludeMissing fun _headline(): JsonField<String> = headline

            /**
             * Returns the raw JSON value of [isCompany].
             *
             * Unlike [isCompany], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("is_company")
            @ExcludeMissing
            fun _isCompany(): JsonField<Boolean> = isCompany

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [profilePictureUrl].
             *
             * Unlike [profilePictureUrl], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("profile_picture_url")
            @ExcludeMissing
            fun _profilePictureUrl(): JsonField<String> = profilePictureUrl

            /**
             * Returns the raw JSON value of [publicIdentifier].
             *
             * Unlike [publicIdentifier], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("public_identifier")
            @ExcludeMissing
            fun _publicIdentifier(): JsonField<String> = publicIdentifier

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

                /** Returns a mutable builder for constructing an instance of [RepostedBy]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [RepostedBy]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var headline: JsonField<String> = JsonMissing.of()
                private var isCompany: JsonField<Boolean> = JsonMissing.of()
                private var name: JsonField<String> = JsonMissing.of()
                private var profilePictureUrl: JsonField<String> = JsonMissing.of()
                private var publicIdentifier: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(repostedBy: RepostedBy) = apply {
                    id = repostedBy.id
                    headline = repostedBy.headline
                    isCompany = repostedBy.isCompany
                    name = repostedBy.name
                    profilePictureUrl = repostedBy.profilePictureUrl
                    publicIdentifier = repostedBy.publicIdentifier
                    additionalProperties = repostedBy.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun headline(headline: String) = headline(JsonField.of(headline))

                /**
                 * Sets [Builder.headline] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.headline] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun headline(headline: JsonField<String>) = apply { this.headline = headline }

                fun isCompany(isCompany: Boolean) = isCompany(JsonField.of(isCompany))

                /**
                 * Sets [Builder.isCompany] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isCompany] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isCompany(isCompany: JsonField<Boolean>) = apply { this.isCompany = isCompany }

                fun name(name: String) = name(JsonField.of(name))

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                fun profilePictureUrl(profilePictureUrl: String) =
                    profilePictureUrl(JsonField.of(profilePictureUrl))

                /**
                 * Sets [Builder.profilePictureUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.profilePictureUrl] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun profilePictureUrl(profilePictureUrl: JsonField<String>) = apply {
                    this.profilePictureUrl = profilePictureUrl
                }

                fun publicIdentifier(publicIdentifier: String) =
                    publicIdentifier(JsonField.of(publicIdentifier))

                /**
                 * Sets [Builder.publicIdentifier] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.publicIdentifier] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun publicIdentifier(publicIdentifier: JsonField<String>) = apply {
                    this.publicIdentifier = publicIdentifier
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [RepostedBy].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): RepostedBy =
                    RepostedBy(
                        id,
                        headline,
                        isCompany,
                        name,
                        profilePictureUrl,
                        publicIdentifier,
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): RepostedBy = apply {
                if (validated) {
                    return@apply
                }

                id()
                headline()
                isCompany()
                name()
                profilePictureUrl()
                publicIdentifier()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (headline.asKnown().isPresent) 1 else 0) +
                    (if (isCompany.asKnown().isPresent) 1 else 0) +
                    (if (name.asKnown().isPresent) 1 else 0) +
                    (if (profilePictureUrl.asKnown().isPresent) 1 else 0) +
                    (if (publicIdentifier.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is RepostedBy &&
                    id == other.id &&
                    headline == other.headline &&
                    isCompany == other.isCompany &&
                    name == other.name &&
                    profilePictureUrl == other.profilePictureUrl &&
                    publicIdentifier == other.publicIdentifier &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    headline,
                    isCompany,
                    name,
                    profilePictureUrl,
                    publicIdentifier,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "RepostedBy{id=$id, headline=$headline, isCompany=$isCompany, name=$name, profilePictureUrl=$profilePictureUrl, publicIdentifier=$publicIdentifier, additionalProperties=$additionalProperties}"
        }

        class WrittenBy
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val name: JsonField<String>,
            private val publicIdentifier: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
                @JsonProperty("public_identifier")
                @ExcludeMissing
                publicIdentifier: JsonField<String> = JsonMissing.of(),
            ) : this(id, name, publicIdentifier, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun id(): Optional<String> = id.getOptional("id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun name(): Optional<String> = name.getOptional("name")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun publicIdentifier(): Optional<String> =
                publicIdentifier.getOptional("public_identifier")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [name].
             *
             * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

            /**
             * Returns the raw JSON value of [publicIdentifier].
             *
             * Unlike [publicIdentifier], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("public_identifier")
            @ExcludeMissing
            fun _publicIdentifier(): JsonField<String> = publicIdentifier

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

                /** Returns a mutable builder for constructing an instance of [WrittenBy]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [WrittenBy]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var name: JsonField<String> = JsonMissing.of()
                private var publicIdentifier: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(writtenBy: WrittenBy) = apply {
                    id = writtenBy.id
                    name = writtenBy.name
                    publicIdentifier = writtenBy.publicIdentifier
                    additionalProperties = writtenBy.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun name(name: String) = name(JsonField.of(name))

                /**
                 * Sets [Builder.name] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.name] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun name(name: JsonField<String>) = apply { this.name = name }

                fun publicIdentifier(publicIdentifier: String) =
                    publicIdentifier(JsonField.of(publicIdentifier))

                /**
                 * Sets [Builder.publicIdentifier] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.publicIdentifier] with a well-typed [String]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun publicIdentifier(publicIdentifier: JsonField<String>) = apply {
                    this.publicIdentifier = publicIdentifier
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [WrittenBy].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): WrittenBy =
                    WrittenBy(id, name, publicIdentifier, additionalProperties.toMutableMap())
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): WrittenBy = apply {
                if (validated) {
                    return@apply
                }

                id()
                name()
                publicIdentifier()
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
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (name.asKnown().isPresent) 1 else 0) +
                    (if (publicIdentifier.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is WrittenBy &&
                    id == other.id &&
                    name == other.name &&
                    publicIdentifier == other.publicIdentifier &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(id, name, publicIdentifier, additionalProperties)
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "WrittenBy{id=$id, name=$name, publicIdentifier=$publicIdentifier, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                id == other.id &&
                analytics == other.analytics &&
                attachments == other.attachments &&
                author == other.author &&
                commentCounter == other.commentCounter &&
                date == other.date &&
                group == other.group &&
                impressionsCounter == other.impressionsCounter &&
                isRepost == other.isRepost &&
                mentions == other.mentions &&
                object_ == other.object_ &&
                parsedDatetime == other.parsedDatetime &&
                permissions == other.permissions &&
                poll == other.poll &&
                provider == other.provider &&
                reactionCounter == other.reactionCounter &&
                repostContent == other.repostContent &&
                repostCounter == other.repostCounter &&
                repostId == other.repostId &&
                repostedBy == other.repostedBy &&
                shareUrl == other.shareUrl &&
                socialId == other.socialId &&
                text == other.text &&
                title == other.title &&
                userReacted == other.userReacted &&
                writtenBy == other.writtenBy &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                analytics,
                attachments,
                author,
                commentCounter,
                date,
                group,
                impressionsCounter,
                isRepost,
                mentions,
                object_,
                parsedDatetime,
                permissions,
                poll,
                provider,
                reactionCounter,
                repostContent,
                repostCounter,
                repostId,
                repostedBy,
                shareUrl,
                socialId,
                text,
                title,
                userReacted,
                writtenBy,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{id=$id, analytics=$analytics, attachments=$attachments, author=$author, commentCounter=$commentCounter, date=$date, group=$group, impressionsCounter=$impressionsCounter, isRepost=$isRepost, mentions=$mentions, object_=$object_, parsedDatetime=$parsedDatetime, permissions=$permissions, poll=$poll, provider=$provider, reactionCounter=$reactionCounter, repostContent=$repostContent, repostCounter=$repostCounter, repostId=$repostId, repostedBy=$repostedBy, shareUrl=$shareUrl, socialId=$socialId, text=$text, title=$title, userReacted=$userReacted, writtenBy=$writtenBy, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinRetrievePostResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "LinkedinRetrievePostResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
