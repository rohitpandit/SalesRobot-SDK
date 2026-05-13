// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.addfromcsv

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

/** Import Prospects From CSV */
class AddFromCsvImportParams
private constructor(
    private val campaignUuid: String,
    private val linkedinAccountUuid: String,
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun campaignUuid(): String = campaignUuid

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun campaignFamily(): Optional<CampaignFamily> = body.campaignFamily()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun collectContactInfo(): Optional<Boolean> = body.collectContactInfo()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun dontAddIfInAnotherLinkedinAccountForMyUser(): Optional<Boolean> =
        body.dontAddIfInAnotherLinkedinAccountForMyUser()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun enrichData(): Optional<Boolean> = body.enrichData()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun groupMessageUrl(): Optional<String> = body.groupMessageUrl()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun name(): Optional<String> = body.name()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun newTags(): Optional<String> = body.newTags()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun prospectData(): Optional<List<ProspectData>> = body.prospectData()

    /**
     * Returns the raw JSON value of [campaignFamily].
     *
     * Unlike [campaignFamily], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _campaignFamily(): JsonField<CampaignFamily> = body._campaignFamily()

    /**
     * Returns the raw JSON value of [collectContactInfo].
     *
     * Unlike [collectContactInfo], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _collectContactInfo(): JsonField<Boolean> = body._collectContactInfo()

    /**
     * Returns the raw JSON value of [dontAddIfInAnotherLinkedinAccountForMyUser].
     *
     * Unlike [dontAddIfInAnotherLinkedinAccountForMyUser], this method doesn't throw if the JSON
     * field has an unexpected type.
     */
    fun _dontAddIfInAnotherLinkedinAccountForMyUser(): JsonField<Boolean> =
        body._dontAddIfInAnotherLinkedinAccountForMyUser()

    /**
     * Returns the raw JSON value of [enrichData].
     *
     * Unlike [enrichData], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _enrichData(): JsonField<Boolean> = body._enrichData()

    /**
     * Returns the raw JSON value of [groupMessageUrl].
     *
     * Unlike [groupMessageUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _groupMessageUrl(): JsonField<String> = body._groupMessageUrl()

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _name(): JsonField<String> = body._name()

    /**
     * Returns the raw JSON value of [newTags].
     *
     * Unlike [newTags], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _newTags(): JsonField<String> = body._newTags()

    /**
     * Returns the raw JSON value of [prospectData].
     *
     * Unlike [prospectData], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _prospectData(): JsonField<List<ProspectData>> = body._prospectData()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AddFromCsvImportParams].
         *
         * The following fields are required:
         * ```java
         * .campaignUuid()
         * .linkedinAccountUuid()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AddFromCsvImportParams]. */
    class Builder internal constructor() {

        private var campaignUuid: String? = null
        private var linkedinAccountUuid: String? = null
        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(addFromCsvImportParams: AddFromCsvImportParams) = apply {
            campaignUuid = addFromCsvImportParams.campaignUuid
            linkedinAccountUuid = addFromCsvImportParams.linkedinAccountUuid
            body = addFromCsvImportParams.body.toBuilder()
            additionalHeaders = addFromCsvImportParams.additionalHeaders.toBuilder()
            additionalQueryParams = addFromCsvImportParams.additionalQueryParams.toBuilder()
        }

        fun campaignUuid(campaignUuid: String) = apply { this.campaignUuid = campaignUuid }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [campaignFamily]
         * - [collectContactInfo]
         * - [dontAddIfInAnotherLinkedinAccountForMyUser]
         * - [enrichData]
         * - [groupMessageUrl]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun campaignFamily(campaignFamily: CampaignFamily) = apply {
            body.campaignFamily(campaignFamily)
        }

        /**
         * Sets [Builder.campaignFamily] to an arbitrary JSON value.
         *
         * You should usually call [Builder.campaignFamily] with a well-typed [CampaignFamily] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun campaignFamily(campaignFamily: JsonField<CampaignFamily>) = apply {
            body.campaignFamily(campaignFamily)
        }

        fun collectContactInfo(collectContactInfo: Boolean) = apply {
            body.collectContactInfo(collectContactInfo)
        }

        /**
         * Sets [Builder.collectContactInfo] to an arbitrary JSON value.
         *
         * You should usually call [Builder.collectContactInfo] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun collectContactInfo(collectContactInfo: JsonField<Boolean>) = apply {
            body.collectContactInfo(collectContactInfo)
        }

        fun dontAddIfInAnotherLinkedinAccountForMyUser(
            dontAddIfInAnotherLinkedinAccountForMyUser: Boolean
        ) = apply {
            body.dontAddIfInAnotherLinkedinAccountForMyUser(
                dontAddIfInAnotherLinkedinAccountForMyUser
            )
        }

        /**
         * Sets [Builder.dontAddIfInAnotherLinkedinAccountForMyUser] to an arbitrary JSON value.
         *
         * You should usually call [Builder.dontAddIfInAnotherLinkedinAccountForMyUser] with a
         * well-typed [Boolean] value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun dontAddIfInAnotherLinkedinAccountForMyUser(
            dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean>
        ) = apply {
            body.dontAddIfInAnotherLinkedinAccountForMyUser(
                dontAddIfInAnotherLinkedinAccountForMyUser
            )
        }

        fun enrichData(enrichData: Boolean) = apply { body.enrichData(enrichData) }

        /**
         * Sets [Builder.enrichData] to an arbitrary JSON value.
         *
         * You should usually call [Builder.enrichData] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun enrichData(enrichData: JsonField<Boolean>) = apply { body.enrichData(enrichData) }

        fun groupMessageUrl(groupMessageUrl: String) = apply {
            body.groupMessageUrl(groupMessageUrl)
        }

        /**
         * Sets [Builder.groupMessageUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.groupMessageUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun groupMessageUrl(groupMessageUrl: JsonField<String>) = apply {
            body.groupMessageUrl(groupMessageUrl)
        }

        fun name(name: String) = apply { body.name(name) }

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { body.name(name) }

        fun newTags(newTags: String) = apply { body.newTags(newTags) }

        /**
         * Sets [Builder.newTags] to an arbitrary JSON value.
         *
         * You should usually call [Builder.newTags] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun newTags(newTags: JsonField<String>) = apply { body.newTags(newTags) }

        fun prospectData(prospectData: List<ProspectData>) = apply {
            body.prospectData(prospectData)
        }

        /**
         * Sets [Builder.prospectData] to an arbitrary JSON value.
         *
         * You should usually call [Builder.prospectData] with a well-typed `List<ProspectData>`
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun prospectData(prospectData: JsonField<List<ProspectData>>) = apply {
            body.prospectData(prospectData)
        }

        /**
         * Adds a single [ProspectData] to [Builder.prospectData].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addProspectData(prospectData: ProspectData) = apply {
            body.addProspectData(prospectData)
        }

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
         * Returns an immutable instance of [AddFromCsvImportParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .campaignUuid()
         * .linkedinAccountUuid()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AddFromCsvImportParams =
            AddFromCsvImportParams(
                checkRequired("campaignUuid", campaignUuid),
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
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
                put("campaignUuid", campaignUuid)
                put("linkedinAccountUuid", linkedinAccountUuid)
                putAll(additionalQueryParams)
            }
            .build()

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val campaignFamily: JsonField<CampaignFamily>,
        private val collectContactInfo: JsonField<Boolean>,
        private val dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean>,
        private val enrichData: JsonField<Boolean>,
        private val groupMessageUrl: JsonField<String>,
        private val name: JsonField<String>,
        private val newTags: JsonField<String>,
        private val prospectData: JsonField<List<ProspectData>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("campaignFamily")
            @ExcludeMissing
            campaignFamily: JsonField<CampaignFamily> = JsonMissing.of(),
            @JsonProperty("collectContactInfo")
            @ExcludeMissing
            collectContactInfo: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("dontAddIfInAnotherLinkedinAccountForMyUser")
            @ExcludeMissing
            dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("enrichData")
            @ExcludeMissing
            enrichData: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("groupMessageUrl")
            @ExcludeMissing
            groupMessageUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("newTags") @ExcludeMissing newTags: JsonField<String> = JsonMissing.of(),
            @JsonProperty("prospectData")
            @ExcludeMissing
            prospectData: JsonField<List<ProspectData>> = JsonMissing.of(),
        ) : this(
            campaignFamily,
            collectContactInfo,
            dontAddIfInAnotherLinkedinAccountForMyUser,
            enrichData,
            groupMessageUrl,
            name,
            newTags,
            prospectData,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun campaignFamily(): Optional<CampaignFamily> =
            campaignFamily.getOptional("campaignFamily")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun collectContactInfo(): Optional<Boolean> =
            collectContactInfo.getOptional("collectContactInfo")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun dontAddIfInAnotherLinkedinAccountForMyUser(): Optional<Boolean> =
            dontAddIfInAnotherLinkedinAccountForMyUser.getOptional(
                "dontAddIfInAnotherLinkedinAccountForMyUser"
            )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun enrichData(): Optional<Boolean> = enrichData.getOptional("enrichData")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun groupMessageUrl(): Optional<String> = groupMessageUrl.getOptional("groupMessageUrl")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun newTags(): Optional<String> = newTags.getOptional("newTags")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun prospectData(): Optional<List<ProspectData>> = prospectData.getOptional("prospectData")

        /**
         * Returns the raw JSON value of [campaignFamily].
         *
         * Unlike [campaignFamily], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("campaignFamily")
        @ExcludeMissing
        fun _campaignFamily(): JsonField<CampaignFamily> = campaignFamily

        /**
         * Returns the raw JSON value of [collectContactInfo].
         *
         * Unlike [collectContactInfo], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("collectContactInfo")
        @ExcludeMissing
        fun _collectContactInfo(): JsonField<Boolean> = collectContactInfo

        /**
         * Returns the raw JSON value of [dontAddIfInAnotherLinkedinAccountForMyUser].
         *
         * Unlike [dontAddIfInAnotherLinkedinAccountForMyUser], this method doesn't throw if the
         * JSON field has an unexpected type.
         */
        @JsonProperty("dontAddIfInAnotherLinkedinAccountForMyUser")
        @ExcludeMissing
        fun _dontAddIfInAnotherLinkedinAccountForMyUser(): JsonField<Boolean> =
            dontAddIfInAnotherLinkedinAccountForMyUser

        /**
         * Returns the raw JSON value of [enrichData].
         *
         * Unlike [enrichData], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("enrichData")
        @ExcludeMissing
        fun _enrichData(): JsonField<Boolean> = enrichData

        /**
         * Returns the raw JSON value of [groupMessageUrl].
         *
         * Unlike [groupMessageUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("groupMessageUrl")
        @ExcludeMissing
        fun _groupMessageUrl(): JsonField<String> = groupMessageUrl

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [newTags].
         *
         * Unlike [newTags], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("newTags") @ExcludeMissing fun _newTags(): JsonField<String> = newTags

        /**
         * Returns the raw JSON value of [prospectData].
         *
         * Unlike [prospectData], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("prospectData")
        @ExcludeMissing
        fun _prospectData(): JsonField<List<ProspectData>> = prospectData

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

            private var campaignFamily: JsonField<CampaignFamily> = JsonMissing.of()
            private var collectContactInfo: JsonField<Boolean> = JsonMissing.of()
            private var dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean> =
                JsonMissing.of()
            private var enrichData: JsonField<Boolean> = JsonMissing.of()
            private var groupMessageUrl: JsonField<String> = JsonMissing.of()
            private var name: JsonField<String> = JsonMissing.of()
            private var newTags: JsonField<String> = JsonMissing.of()
            private var prospectData: JsonField<MutableList<ProspectData>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                campaignFamily = body.campaignFamily
                collectContactInfo = body.collectContactInfo
                dontAddIfInAnotherLinkedinAccountForMyUser =
                    body.dontAddIfInAnotherLinkedinAccountForMyUser
                enrichData = body.enrichData
                groupMessageUrl = body.groupMessageUrl
                name = body.name
                newTags = body.newTags
                prospectData = body.prospectData.map { it.toMutableList() }
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun campaignFamily(campaignFamily: CampaignFamily) =
                campaignFamily(JsonField.of(campaignFamily))

            /**
             * Sets [Builder.campaignFamily] to an arbitrary JSON value.
             *
             * You should usually call [Builder.campaignFamily] with a well-typed [CampaignFamily]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun campaignFamily(campaignFamily: JsonField<CampaignFamily>) = apply {
                this.campaignFamily = campaignFamily
            }

            fun collectContactInfo(collectContactInfo: Boolean) =
                collectContactInfo(JsonField.of(collectContactInfo))

            /**
             * Sets [Builder.collectContactInfo] to an arbitrary JSON value.
             *
             * You should usually call [Builder.collectContactInfo] with a well-typed [Boolean]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun collectContactInfo(collectContactInfo: JsonField<Boolean>) = apply {
                this.collectContactInfo = collectContactInfo
            }

            fun dontAddIfInAnotherLinkedinAccountForMyUser(
                dontAddIfInAnotherLinkedinAccountForMyUser: Boolean
            ) =
                dontAddIfInAnotherLinkedinAccountForMyUser(
                    JsonField.of(dontAddIfInAnotherLinkedinAccountForMyUser)
                )

            /**
             * Sets [Builder.dontAddIfInAnotherLinkedinAccountForMyUser] to an arbitrary JSON value.
             *
             * You should usually call [Builder.dontAddIfInAnotherLinkedinAccountForMyUser] with a
             * well-typed [Boolean] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun dontAddIfInAnotherLinkedinAccountForMyUser(
                dontAddIfInAnotherLinkedinAccountForMyUser: JsonField<Boolean>
            ) = apply {
                this.dontAddIfInAnotherLinkedinAccountForMyUser =
                    dontAddIfInAnotherLinkedinAccountForMyUser
            }

            fun enrichData(enrichData: Boolean) = enrichData(JsonField.of(enrichData))

            /**
             * Sets [Builder.enrichData] to an arbitrary JSON value.
             *
             * You should usually call [Builder.enrichData] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun enrichData(enrichData: JsonField<Boolean>) = apply { this.enrichData = enrichData }

            fun groupMessageUrl(groupMessageUrl: String) =
                groupMessageUrl(JsonField.of(groupMessageUrl))

            /**
             * Sets [Builder.groupMessageUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.groupMessageUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun groupMessageUrl(groupMessageUrl: JsonField<String>) = apply {
                this.groupMessageUrl = groupMessageUrl
            }

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            fun newTags(newTags: String) = newTags(JsonField.of(newTags))

            /**
             * Sets [Builder.newTags] to an arbitrary JSON value.
             *
             * You should usually call [Builder.newTags] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun newTags(newTags: JsonField<String>) = apply { this.newTags = newTags }

            fun prospectData(prospectData: List<ProspectData>) =
                prospectData(JsonField.of(prospectData))

            /**
             * Sets [Builder.prospectData] to an arbitrary JSON value.
             *
             * You should usually call [Builder.prospectData] with a well-typed `List<ProspectData>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun prospectData(prospectData: JsonField<List<ProspectData>>) = apply {
                this.prospectData = prospectData.map { it.toMutableList() }
            }

            /**
             * Adds a single [ProspectData] to [Builder.prospectData].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addProspectData(prospectData: ProspectData) = apply {
                this.prospectData =
                    (this.prospectData ?: JsonField.of(mutableListOf())).also {
                        checkKnown("prospectData", it).add(prospectData)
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
                    campaignFamily,
                    collectContactInfo,
                    dontAddIfInAnotherLinkedinAccountForMyUser,
                    enrichData,
                    groupMessageUrl,
                    name,
                    newTags,
                    (prospectData ?: JsonMissing.of()).map { it.toImmutable() },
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

            campaignFamily().ifPresent { it.validate() }
            collectContactInfo()
            dontAddIfInAnotherLinkedinAccountForMyUser()
            enrichData()
            groupMessageUrl()
            name()
            newTags()
            prospectData().ifPresent { it.forEach { it.validate() } }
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
            (campaignFamily.asKnown().getOrNull()?.validity() ?: 0) +
                (if (collectContactInfo.asKnown().isPresent) 1 else 0) +
                (if (dontAddIfInAnotherLinkedinAccountForMyUser.asKnown().isPresent) 1 else 0) +
                (if (enrichData.asKnown().isPresent) 1 else 0) +
                (if (groupMessageUrl.asKnown().isPresent) 1 else 0) +
                (if (name.asKnown().isPresent) 1 else 0) +
                (if (newTags.asKnown().isPresent) 1 else 0) +
                (prospectData.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                campaignFamily == other.campaignFamily &&
                collectContactInfo == other.collectContactInfo &&
                dontAddIfInAnotherLinkedinAccountForMyUser ==
                    other.dontAddIfInAnotherLinkedinAccountForMyUser &&
                enrichData == other.enrichData &&
                groupMessageUrl == other.groupMessageUrl &&
                name == other.name &&
                newTags == other.newTags &&
                prospectData == other.prospectData &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                campaignFamily,
                collectContactInfo,
                dontAddIfInAnotherLinkedinAccountForMyUser,
                enrichData,
                groupMessageUrl,
                name,
                newTags,
                prospectData,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{campaignFamily=$campaignFamily, collectContactInfo=$collectContactInfo, dontAddIfInAnotherLinkedinAccountForMyUser=$dontAddIfInAnotherLinkedinAccountForMyUser, enrichData=$enrichData, groupMessageUrl=$groupMessageUrl, name=$name, newTags=$newTags, prospectData=$prospectData, additionalProperties=$additionalProperties}"
    }

    class CampaignFamily @JsonCreator private constructor(private val value: JsonField<String>) :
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

            @JvmField val HYBRID = of("HYBRID")

            @JvmField val NYLAS = of("NYLAS")

            @JvmField val LINKEDIN = of("LINKEDIN")

            @JvmStatic fun of(value: String) = CampaignFamily(JsonField.of(value))
        }

        /** An enum containing [CampaignFamily]'s known values. */
        enum class Known {
            HYBRID,
            NYLAS,
            LINKEDIN,
        }

        /**
         * An enum containing [CampaignFamily]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [CampaignFamily] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            HYBRID,
            NYLAS,
            LINKEDIN,
            /**
             * An enum member indicating that [CampaignFamily] was instantiated with an unknown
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
                HYBRID -> Value.HYBRID
                NYLAS -> Value.NYLAS
                LINKEDIN -> Value.LINKEDIN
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
                HYBRID -> Known.HYBRID
                NYLAS -> Known.NYLAS
                LINKEDIN -> Known.LINKEDIN
                else -> throw SalesrobotDocsInvalidDataException("Unknown CampaignFamily: $value")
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
        fun validate(): CampaignFamily = apply {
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

            return other is CampaignFamily && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    class ProspectData
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val name: JsonField<String>,
        private val originalName: JsonField<String>,
        private val values: JsonField<List<String>>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
            @JsonProperty("originalName")
            @ExcludeMissing
            originalName: JsonField<String> = JsonMissing.of(),
            @JsonProperty("values")
            @ExcludeMissing
            values: JsonField<List<String>> = JsonMissing.of(),
        ) : this(name, originalName, values, mutableMapOf())

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun name(): Optional<String> = name.getOptional("name")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun originalName(): Optional<String> = originalName.getOptional("originalName")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun values(): Optional<List<String>> = values.getOptional("values")

        /**
         * Returns the raw JSON value of [name].
         *
         * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

        /**
         * Returns the raw JSON value of [originalName].
         *
         * Unlike [originalName], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("originalName")
        @ExcludeMissing
        fun _originalName(): JsonField<String> = originalName

        /**
         * Returns the raw JSON value of [values].
         *
         * Unlike [values], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("values") @ExcludeMissing fun _values(): JsonField<List<String>> = values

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

            /** Returns a mutable builder for constructing an instance of [ProspectData]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [ProspectData]. */
        class Builder internal constructor() {

            private var name: JsonField<String> = JsonMissing.of()
            private var originalName: JsonField<String> = JsonMissing.of()
            private var values: JsonField<MutableList<String>>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(prospectData: ProspectData) = apply {
                name = prospectData.name
                originalName = prospectData.originalName
                values = prospectData.values.map { it.toMutableList() }
                additionalProperties = prospectData.additionalProperties.toMutableMap()
            }

            fun name(name: String) = name(JsonField.of(name))

            /**
             * Sets [Builder.name] to an arbitrary JSON value.
             *
             * You should usually call [Builder.name] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun name(name: JsonField<String>) = apply { this.name = name }

            fun originalName(originalName: String) = originalName(JsonField.of(originalName))

            /**
             * Sets [Builder.originalName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.originalName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun originalName(originalName: JsonField<String>) = apply {
                this.originalName = originalName
            }

            fun values(values: List<String>) = values(JsonField.of(values))

            /**
             * Sets [Builder.values] to an arbitrary JSON value.
             *
             * You should usually call [Builder.values] with a well-typed `List<String>` value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun values(values: JsonField<List<String>>) = apply {
                this.values = values.map { it.toMutableList() }
            }

            /**
             * Adds a single [String] to [values].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addValue(value: String) = apply {
                values =
                    (values ?: JsonField.of(mutableListOf())).also {
                        checkKnown("values", it).add(value)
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
             * Returns an immutable instance of [ProspectData].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): ProspectData =
                ProspectData(
                    name,
                    originalName,
                    (values ?: JsonMissing.of()).map { it.toImmutable() },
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
        fun validate(): ProspectData = apply {
            if (validated) {
                return@apply
            }

            name()
            originalName()
            values()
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
            (if (name.asKnown().isPresent) 1 else 0) +
                (if (originalName.asKnown().isPresent) 1 else 0) +
                (values.asKnown().getOrNull()?.size ?: 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is ProspectData &&
                name == other.name &&
                originalName == other.originalName &&
                values == other.values &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(name, originalName, values, additionalProperties)
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "ProspectData{name=$name, originalName=$originalName, values=$values, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AddFromCsvImportParams &&
            campaignUuid == other.campaignUuid &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            campaignUuid,
            linkedinAccountUuid,
            body,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "AddFromCsvImportParams{campaignUuid=$campaignUuid, linkedinAccountUuid=$linkedinAccountUuid, body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
