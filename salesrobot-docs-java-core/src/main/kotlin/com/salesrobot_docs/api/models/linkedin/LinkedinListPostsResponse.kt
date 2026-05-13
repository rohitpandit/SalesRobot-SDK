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

class LinkedinListPostsResponse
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
         * Returns a mutable builder for constructing an instance of [LinkedinListPostsResponse].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinListPostsResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data> = JsonMissing.of()
        private var message: JsonField<String> = JsonMissing.of()
        private var success: JsonField<Boolean> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(linkedinListPostsResponse: LinkedinListPostsResponse) = apply {
            data = linkedinListPostsResponse.data
            message = linkedinListPostsResponse.message
            success = linkedinListPostsResponse.success
            additionalProperties = linkedinListPostsResponse.additionalProperties.toMutableMap()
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
         * Returns an immutable instance of [LinkedinListPostsResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): LinkedinListPostsResponse =
            LinkedinListPostsResponse(data, message, success, additionalProperties.toMutableMap())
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
    fun validate(): LinkedinListPostsResponse = apply {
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
        private val cursor: JsonField<String>,
        private val items: JsonField<List<Item>>,
        private val object_: JsonField<String>,
        private val paging: JsonField<Paging>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("cursor") @ExcludeMissing cursor: JsonField<String> = JsonMissing.of(),
            @JsonProperty("items") @ExcludeMissing items: JsonField<List<Item>> = JsonMissing.of(),
            @JsonProperty("object") @ExcludeMissing object_: JsonField<String> = JsonMissing.of(),
            @JsonProperty("paging") @ExcludeMissing paging: JsonField<Paging> = JsonMissing.of(),
        ) : this(cursor, items, object_, paging, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun cursor(): Optional<String> = cursor.getOptional("cursor")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun items(): Optional<List<Item>> = items.getOptional("items")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun object_(): Optional<String> = object_.getOptional("object")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun paging(): Optional<Paging> = paging.getOptional("paging")

        /**
         * Returns the raw JSON value of [cursor].
         *
         * Unlike [cursor], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cursor") @ExcludeMissing fun _cursor(): JsonField<String> = cursor

        /**
         * Returns the raw JSON value of [items].
         *
         * Unlike [items], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("items") @ExcludeMissing fun _items(): JsonField<List<Item>> = items

        /**
         * Returns the raw JSON value of [object_].
         *
         * Unlike [object_], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<String> = object_

        /**
         * Returns the raw JSON value of [paging].
         *
         * Unlike [paging], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("paging") @ExcludeMissing fun _paging(): JsonField<Paging> = paging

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

            private var cursor: JsonField<String> = JsonMissing.of()
            private var items: JsonField<MutableList<Item>>? = null
            private var object_: JsonField<String> = JsonMissing.of()
            private var paging: JsonField<Paging> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                cursor = data.cursor
                items = data.items.map { it.toMutableList() }
                object_ = data.object_
                paging = data.paging
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun cursor(cursor: String) = cursor(JsonField.of(cursor))

            /**
             * Sets [Builder.cursor] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cursor] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cursor(cursor: JsonField<String>) = apply { this.cursor = cursor }

            fun items(items: List<Item>) = items(JsonField.of(items))

            /**
             * Sets [Builder.items] to an arbitrary JSON value.
             *
             * You should usually call [Builder.items] with a well-typed `List<Item>` value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun items(items: JsonField<List<Item>>) = apply {
                this.items = items.map { it.toMutableList() }
            }

            /**
             * Adds a single [Item] to [items].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addItem(item: Item) = apply {
                items =
                    (items ?: JsonField.of(mutableListOf())).also {
                        checkKnown("items", it).add(item)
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

            fun paging(paging: Paging) = paging(JsonField.of(paging))

            /**
             * Sets [Builder.paging] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paging] with a well-typed [Paging] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun paging(paging: JsonField<Paging>) = apply { this.paging = paging }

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
                    cursor,
                    (items ?: JsonMissing.of()).map { it.toImmutable() },
                    object_,
                    paging,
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

            cursor()
            items().ifPresent { it.forEach { it.validate() } }
            object_()
            paging().ifPresent { it.validate() }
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
            (if (cursor.asKnown().isPresent) 1 else 0) +
                (items.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (object_.asKnown().isPresent) 1 else 0) +
                (paging.asKnown().getOrNull()?.validity() ?: 0)

        class Item
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val attachments: JsonField<List<Attachment>>,
            private val author: JsonField<Author>,
            private val commentCounter: JsonField<Int>,
            private val date: JsonField<String>,
            private val impressionsCounter: JsonField<Int>,
            private val isRepost: JsonField<Boolean>,
            private val object_: JsonField<String>,
            private val parsedDatetime: JsonField<String>,
            private val permissions: JsonField<Permissions>,
            private val provider: JsonField<String>,
            private val reactionCounter: JsonField<Int>,
            private val repostContent: JsonField<RepostContent>,
            private val repostCounter: JsonField<Int>,
            private val repostId: JsonField<String>,
            private val shareUrl: JsonField<String>,
            private val socialId: JsonField<String>,
            private val text: JsonField<String>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("attachments")
                @ExcludeMissing
                attachments: JsonField<List<Attachment>> = JsonMissing.of(),
                @JsonProperty("author")
                @ExcludeMissing
                author: JsonField<Author> = JsonMissing.of(),
                @JsonProperty("comment_counter")
                @ExcludeMissing
                commentCounter: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("date") @ExcludeMissing date: JsonField<String> = JsonMissing.of(),
                @JsonProperty("impressions_counter")
                @ExcludeMissing
                impressionsCounter: JsonField<Int> = JsonMissing.of(),
                @JsonProperty("is_repost")
                @ExcludeMissing
                isRepost: JsonField<Boolean> = JsonMissing.of(),
                @JsonProperty("object")
                @ExcludeMissing
                object_: JsonField<String> = JsonMissing.of(),
                @JsonProperty("parsed_datetime")
                @ExcludeMissing
                parsedDatetime: JsonField<String> = JsonMissing.of(),
                @JsonProperty("permissions")
                @ExcludeMissing
                permissions: JsonField<Permissions> = JsonMissing.of(),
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
                @JsonProperty("share_url")
                @ExcludeMissing
                shareUrl: JsonField<String> = JsonMissing.of(),
                @JsonProperty("social_id")
                @ExcludeMissing
                socialId: JsonField<String> = JsonMissing.of(),
                @JsonProperty("text") @ExcludeMissing text: JsonField<String> = JsonMissing.of(),
            ) : this(
                id,
                attachments,
                author,
                commentCounter,
                date,
                impressionsCounter,
                isRepost,
                object_,
                parsedDatetime,
                permissions,
                provider,
                reactionCounter,
                repostContent,
                repostCounter,
                repostId,
                shareUrl,
                socialId,
                text,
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
            fun attachments(): Optional<List<Attachment>> = attachments.getOptional("attachments")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun author(): Optional<Author> = author.getOptional("author")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun commentCounter(): Optional<Int> = commentCounter.getOptional("comment_counter")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun date(): Optional<String> = date.getOptional("date")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun impressionsCounter(): Optional<Int> =
                impressionsCounter.getOptional("impressions_counter")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun isRepost(): Optional<Boolean> = isRepost.getOptional("is_repost")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun object_(): Optional<String> = object_.getOptional("object")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun parsedDatetime(): Optional<String> = parsedDatetime.getOptional("parsed_datetime")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun permissions(): Optional<Permissions> = permissions.getOptional("permissions")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun provider(): Optional<String> = provider.getOptional("provider")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun reactionCounter(): Optional<Int> = reactionCounter.getOptional("reaction_counter")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun repostContent(): Optional<RepostContent> =
                repostContent.getOptional("repost_content")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun repostCounter(): Optional<Int> = repostCounter.getOptional("repost_counter")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun repostId(): Optional<String> = repostId.getOptional("repost_id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun shareUrl(): Optional<String> = shareUrl.getOptional("share_url")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun socialId(): Optional<String> = socialId.getOptional("social_id")

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun text(): Optional<String> = text.getOptional("text")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [attachments].
             *
             * Unlike [attachments], this method doesn't throw if the JSON field has an unexpected
             * type.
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
             * Unlike [commentCounter], this method doesn't throw if the JSON field has an
             * unexpected type.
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
             * Unlike [isRepost], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("is_repost")
            @ExcludeMissing
            fun _isRepost(): JsonField<Boolean> = isRepost

            /**
             * Returns the raw JSON value of [object_].
             *
             * Unlike [object_], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("object") @ExcludeMissing fun _object_(): JsonField<String> = object_

            /**
             * Returns the raw JSON value of [parsedDatetime].
             *
             * Unlike [parsedDatetime], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("parsed_datetime")
            @ExcludeMissing
            fun _parsedDatetime(): JsonField<String> = parsedDatetime

            /**
             * Returns the raw JSON value of [permissions].
             *
             * Unlike [permissions], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("permissions")
            @ExcludeMissing
            fun _permissions(): JsonField<Permissions> = permissions

            /**
             * Returns the raw JSON value of [provider].
             *
             * Unlike [provider], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("provider") @ExcludeMissing fun _provider(): JsonField<String> = provider

            /**
             * Returns the raw JSON value of [reactionCounter].
             *
             * Unlike [reactionCounter], this method doesn't throw if the JSON field has an
             * unexpected type.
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
             * Unlike [repostId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("repost_id") @ExcludeMissing fun _repostId(): JsonField<String> = repostId

            /**
             * Returns the raw JSON value of [shareUrl].
             *
             * Unlike [shareUrl], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("share_url") @ExcludeMissing fun _shareUrl(): JsonField<String> = shareUrl

            /**
             * Returns the raw JSON value of [socialId].
             *
             * Unlike [socialId], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("social_id") @ExcludeMissing fun _socialId(): JsonField<String> = socialId

            /**
             * Returns the raw JSON value of [text].
             *
             * Unlike [text], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("text") @ExcludeMissing fun _text(): JsonField<String> = text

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

                /** Returns a mutable builder for constructing an instance of [Item]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Item]. */
            class Builder internal constructor() {

                private var id: JsonField<String> = JsonMissing.of()
                private var attachments: JsonField<MutableList<Attachment>>? = null
                private var author: JsonField<Author> = JsonMissing.of()
                private var commentCounter: JsonField<Int> = JsonMissing.of()
                private var date: JsonField<String> = JsonMissing.of()
                private var impressionsCounter: JsonField<Int> = JsonMissing.of()
                private var isRepost: JsonField<Boolean> = JsonMissing.of()
                private var object_: JsonField<String> = JsonMissing.of()
                private var parsedDatetime: JsonField<String> = JsonMissing.of()
                private var permissions: JsonField<Permissions> = JsonMissing.of()
                private var provider: JsonField<String> = JsonMissing.of()
                private var reactionCounter: JsonField<Int> = JsonMissing.of()
                private var repostContent: JsonField<RepostContent> = JsonMissing.of()
                private var repostCounter: JsonField<Int> = JsonMissing.of()
                private var repostId: JsonField<String> = JsonMissing.of()
                private var shareUrl: JsonField<String> = JsonMissing.of()
                private var socialId: JsonField<String> = JsonMissing.of()
                private var text: JsonField<String> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(item: Item) = apply {
                    id = item.id
                    attachments = item.attachments.map { it.toMutableList() }
                    author = item.author
                    commentCounter = item.commentCounter
                    date = item.date
                    impressionsCounter = item.impressionsCounter
                    isRepost = item.isRepost
                    object_ = item.object_
                    parsedDatetime = item.parsedDatetime
                    permissions = item.permissions
                    provider = item.provider
                    reactionCounter = item.reactionCounter
                    repostContent = item.repostContent
                    repostCounter = item.repostCounter
                    repostId = item.repostId
                    shareUrl = item.shareUrl
                    socialId = item.socialId
                    text = item.text
                    additionalProperties = item.additionalProperties.toMutableMap()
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

                fun attachments(attachments: List<Attachment>) =
                    attachments(JsonField.of(attachments))

                /**
                 * Sets [Builder.attachments] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.attachments] with a well-typed
                 * `List<Attachment>` value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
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
                 * You should usually call [Builder.author] with a well-typed [Author] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun author(author: JsonField<Author>) = apply { this.author = author }

                fun commentCounter(commentCounter: Int) =
                    commentCounter(JsonField.of(commentCounter))

                /**
                 * Sets [Builder.commentCounter] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.commentCounter] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun commentCounter(commentCounter: JsonField<Int>) = apply {
                    this.commentCounter = commentCounter
                }

                fun date(date: String) = date(JsonField.of(date))

                /**
                 * Sets [Builder.date] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.date] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun date(date: JsonField<String>) = apply { this.date = date }

                fun impressionsCounter(impressionsCounter: Int) =
                    impressionsCounter(JsonField.of(impressionsCounter))

                /**
                 * Sets [Builder.impressionsCounter] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.impressionsCounter] with a well-typed [Int]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun impressionsCounter(impressionsCounter: JsonField<Int>) = apply {
                    this.impressionsCounter = impressionsCounter
                }

                fun isRepost(isRepost: Boolean) = isRepost(JsonField.of(isRepost))

                /**
                 * Sets [Builder.isRepost] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.isRepost] with a well-typed [Boolean] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun isRepost(isRepost: JsonField<Boolean>) = apply { this.isRepost = isRepost }

                fun object_(object_: String) = object_(JsonField.of(object_))

                /**
                 * Sets [Builder.object_] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.object_] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun object_(object_: JsonField<String>) = apply { this.object_ = object_ }

                fun parsedDatetime(parsedDatetime: String) =
                    parsedDatetime(JsonField.of(parsedDatetime))

                /**
                 * Sets [Builder.parsedDatetime] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.parsedDatetime] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun parsedDatetime(parsedDatetime: JsonField<String>) = apply {
                    this.parsedDatetime = parsedDatetime
                }

                fun permissions(permissions: Permissions) = permissions(JsonField.of(permissions))

                /**
                 * Sets [Builder.permissions] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.permissions] with a well-typed [Permissions]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun permissions(permissions: JsonField<Permissions>) = apply {
                    this.permissions = permissions
                }

                fun provider(provider: String) = provider(JsonField.of(provider))

                /**
                 * Sets [Builder.provider] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.provider] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun provider(provider: JsonField<String>) = apply { this.provider = provider }

                fun reactionCounter(reactionCounter: Int) =
                    reactionCounter(JsonField.of(reactionCounter))

                /**
                 * Sets [Builder.reactionCounter] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reactionCounter] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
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
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun repostContent(repostContent: JsonField<RepostContent>) = apply {
                    this.repostContent = repostContent
                }

                fun repostCounter(repostCounter: Int) = repostCounter(JsonField.of(repostCounter))

                /**
                 * Sets [Builder.repostCounter] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.repostCounter] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun repostCounter(repostCounter: JsonField<Int>) = apply {
                    this.repostCounter = repostCounter
                }

                fun repostId(repostId: String) = repostId(JsonField.of(repostId))

                /**
                 * Sets [Builder.repostId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.repostId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun repostId(repostId: JsonField<String>) = apply { this.repostId = repostId }

                fun shareUrl(shareUrl: String) = shareUrl(JsonField.of(shareUrl))

                /**
                 * Sets [Builder.shareUrl] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.shareUrl] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun shareUrl(shareUrl: JsonField<String>) = apply { this.shareUrl = shareUrl }

                fun socialId(socialId: String) = socialId(JsonField.of(socialId))

                /**
                 * Sets [Builder.socialId] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.socialId] with a well-typed [String] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun socialId(socialId: JsonField<String>) = apply { this.socialId = socialId }

                fun text(text: String) = text(JsonField.of(text))

                /**
                 * Sets [Builder.text] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.text] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun text(text: JsonField<String>) = apply { this.text = text }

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
                 * Returns an immutable instance of [Item].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Item =
                    Item(
                        id,
                        (attachments ?: JsonMissing.of()).map { it.toImmutable() },
                        author,
                        commentCounter,
                        date,
                        impressionsCounter,
                        isRepost,
                        object_,
                        parsedDatetime,
                        permissions,
                        provider,
                        reactionCounter,
                        repostContent,
                        repostCounter,
                        repostId,
                        shareUrl,
                        socialId,
                        text,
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
            fun validate(): Item = apply {
                if (validated) {
                    return@apply
                }

                id()
                attachments().ifPresent { it.forEach { it.validate() } }
                author().ifPresent { it.validate() }
                commentCounter()
                date()
                impressionsCounter()
                isRepost()
                object_()
                parsedDatetime()
                permissions().ifPresent { it.validate() }
                provider()
                reactionCounter()
                repostContent().ifPresent { it.validate() }
                repostCounter()
                repostId()
                shareUrl()
                socialId()
                text()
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
                    (attachments.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                    (author.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (commentCounter.asKnown().isPresent) 1 else 0) +
                    (if (date.asKnown().isPresent) 1 else 0) +
                    (if (impressionsCounter.asKnown().isPresent) 1 else 0) +
                    (if (isRepost.asKnown().isPresent) 1 else 0) +
                    (if (object_.asKnown().isPresent) 1 else 0) +
                    (if (parsedDatetime.asKnown().isPresent) 1 else 0) +
                    (permissions.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (provider.asKnown().isPresent) 1 else 0) +
                    (if (reactionCounter.asKnown().isPresent) 1 else 0) +
                    (repostContent.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (repostCounter.asKnown().isPresent) 1 else 0) +
                    (if (repostId.asKnown().isPresent) 1 else 0) +
                    (if (shareUrl.asKnown().isPresent) 1 else 0) +
                    (if (socialId.asKnown().isPresent) 1 else 0) +
                    (if (text.asKnown().isPresent) 1 else 0)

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
                 * @throws SalesrobotDocsInvalidDataException if any value type in this object
                 *   doesn't match its expected type.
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
                    additionalProperties.count { (_, value) ->
                        !value.isNull() && !value.isMissing()
                    }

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

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Item &&
                    id == other.id &&
                    attachments == other.attachments &&
                    author == other.author &&
                    commentCounter == other.commentCounter &&
                    date == other.date &&
                    impressionsCounter == other.impressionsCounter &&
                    isRepost == other.isRepost &&
                    object_ == other.object_ &&
                    parsedDatetime == other.parsedDatetime &&
                    permissions == other.permissions &&
                    provider == other.provider &&
                    reactionCounter == other.reactionCounter &&
                    repostContent == other.repostContent &&
                    repostCounter == other.repostCounter &&
                    repostId == other.repostId &&
                    shareUrl == other.shareUrl &&
                    socialId == other.socialId &&
                    text == other.text &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    attachments,
                    author,
                    commentCounter,
                    date,
                    impressionsCounter,
                    isRepost,
                    object_,
                    parsedDatetime,
                    permissions,
                    provider,
                    reactionCounter,
                    repostContent,
                    repostCounter,
                    repostId,
                    shareUrl,
                    socialId,
                    text,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Item{id=$id, attachments=$attachments, author=$author, commentCounter=$commentCounter, date=$date, impressionsCounter=$impressionsCounter, isRepost=$isRepost, object_=$object_, parsedDatetime=$parsedDatetime, permissions=$permissions, provider=$provider, reactionCounter=$reactionCounter, repostContent=$repostContent, repostCounter=$repostCounter, repostId=$repostId, shareUrl=$shareUrl, socialId=$socialId, text=$text, additionalProperties=$additionalProperties}"
        }

        class Paging
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val pageCount: JsonField<Int>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("page_count")
                @ExcludeMissing
                pageCount: JsonField<Int> = JsonMissing.of()
            ) : this(pageCount, mutableMapOf())

            /**
             * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type
             *   (e.g. if the server responded with an unexpected value).
             */
            fun pageCount(): Optional<Int> = pageCount.getOptional("page_count")

            /**
             * Returns the raw JSON value of [pageCount].
             *
             * Unlike [pageCount], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("page_count") @ExcludeMissing fun _pageCount(): JsonField<Int> = pageCount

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

                /** Returns a mutable builder for constructing an instance of [Paging]. */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [Paging]. */
            class Builder internal constructor() {

                private var pageCount: JsonField<Int> = JsonMissing.of()
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(paging: Paging) = apply {
                    pageCount = paging.pageCount
                    additionalProperties = paging.additionalProperties.toMutableMap()
                }

                fun pageCount(pageCount: Int) = pageCount(JsonField.of(pageCount))

                /**
                 * Sets [Builder.pageCount] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.pageCount] with a well-typed [Int] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun pageCount(pageCount: JsonField<Int>) = apply { this.pageCount = pageCount }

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
                 * Returns an immutable instance of [Paging].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 */
                fun build(): Paging = Paging(pageCount, additionalProperties.toMutableMap())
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
            fun validate(): Paging = apply {
                if (validated) {
                    return@apply
                }

                pageCount()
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
            internal fun validity(): Int = (if (pageCount.asKnown().isPresent) 1 else 0)

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Paging &&
                    pageCount == other.pageCount &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy { Objects.hash(pageCount, additionalProperties) }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "Paging{pageCount=$pageCount, additionalProperties=$additionalProperties}"
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                cursor == other.cursor &&
                items == other.items &&
                object_ == other.object_ &&
                paging == other.paging &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(cursor, items, object_, paging, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{cursor=$cursor, items=$items, object_=$object_, paging=$paging, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinListPostsResponse &&
            data == other.data &&
            message == other.message &&
            success == other.success &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, message, success, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "LinkedinListPostsResponse{data=$data, message=$message, success=$success, additionalProperties=$additionalProperties}"
}
