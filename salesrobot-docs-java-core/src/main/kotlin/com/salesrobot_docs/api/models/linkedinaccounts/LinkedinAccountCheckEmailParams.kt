// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.salesrobot_docs.api.core.ExcludeMissing
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.JsonMissing
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkKnown
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Check LinkedIn Email If Account Exists */
class LinkedinAccountCheckEmailParams
private constructor(
    private val body: Body,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun billAccount(): Optional<Boolean> = body.billAccount()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun cookies(): Optional<String> = body.cookies()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun disconnectedAccountUuids(): Optional<List<String>> = body.disconnectedAccountUuids()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun editAccount(): Optional<Boolean> = body.editAccount()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun emailId(): Optional<String> = body.emailId()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isRecruiterLogin(): Optional<Boolean> = body.isRecruiterLogin()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun isSalesNavActive(): Optional<Boolean> = body.isSalesNavActive()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun liAtCookie(): Optional<String> = body.liAtCookie()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun linkedinAccountUuid(): Optional<String> = body.linkedinAccountUuid()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun nameOnLinkedinAccount(): Optional<String> = body.nameOnLinkedinAccount()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun password(): Optional<String> = body.password()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun profilePictureUrl(): Optional<String> = body.profilePictureUrl()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun profileUrl(): Optional<String> = body.profileUrl()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun proxyLocation(): Optional<String> = body.proxyLocation()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun proxyUrl(): Optional<String> = body.proxyUrl()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun userAgent(): Optional<String> = body.userAgent()

    /**
     * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g. if
     *   the server responded with an unexpected value).
     */
    fun watcherName(): Optional<String> = body.watcherName()

    /**
     * Returns the raw JSON value of [billAccount].
     *
     * Unlike [billAccount], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _billAccount(): JsonField<Boolean> = body._billAccount()

    /**
     * Returns the raw JSON value of [cookies].
     *
     * Unlike [cookies], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _cookies(): JsonField<String> = body._cookies()

    /**
     * Returns the raw JSON value of [disconnectedAccountUuids].
     *
     * Unlike [disconnectedAccountUuids], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    fun _disconnectedAccountUuids(): JsonField<List<String>> = body._disconnectedAccountUuids()

    /**
     * Returns the raw JSON value of [editAccount].
     *
     * Unlike [editAccount], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _editAccount(): JsonField<Boolean> = body._editAccount()

    /**
     * Returns the raw JSON value of [emailId].
     *
     * Unlike [emailId], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _emailId(): JsonField<String> = body._emailId()

    /**
     * Returns the raw JSON value of [isRecruiterLogin].
     *
     * Unlike [isRecruiterLogin], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _isRecruiterLogin(): JsonField<Boolean> = body._isRecruiterLogin()

    /**
     * Returns the raw JSON value of [isSalesNavActive].
     *
     * Unlike [isSalesNavActive], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _isSalesNavActive(): JsonField<Boolean> = body._isSalesNavActive()

    /**
     * Returns the raw JSON value of [liAtCookie].
     *
     * Unlike [liAtCookie], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _liAtCookie(): JsonField<String> = body._liAtCookie()

    /**
     * Returns the raw JSON value of [linkedinAccountUuid].
     *
     * Unlike [linkedinAccountUuid], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _linkedinAccountUuid(): JsonField<String> = body._linkedinAccountUuid()

    /**
     * Returns the raw JSON value of [nameOnLinkedinAccount].
     *
     * Unlike [nameOnLinkedinAccount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _nameOnLinkedinAccount(): JsonField<String> = body._nameOnLinkedinAccount()

    /**
     * Returns the raw JSON value of [password].
     *
     * Unlike [password], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _password(): JsonField<String> = body._password()

    /**
     * Returns the raw JSON value of [profilePictureUrl].
     *
     * Unlike [profilePictureUrl], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    fun _profilePictureUrl(): JsonField<String> = body._profilePictureUrl()

    /**
     * Returns the raw JSON value of [profileUrl].
     *
     * Unlike [profileUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _profileUrl(): JsonField<String> = body._profileUrl()

    /**
     * Returns the raw JSON value of [proxyLocation].
     *
     * Unlike [proxyLocation], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _proxyLocation(): JsonField<String> = body._proxyLocation()

    /**
     * Returns the raw JSON value of [proxyUrl].
     *
     * Unlike [proxyUrl], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _proxyUrl(): JsonField<String> = body._proxyUrl()

    /**
     * Returns the raw JSON value of [userAgent].
     *
     * Unlike [userAgent], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _userAgent(): JsonField<String> = body._userAgent()

    /**
     * Returns the raw JSON value of [watcherName].
     *
     * Unlike [watcherName], this method doesn't throw if the JSON field has an unexpected type.
     */
    fun _watcherName(): JsonField<String> = body._watcherName()

    fun _additionalBodyProperties(): Map<String, JsonValue> = body._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): LinkedinAccountCheckEmailParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of
         * [LinkedinAccountCheckEmailParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinAccountCheckEmailParams]. */
    class Builder internal constructor() {

        private var body: Body.Builder = Body.builder()
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(linkedinAccountCheckEmailParams: LinkedinAccountCheckEmailParams) =
            apply {
                body = linkedinAccountCheckEmailParams.body.toBuilder()
                additionalHeaders = linkedinAccountCheckEmailParams.additionalHeaders.toBuilder()
                additionalQueryParams =
                    linkedinAccountCheckEmailParams.additionalQueryParams.toBuilder()
            }

        /**
         * Sets the entire request body.
         *
         * This is generally only useful if you are already constructing the body separately.
         * Otherwise, it's more convenient to use the top-level setters instead:
         * - [billAccount]
         * - [cookies]
         * - [disconnectedAccountUuids]
         * - [editAccount]
         * - [emailId]
         * - etc.
         */
        fun body(body: Body) = apply { this.body = body.toBuilder() }

        fun billAccount(billAccount: Boolean) = apply { body.billAccount(billAccount) }

        /**
         * Sets [Builder.billAccount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.billAccount] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun billAccount(billAccount: JsonField<Boolean>) = apply { body.billAccount(billAccount) }

        fun cookies(cookies: String) = apply { body.cookies(cookies) }

        /**
         * Sets [Builder.cookies] to an arbitrary JSON value.
         *
         * You should usually call [Builder.cookies] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun cookies(cookies: JsonField<String>) = apply { body.cookies(cookies) }

        fun disconnectedAccountUuids(disconnectedAccountUuids: List<String>) = apply {
            body.disconnectedAccountUuids(disconnectedAccountUuids)
        }

        /**
         * Sets [Builder.disconnectedAccountUuids] to an arbitrary JSON value.
         *
         * You should usually call [Builder.disconnectedAccountUuids] with a well-typed
         * `List<String>` value instead. This method is primarily for setting the field to an
         * undocumented or not yet supported value.
         */
        fun disconnectedAccountUuids(disconnectedAccountUuids: JsonField<List<String>>) = apply {
            body.disconnectedAccountUuids(disconnectedAccountUuids)
        }

        /**
         * Adds a single [String] to [disconnectedAccountUuids].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addDisconnectedAccountUuid(disconnectedAccountUuid: String) = apply {
            body.addDisconnectedAccountUuid(disconnectedAccountUuid)
        }

        fun editAccount(editAccount: Boolean) = apply { body.editAccount(editAccount) }

        /**
         * Sets [Builder.editAccount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.editAccount] with a well-typed [Boolean] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun editAccount(editAccount: JsonField<Boolean>) = apply { body.editAccount(editAccount) }

        fun emailId(emailId: String) = apply { body.emailId(emailId) }

        /**
         * Sets [Builder.emailId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.emailId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun emailId(emailId: JsonField<String>) = apply { body.emailId(emailId) }

        fun isRecruiterLogin(isRecruiterLogin: Boolean) = apply {
            body.isRecruiterLogin(isRecruiterLogin)
        }

        /**
         * Sets [Builder.isRecruiterLogin] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isRecruiterLogin] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isRecruiterLogin(isRecruiterLogin: JsonField<Boolean>) = apply {
            body.isRecruiterLogin(isRecruiterLogin)
        }

        fun isSalesNavActive(isSalesNavActive: Boolean) = apply {
            body.isSalesNavActive(isSalesNavActive)
        }

        /**
         * Sets [Builder.isSalesNavActive] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isSalesNavActive] with a well-typed [Boolean] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun isSalesNavActive(isSalesNavActive: JsonField<Boolean>) = apply {
            body.isSalesNavActive(isSalesNavActive)
        }

        fun liAtCookie(liAtCookie: String) = apply { body.liAtCookie(liAtCookie) }

        /**
         * Sets [Builder.liAtCookie] to an arbitrary JSON value.
         *
         * You should usually call [Builder.liAtCookie] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun liAtCookie(liAtCookie: JsonField<String>) = apply { body.liAtCookie(liAtCookie) }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            body.linkedinAccountUuid(linkedinAccountUuid)
        }

        /**
         * Sets [Builder.linkedinAccountUuid] to an arbitrary JSON value.
         *
         * You should usually call [Builder.linkedinAccountUuid] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun linkedinAccountUuid(linkedinAccountUuid: JsonField<String>) = apply {
            body.linkedinAccountUuid(linkedinAccountUuid)
        }

        fun nameOnLinkedinAccount(nameOnLinkedinAccount: String) = apply {
            body.nameOnLinkedinAccount(nameOnLinkedinAccount)
        }

        /**
         * Sets [Builder.nameOnLinkedinAccount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nameOnLinkedinAccount] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun nameOnLinkedinAccount(nameOnLinkedinAccount: JsonField<String>) = apply {
            body.nameOnLinkedinAccount(nameOnLinkedinAccount)
        }

        fun password(password: String) = apply { body.password(password) }

        /**
         * Sets [Builder.password] to an arbitrary JSON value.
         *
         * You should usually call [Builder.password] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun password(password: JsonField<String>) = apply { body.password(password) }

        fun profilePictureUrl(profilePictureUrl: String) = apply {
            body.profilePictureUrl(profilePictureUrl)
        }

        /**
         * Sets [Builder.profilePictureUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.profilePictureUrl] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun profilePictureUrl(profilePictureUrl: JsonField<String>) = apply {
            body.profilePictureUrl(profilePictureUrl)
        }

        fun profileUrl(profileUrl: String) = apply { body.profileUrl(profileUrl) }

        /**
         * Sets [Builder.profileUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.profileUrl] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun profileUrl(profileUrl: JsonField<String>) = apply { body.profileUrl(profileUrl) }

        fun proxyLocation(proxyLocation: String) = apply { body.proxyLocation(proxyLocation) }

        /**
         * Sets [Builder.proxyLocation] to an arbitrary JSON value.
         *
         * You should usually call [Builder.proxyLocation] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun proxyLocation(proxyLocation: JsonField<String>) = apply {
            body.proxyLocation(proxyLocation)
        }

        fun proxyUrl(proxyUrl: String) = apply { body.proxyUrl(proxyUrl) }

        /**
         * Sets [Builder.proxyUrl] to an arbitrary JSON value.
         *
         * You should usually call [Builder.proxyUrl] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun proxyUrl(proxyUrl: JsonField<String>) = apply { body.proxyUrl(proxyUrl) }

        fun userAgent(userAgent: String) = apply { body.userAgent(userAgent) }

        /**
         * Sets [Builder.userAgent] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userAgent] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun userAgent(userAgent: JsonField<String>) = apply { body.userAgent(userAgent) }

        fun watcherName(watcherName: String) = apply { body.watcherName(watcherName) }

        /**
         * Sets [Builder.watcherName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.watcherName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun watcherName(watcherName: JsonField<String>) = apply { body.watcherName(watcherName) }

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
         * Returns an immutable instance of [LinkedinAccountCheckEmailParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): LinkedinAccountCheckEmailParams =
            LinkedinAccountCheckEmailParams(
                body.build(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): Body = body

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams = additionalQueryParams

    class Body
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val billAccount: JsonField<Boolean>,
        private val cookies: JsonField<String>,
        private val disconnectedAccountUuids: JsonField<List<String>>,
        private val editAccount: JsonField<Boolean>,
        private val emailId: JsonField<String>,
        private val isRecruiterLogin: JsonField<Boolean>,
        private val isSalesNavActive: JsonField<Boolean>,
        private val liAtCookie: JsonField<String>,
        private val linkedinAccountUuid: JsonField<String>,
        private val nameOnLinkedinAccount: JsonField<String>,
        private val password: JsonField<String>,
        private val profilePictureUrl: JsonField<String>,
        private val profileUrl: JsonField<String>,
        private val proxyLocation: JsonField<String>,
        private val proxyUrl: JsonField<String>,
        private val userAgent: JsonField<String>,
        private val watcherName: JsonField<String>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("billAccount")
            @ExcludeMissing
            billAccount: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("cookies") @ExcludeMissing cookies: JsonField<String> = JsonMissing.of(),
            @JsonProperty("disconnectedAccountUuids")
            @ExcludeMissing
            disconnectedAccountUuids: JsonField<List<String>> = JsonMissing.of(),
            @JsonProperty("editAccount")
            @ExcludeMissing
            editAccount: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("emailId") @ExcludeMissing emailId: JsonField<String> = JsonMissing.of(),
            @JsonProperty("isRecruiterLogin")
            @ExcludeMissing
            isRecruiterLogin: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("isSalesNavActive")
            @ExcludeMissing
            isSalesNavActive: JsonField<Boolean> = JsonMissing.of(),
            @JsonProperty("liAtCookie")
            @ExcludeMissing
            liAtCookie: JsonField<String> = JsonMissing.of(),
            @JsonProperty("linkedinAccountUuid")
            @ExcludeMissing
            linkedinAccountUuid: JsonField<String> = JsonMissing.of(),
            @JsonProperty("nameOnLinkedinAccount")
            @ExcludeMissing
            nameOnLinkedinAccount: JsonField<String> = JsonMissing.of(),
            @JsonProperty("password")
            @ExcludeMissing
            password: JsonField<String> = JsonMissing.of(),
            @JsonProperty("profilePictureUrl")
            @ExcludeMissing
            profilePictureUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("profileUrl")
            @ExcludeMissing
            profileUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("proxyLocation")
            @ExcludeMissing
            proxyLocation: JsonField<String> = JsonMissing.of(),
            @JsonProperty("proxyUrl")
            @ExcludeMissing
            proxyUrl: JsonField<String> = JsonMissing.of(),
            @JsonProperty("userAgent")
            @ExcludeMissing
            userAgent: JsonField<String> = JsonMissing.of(),
            @JsonProperty("watcherName")
            @ExcludeMissing
            watcherName: JsonField<String> = JsonMissing.of(),
        ) : this(
            billAccount,
            cookies,
            disconnectedAccountUuids,
            editAccount,
            emailId,
            isRecruiterLogin,
            isSalesNavActive,
            liAtCookie,
            linkedinAccountUuid,
            nameOnLinkedinAccount,
            password,
            profilePictureUrl,
            profileUrl,
            proxyLocation,
            proxyUrl,
            userAgent,
            watcherName,
            mutableMapOf(),
        )

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun billAccount(): Optional<Boolean> = billAccount.getOptional("billAccount")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun cookies(): Optional<String> = cookies.getOptional("cookies")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun disconnectedAccountUuids(): Optional<List<String>> =
            disconnectedAccountUuids.getOptional("disconnectedAccountUuids")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun editAccount(): Optional<Boolean> = editAccount.getOptional("editAccount")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun emailId(): Optional<String> = emailId.getOptional("emailId")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isRecruiterLogin(): Optional<Boolean> = isRecruiterLogin.getOptional("isRecruiterLogin")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun isSalesNavActive(): Optional<Boolean> = isSalesNavActive.getOptional("isSalesNavActive")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun liAtCookie(): Optional<String> = liAtCookie.getOptional("liAtCookie")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun linkedinAccountUuid(): Optional<String> =
            linkedinAccountUuid.getOptional("linkedinAccountUuid")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun nameOnLinkedinAccount(): Optional<String> =
            nameOnLinkedinAccount.getOptional("nameOnLinkedinAccount")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun password(): Optional<String> = password.getOptional("password")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun profilePictureUrl(): Optional<String> =
            profilePictureUrl.getOptional("profilePictureUrl")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun profileUrl(): Optional<String> = profileUrl.getOptional("profileUrl")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun proxyLocation(): Optional<String> = proxyLocation.getOptional("proxyLocation")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun proxyUrl(): Optional<String> = proxyUrl.getOptional("proxyUrl")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun userAgent(): Optional<String> = userAgent.getOptional("userAgent")

        /**
         * @throws SalesrobotDocsInvalidDataException if the JSON field has an unexpected type (e.g.
         *   if the server responded with an unexpected value).
         */
        fun watcherName(): Optional<String> = watcherName.getOptional("watcherName")

        /**
         * Returns the raw JSON value of [billAccount].
         *
         * Unlike [billAccount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("billAccount")
        @ExcludeMissing
        fun _billAccount(): JsonField<Boolean> = billAccount

        /**
         * Returns the raw JSON value of [cookies].
         *
         * Unlike [cookies], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("cookies") @ExcludeMissing fun _cookies(): JsonField<String> = cookies

        /**
         * Returns the raw JSON value of [disconnectedAccountUuids].
         *
         * Unlike [disconnectedAccountUuids], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("disconnectedAccountUuids")
        @ExcludeMissing
        fun _disconnectedAccountUuids(): JsonField<List<String>> = disconnectedAccountUuids

        /**
         * Returns the raw JSON value of [editAccount].
         *
         * Unlike [editAccount], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("editAccount")
        @ExcludeMissing
        fun _editAccount(): JsonField<Boolean> = editAccount

        /**
         * Returns the raw JSON value of [emailId].
         *
         * Unlike [emailId], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("emailId") @ExcludeMissing fun _emailId(): JsonField<String> = emailId

        /**
         * Returns the raw JSON value of [isRecruiterLogin].
         *
         * Unlike [isRecruiterLogin], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("isRecruiterLogin")
        @ExcludeMissing
        fun _isRecruiterLogin(): JsonField<Boolean> = isRecruiterLogin

        /**
         * Returns the raw JSON value of [isSalesNavActive].
         *
         * Unlike [isSalesNavActive], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("isSalesNavActive")
        @ExcludeMissing
        fun _isSalesNavActive(): JsonField<Boolean> = isSalesNavActive

        /**
         * Returns the raw JSON value of [liAtCookie].
         *
         * Unlike [liAtCookie], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("liAtCookie")
        @ExcludeMissing
        fun _liAtCookie(): JsonField<String> = liAtCookie

        /**
         * Returns the raw JSON value of [linkedinAccountUuid].
         *
         * Unlike [linkedinAccountUuid], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("linkedinAccountUuid")
        @ExcludeMissing
        fun _linkedinAccountUuid(): JsonField<String> = linkedinAccountUuid

        /**
         * Returns the raw JSON value of [nameOnLinkedinAccount].
         *
         * Unlike [nameOnLinkedinAccount], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("nameOnLinkedinAccount")
        @ExcludeMissing
        fun _nameOnLinkedinAccount(): JsonField<String> = nameOnLinkedinAccount

        /**
         * Returns the raw JSON value of [password].
         *
         * Unlike [password], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("password") @ExcludeMissing fun _password(): JsonField<String> = password

        /**
         * Returns the raw JSON value of [profilePictureUrl].
         *
         * Unlike [profilePictureUrl], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("profilePictureUrl")
        @ExcludeMissing
        fun _profilePictureUrl(): JsonField<String> = profilePictureUrl

        /**
         * Returns the raw JSON value of [profileUrl].
         *
         * Unlike [profileUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("profileUrl")
        @ExcludeMissing
        fun _profileUrl(): JsonField<String> = profileUrl

        /**
         * Returns the raw JSON value of [proxyLocation].
         *
         * Unlike [proxyLocation], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("proxyLocation")
        @ExcludeMissing
        fun _proxyLocation(): JsonField<String> = proxyLocation

        /**
         * Returns the raw JSON value of [proxyUrl].
         *
         * Unlike [proxyUrl], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("proxyUrl") @ExcludeMissing fun _proxyUrl(): JsonField<String> = proxyUrl

        /**
         * Returns the raw JSON value of [userAgent].
         *
         * Unlike [userAgent], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("userAgent") @ExcludeMissing fun _userAgent(): JsonField<String> = userAgent

        /**
         * Returns the raw JSON value of [watcherName].
         *
         * Unlike [watcherName], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("watcherName")
        @ExcludeMissing
        fun _watcherName(): JsonField<String> = watcherName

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

            private var billAccount: JsonField<Boolean> = JsonMissing.of()
            private var cookies: JsonField<String> = JsonMissing.of()
            private var disconnectedAccountUuids: JsonField<MutableList<String>>? = null
            private var editAccount: JsonField<Boolean> = JsonMissing.of()
            private var emailId: JsonField<String> = JsonMissing.of()
            private var isRecruiterLogin: JsonField<Boolean> = JsonMissing.of()
            private var isSalesNavActive: JsonField<Boolean> = JsonMissing.of()
            private var liAtCookie: JsonField<String> = JsonMissing.of()
            private var linkedinAccountUuid: JsonField<String> = JsonMissing.of()
            private var nameOnLinkedinAccount: JsonField<String> = JsonMissing.of()
            private var password: JsonField<String> = JsonMissing.of()
            private var profilePictureUrl: JsonField<String> = JsonMissing.of()
            private var profileUrl: JsonField<String> = JsonMissing.of()
            private var proxyLocation: JsonField<String> = JsonMissing.of()
            private var proxyUrl: JsonField<String> = JsonMissing.of()
            private var userAgent: JsonField<String> = JsonMissing.of()
            private var watcherName: JsonField<String> = JsonMissing.of()
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(body: Body) = apply {
                billAccount = body.billAccount
                cookies = body.cookies
                disconnectedAccountUuids = body.disconnectedAccountUuids.map { it.toMutableList() }
                editAccount = body.editAccount
                emailId = body.emailId
                isRecruiterLogin = body.isRecruiterLogin
                isSalesNavActive = body.isSalesNavActive
                liAtCookie = body.liAtCookie
                linkedinAccountUuid = body.linkedinAccountUuid
                nameOnLinkedinAccount = body.nameOnLinkedinAccount
                password = body.password
                profilePictureUrl = body.profilePictureUrl
                profileUrl = body.profileUrl
                proxyLocation = body.proxyLocation
                proxyUrl = body.proxyUrl
                userAgent = body.userAgent
                watcherName = body.watcherName
                additionalProperties = body.additionalProperties.toMutableMap()
            }

            fun billAccount(billAccount: Boolean) = billAccount(JsonField.of(billAccount))

            /**
             * Sets [Builder.billAccount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.billAccount] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun billAccount(billAccount: JsonField<Boolean>) = apply {
                this.billAccount = billAccount
            }

            fun cookies(cookies: String) = cookies(JsonField.of(cookies))

            /**
             * Sets [Builder.cookies] to an arbitrary JSON value.
             *
             * You should usually call [Builder.cookies] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun cookies(cookies: JsonField<String>) = apply { this.cookies = cookies }

            fun disconnectedAccountUuids(disconnectedAccountUuids: List<String>) =
                disconnectedAccountUuids(JsonField.of(disconnectedAccountUuids))

            /**
             * Sets [Builder.disconnectedAccountUuids] to an arbitrary JSON value.
             *
             * You should usually call [Builder.disconnectedAccountUuids] with a well-typed
             * `List<String>` value instead. This method is primarily for setting the field to an
             * undocumented or not yet supported value.
             */
            fun disconnectedAccountUuids(disconnectedAccountUuids: JsonField<List<String>>) =
                apply {
                    this.disconnectedAccountUuids =
                        disconnectedAccountUuids.map { it.toMutableList() }
                }

            /**
             * Adds a single [String] to [disconnectedAccountUuids].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addDisconnectedAccountUuid(disconnectedAccountUuid: String) = apply {
                disconnectedAccountUuids =
                    (disconnectedAccountUuids ?: JsonField.of(mutableListOf())).also {
                        checkKnown("disconnectedAccountUuids", it).add(disconnectedAccountUuid)
                    }
            }

            fun editAccount(editAccount: Boolean) = editAccount(JsonField.of(editAccount))

            /**
             * Sets [Builder.editAccount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.editAccount] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun editAccount(editAccount: JsonField<Boolean>) = apply {
                this.editAccount = editAccount
            }

            fun emailId(emailId: String) = emailId(JsonField.of(emailId))

            /**
             * Sets [Builder.emailId] to an arbitrary JSON value.
             *
             * You should usually call [Builder.emailId] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun emailId(emailId: JsonField<String>) = apply { this.emailId = emailId }

            fun isRecruiterLogin(isRecruiterLogin: Boolean) =
                isRecruiterLogin(JsonField.of(isRecruiterLogin))

            /**
             * Sets [Builder.isRecruiterLogin] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isRecruiterLogin] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isRecruiterLogin(isRecruiterLogin: JsonField<Boolean>) = apply {
                this.isRecruiterLogin = isRecruiterLogin
            }

            fun isSalesNavActive(isSalesNavActive: Boolean) =
                isSalesNavActive(JsonField.of(isSalesNavActive))

            /**
             * Sets [Builder.isSalesNavActive] to an arbitrary JSON value.
             *
             * You should usually call [Builder.isSalesNavActive] with a well-typed [Boolean] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun isSalesNavActive(isSalesNavActive: JsonField<Boolean>) = apply {
                this.isSalesNavActive = isSalesNavActive
            }

            fun liAtCookie(liAtCookie: String) = liAtCookie(JsonField.of(liAtCookie))

            /**
             * Sets [Builder.liAtCookie] to an arbitrary JSON value.
             *
             * You should usually call [Builder.liAtCookie] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun liAtCookie(liAtCookie: JsonField<String>) = apply { this.liAtCookie = liAtCookie }

            fun linkedinAccountUuid(linkedinAccountUuid: String) =
                linkedinAccountUuid(JsonField.of(linkedinAccountUuid))

            /**
             * Sets [Builder.linkedinAccountUuid] to an arbitrary JSON value.
             *
             * You should usually call [Builder.linkedinAccountUuid] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun linkedinAccountUuid(linkedinAccountUuid: JsonField<String>) = apply {
                this.linkedinAccountUuid = linkedinAccountUuid
            }

            fun nameOnLinkedinAccount(nameOnLinkedinAccount: String) =
                nameOnLinkedinAccount(JsonField.of(nameOnLinkedinAccount))

            /**
             * Sets [Builder.nameOnLinkedinAccount] to an arbitrary JSON value.
             *
             * You should usually call [Builder.nameOnLinkedinAccount] with a well-typed [String]
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun nameOnLinkedinAccount(nameOnLinkedinAccount: JsonField<String>) = apply {
                this.nameOnLinkedinAccount = nameOnLinkedinAccount
            }

            fun password(password: String) = password(JsonField.of(password))

            /**
             * Sets [Builder.password] to an arbitrary JSON value.
             *
             * You should usually call [Builder.password] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun password(password: JsonField<String>) = apply { this.password = password }

            fun profilePictureUrl(profilePictureUrl: String) =
                profilePictureUrl(JsonField.of(profilePictureUrl))

            /**
             * Sets [Builder.profilePictureUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.profilePictureUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun profilePictureUrl(profilePictureUrl: JsonField<String>) = apply {
                this.profilePictureUrl = profilePictureUrl
            }

            fun profileUrl(profileUrl: String) = profileUrl(JsonField.of(profileUrl))

            /**
             * Sets [Builder.profileUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.profileUrl] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun profileUrl(profileUrl: JsonField<String>) = apply { this.profileUrl = profileUrl }

            fun proxyLocation(proxyLocation: String) = proxyLocation(JsonField.of(proxyLocation))

            /**
             * Sets [Builder.proxyLocation] to an arbitrary JSON value.
             *
             * You should usually call [Builder.proxyLocation] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun proxyLocation(proxyLocation: JsonField<String>) = apply {
                this.proxyLocation = proxyLocation
            }

            fun proxyUrl(proxyUrl: String) = proxyUrl(JsonField.of(proxyUrl))

            /**
             * Sets [Builder.proxyUrl] to an arbitrary JSON value.
             *
             * You should usually call [Builder.proxyUrl] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun proxyUrl(proxyUrl: JsonField<String>) = apply { this.proxyUrl = proxyUrl }

            fun userAgent(userAgent: String) = userAgent(JsonField.of(userAgent))

            /**
             * Sets [Builder.userAgent] to an arbitrary JSON value.
             *
             * You should usually call [Builder.userAgent] with a well-typed [String] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun userAgent(userAgent: JsonField<String>) = apply { this.userAgent = userAgent }

            fun watcherName(watcherName: String) = watcherName(JsonField.of(watcherName))

            /**
             * Sets [Builder.watcherName] to an arbitrary JSON value.
             *
             * You should usually call [Builder.watcherName] with a well-typed [String] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun watcherName(watcherName: JsonField<String>) = apply {
                this.watcherName = watcherName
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
                    billAccount,
                    cookies,
                    (disconnectedAccountUuids ?: JsonMissing.of()).map { it.toImmutable() },
                    editAccount,
                    emailId,
                    isRecruiterLogin,
                    isSalesNavActive,
                    liAtCookie,
                    linkedinAccountUuid,
                    nameOnLinkedinAccount,
                    password,
                    profilePictureUrl,
                    profileUrl,
                    proxyLocation,
                    proxyUrl,
                    userAgent,
                    watcherName,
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

            billAccount()
            cookies()
            disconnectedAccountUuids()
            editAccount()
            emailId()
            isRecruiterLogin()
            isSalesNavActive()
            liAtCookie()
            linkedinAccountUuid()
            nameOnLinkedinAccount()
            password()
            profilePictureUrl()
            profileUrl()
            proxyLocation()
            proxyUrl()
            userAgent()
            watcherName()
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
            (if (billAccount.asKnown().isPresent) 1 else 0) +
                (if (cookies.asKnown().isPresent) 1 else 0) +
                (disconnectedAccountUuids.asKnown().getOrNull()?.size ?: 0) +
                (if (editAccount.asKnown().isPresent) 1 else 0) +
                (if (emailId.asKnown().isPresent) 1 else 0) +
                (if (isRecruiterLogin.asKnown().isPresent) 1 else 0) +
                (if (isSalesNavActive.asKnown().isPresent) 1 else 0) +
                (if (liAtCookie.asKnown().isPresent) 1 else 0) +
                (if (linkedinAccountUuid.asKnown().isPresent) 1 else 0) +
                (if (nameOnLinkedinAccount.asKnown().isPresent) 1 else 0) +
                (if (password.asKnown().isPresent) 1 else 0) +
                (if (profilePictureUrl.asKnown().isPresent) 1 else 0) +
                (if (profileUrl.asKnown().isPresent) 1 else 0) +
                (if (proxyLocation.asKnown().isPresent) 1 else 0) +
                (if (proxyUrl.asKnown().isPresent) 1 else 0) +
                (if (userAgent.asKnown().isPresent) 1 else 0) +
                (if (watcherName.asKnown().isPresent) 1 else 0)

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Body &&
                billAccount == other.billAccount &&
                cookies == other.cookies &&
                disconnectedAccountUuids == other.disconnectedAccountUuids &&
                editAccount == other.editAccount &&
                emailId == other.emailId &&
                isRecruiterLogin == other.isRecruiterLogin &&
                isSalesNavActive == other.isSalesNavActive &&
                liAtCookie == other.liAtCookie &&
                linkedinAccountUuid == other.linkedinAccountUuid &&
                nameOnLinkedinAccount == other.nameOnLinkedinAccount &&
                password == other.password &&
                profilePictureUrl == other.profilePictureUrl &&
                profileUrl == other.profileUrl &&
                proxyLocation == other.proxyLocation &&
                proxyUrl == other.proxyUrl &&
                userAgent == other.userAgent &&
                watcherName == other.watcherName &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                billAccount,
                cookies,
                disconnectedAccountUuids,
                editAccount,
                emailId,
                isRecruiterLogin,
                isSalesNavActive,
                liAtCookie,
                linkedinAccountUuid,
                nameOnLinkedinAccount,
                password,
                profilePictureUrl,
                profileUrl,
                proxyLocation,
                proxyUrl,
                userAgent,
                watcherName,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Body{billAccount=$billAccount, cookies=$cookies, disconnectedAccountUuids=$disconnectedAccountUuids, editAccount=$editAccount, emailId=$emailId, isRecruiterLogin=$isRecruiterLogin, isSalesNavActive=$isSalesNavActive, liAtCookie=$liAtCookie, linkedinAccountUuid=$linkedinAccountUuid, nameOnLinkedinAccount=$nameOnLinkedinAccount, password=$password, profilePictureUrl=$profilePictureUrl, profileUrl=$profileUrl, proxyLocation=$proxyLocation, proxyUrl=$proxyUrl, userAgent=$userAgent, watcherName=$watcherName, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinAccountCheckEmailParams &&
            body == other.body &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(body, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "LinkedinAccountCheckEmailParams{body=$body, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
