// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import com.fasterxml.jackson.annotation.JsonCreator
import com.salesrobot_docs.api.core.Enum
import com.salesrobot_docs.api.core.JsonField
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.core.toImmutable
import com.salesrobot_docs.api.errors.SalesrobotDocsInvalidDataException
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Get All LinkedIn Accounts */
class LinkedinAccountListParams
private constructor(
    private val p: Pageable,
    private val params: Params,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun p(): Pageable = p

    fun params(): Params = params

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [LinkedinAccountListParams].
         *
         * The following fields are required:
         * ```java
         * .p()
         * .params()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [LinkedinAccountListParams]. */
    class Builder internal constructor() {

        private var p: Pageable? = null
        private var params: Params? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(linkedinAccountListParams: LinkedinAccountListParams) = apply {
            p = linkedinAccountListParams.p
            params = linkedinAccountListParams.params
            additionalHeaders = linkedinAccountListParams.additionalHeaders.toBuilder()
            additionalQueryParams = linkedinAccountListParams.additionalQueryParams.toBuilder()
        }

        fun p(p: Pageable) = apply { this.p = p }

        fun params(params: Params) = apply { this.params = params }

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
         * Returns an immutable instance of [LinkedinAccountListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .p()
         * .params()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): LinkedinAccountListParams =
            LinkedinAccountListParams(
                checkRequired("p", p),
                checkRequired("params", params),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                p.page().ifPresent { put("p[page]", it.toString()) }
                p.size().ifPresent { put("p[size]", it.toString()) }
                p.sort().ifPresent { put("p[sort]", it.joinToString(",")) }
                p._additionalProperties().forEach { (key, value) -> put(key, value) }
                params.cookieExpired().ifPresent { put("params[cookieExpired]", it.toString()) }
                params.emailAccountUuids().ifPresent {
                    put("params[emailAccountUuids]", it.joinToString(","))
                }
                params.emailDisconnected().ifPresent {
                    put("params[emailDisconnected]", it.toString())
                }
                params.excludeTagList().ifPresent {
                    put("params[excludeTagList]", it.joinToString(","))
                }
                params.healthStatusList().ifPresent {
                    put("params[healthStatusList]", it.joinToString(",") { it.toString() })
                }
                params.licenceStatusList().ifPresent {
                    put("params[licenceStatusList]", it.joinToString(",") { it.toString() })
                }
                params.linkedinAccountNames().ifPresent {
                    put("params[linkedinAccountNames]", it.joinToString(","))
                }
                params.linkedinAccountUuids().ifPresent {
                    put("params[linkedinAccountUuids]", it.joinToString(","))
                }
                params.maxRange().ifPresent { put("params[maxRange]", it.toString()) }
                params.minRange().ifPresent { put("params[minRange]", it.toString()) }
                params.noLinkedinAccount().ifPresent {
                    put("params[noLinkedinAccount]", it.toString())
                }
                params.searchTerm().ifPresent { put("params[searchTerm]", it) }
                params.smartleadAccountIds().ifPresent {
                    put("params[smartleadAccountIds]", it.joinToString(",") { it.toString() })
                }
                params.tagList().ifPresent { put("params[tagList]", it.joinToString(",")) }
                params._additionalProperties().keys().forEach { key ->
                    params._additionalProperties().values(key).forEach { value ->
                        put("params[$key]", value)
                    }
                }
                putAll(additionalQueryParams)
            }
            .build()

    class Params
    private constructor(
        private val cookieExpired: Boolean?,
        private val emailAccountUuids: List<String>?,
        private val emailDisconnected: Boolean?,
        private val excludeTagList: List<String>?,
        private val healthStatusList: List<HealthStatusList>?,
        private val licenceStatusList: List<LicenceStatusList>?,
        private val linkedinAccountNames: List<String>?,
        private val linkedinAccountUuids: List<String>?,
        private val maxRange: Int?,
        private val minRange: Int?,
        private val noLinkedinAccount: Boolean?,
        private val searchTerm: String?,
        private val smartleadAccountIds: List<Long>?,
        private val tagList: List<String>?,
        private val additionalProperties: QueryParams,
    ) {

        fun cookieExpired(): Optional<Boolean> = Optional.ofNullable(cookieExpired)

        fun emailAccountUuids(): Optional<List<String>> = Optional.ofNullable(emailAccountUuids)

        fun emailDisconnected(): Optional<Boolean> = Optional.ofNullable(emailDisconnected)

        fun excludeTagList(): Optional<List<String>> = Optional.ofNullable(excludeTagList)

        fun healthStatusList(): Optional<List<HealthStatusList>> =
            Optional.ofNullable(healthStatusList)

        fun licenceStatusList(): Optional<List<LicenceStatusList>> =
            Optional.ofNullable(licenceStatusList)

        fun linkedinAccountNames(): Optional<List<String>> =
            Optional.ofNullable(linkedinAccountNames)

        fun linkedinAccountUuids(): Optional<List<String>> =
            Optional.ofNullable(linkedinAccountUuids)

        fun maxRange(): Optional<Int> = Optional.ofNullable(maxRange)

        fun minRange(): Optional<Int> = Optional.ofNullable(minRange)

        fun noLinkedinAccount(): Optional<Boolean> = Optional.ofNullable(noLinkedinAccount)

        fun searchTerm(): Optional<String> = Optional.ofNullable(searchTerm)

        fun smartleadAccountIds(): Optional<List<Long>> = Optional.ofNullable(smartleadAccountIds)

        fun tagList(): Optional<List<String>> = Optional.ofNullable(tagList)

        /** Query params to send with the request. */
        fun _additionalProperties(): QueryParams = additionalProperties

        fun toBuilder() = Builder().from(this)

        companion object {

            /** Returns a mutable builder for constructing an instance of [Params]. */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Params]. */
        class Builder internal constructor() {

            private var cookieExpired: Boolean? = null
            private var emailAccountUuids: MutableList<String>? = null
            private var emailDisconnected: Boolean? = null
            private var excludeTagList: MutableList<String>? = null
            private var healthStatusList: MutableList<HealthStatusList>? = null
            private var licenceStatusList: MutableList<LicenceStatusList>? = null
            private var linkedinAccountNames: MutableList<String>? = null
            private var linkedinAccountUuids: MutableList<String>? = null
            private var maxRange: Int? = null
            private var minRange: Int? = null
            private var noLinkedinAccount: Boolean? = null
            private var searchTerm: String? = null
            private var smartleadAccountIds: MutableList<Long>? = null
            private var tagList: MutableList<String>? = null
            private var additionalProperties: QueryParams.Builder = QueryParams.builder()

            @JvmSynthetic
            internal fun from(params: Params) = apply {
                cookieExpired = params.cookieExpired
                emailAccountUuids = params.emailAccountUuids?.toMutableList()
                emailDisconnected = params.emailDisconnected
                excludeTagList = params.excludeTagList?.toMutableList()
                healthStatusList = params.healthStatusList?.toMutableList()
                licenceStatusList = params.licenceStatusList?.toMutableList()
                linkedinAccountNames = params.linkedinAccountNames?.toMutableList()
                linkedinAccountUuids = params.linkedinAccountUuids?.toMutableList()
                maxRange = params.maxRange
                minRange = params.minRange
                noLinkedinAccount = params.noLinkedinAccount
                searchTerm = params.searchTerm
                smartleadAccountIds = params.smartleadAccountIds?.toMutableList()
                tagList = params.tagList?.toMutableList()
                additionalProperties = params.additionalProperties.toBuilder()
            }

            fun cookieExpired(cookieExpired: Boolean?) = apply {
                this.cookieExpired = cookieExpired
            }

            /**
             * Alias for [Builder.cookieExpired].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun cookieExpired(cookieExpired: Boolean) = cookieExpired(cookieExpired as Boolean?)

            /** Alias for calling [Builder.cookieExpired] with `cookieExpired.orElse(null)`. */
            fun cookieExpired(cookieExpired: Optional<Boolean>) =
                cookieExpired(cookieExpired.getOrNull())

            fun emailAccountUuids(emailAccountUuids: List<String>?) = apply {
                this.emailAccountUuids = emailAccountUuids?.toMutableList()
            }

            /**
             * Alias for calling [Builder.emailAccountUuids] with `emailAccountUuids.orElse(null)`.
             */
            fun emailAccountUuids(emailAccountUuids: Optional<List<String>>) =
                emailAccountUuids(emailAccountUuids.getOrNull())

            /**
             * Adds a single [String] to [emailAccountUuids].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addEmailAccountUuid(emailAccountUuid: String) = apply {
                emailAccountUuids =
                    (emailAccountUuids ?: mutableListOf()).apply { add(emailAccountUuid) }
            }

            fun emailDisconnected(emailDisconnected: Boolean?) = apply {
                this.emailDisconnected = emailDisconnected
            }

            /**
             * Alias for [Builder.emailDisconnected].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun emailDisconnected(emailDisconnected: Boolean) =
                emailDisconnected(emailDisconnected as Boolean?)

            /**
             * Alias for calling [Builder.emailDisconnected] with `emailDisconnected.orElse(null)`.
             */
            fun emailDisconnected(emailDisconnected: Optional<Boolean>) =
                emailDisconnected(emailDisconnected.getOrNull())

            fun excludeTagList(excludeTagList: List<String>?) = apply {
                this.excludeTagList = excludeTagList?.toMutableList()
            }

            /** Alias for calling [Builder.excludeTagList] with `excludeTagList.orElse(null)`. */
            fun excludeTagList(excludeTagList: Optional<List<String>>) =
                excludeTagList(excludeTagList.getOrNull())

            /**
             * Adds a single [String] to [Builder.excludeTagList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addExcludeTagList(excludeTagList: String) = apply {
                this.excludeTagList =
                    (this.excludeTagList ?: mutableListOf()).apply { add(excludeTagList) }
            }

            fun healthStatusList(healthStatusList: List<HealthStatusList>?) = apply {
                this.healthStatusList = healthStatusList?.toMutableList()
            }

            /**
             * Alias for calling [Builder.healthStatusList] with `healthStatusList.orElse(null)`.
             */
            fun healthStatusList(healthStatusList: Optional<List<HealthStatusList>>) =
                healthStatusList(healthStatusList.getOrNull())

            /**
             * Adds a single [HealthStatusList] to [Builder.healthStatusList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addHealthStatusList(healthStatusList: HealthStatusList) = apply {
                this.healthStatusList =
                    (this.healthStatusList ?: mutableListOf()).apply { add(healthStatusList) }
            }

            fun licenceStatusList(licenceStatusList: List<LicenceStatusList>?) = apply {
                this.licenceStatusList = licenceStatusList?.toMutableList()
            }

            /**
             * Alias for calling [Builder.licenceStatusList] with `licenceStatusList.orElse(null)`.
             */
            fun licenceStatusList(licenceStatusList: Optional<List<LicenceStatusList>>) =
                licenceStatusList(licenceStatusList.getOrNull())

            /**
             * Adds a single [LicenceStatusList] to [Builder.licenceStatusList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLicenceStatusList(licenceStatusList: LicenceStatusList) = apply {
                this.licenceStatusList =
                    (this.licenceStatusList ?: mutableListOf()).apply { add(licenceStatusList) }
            }

            fun linkedinAccountNames(linkedinAccountNames: List<String>?) = apply {
                this.linkedinAccountNames = linkedinAccountNames?.toMutableList()
            }

            /**
             * Alias for calling [Builder.linkedinAccountNames] with
             * `linkedinAccountNames.orElse(null)`.
             */
            fun linkedinAccountNames(linkedinAccountNames: Optional<List<String>>) =
                linkedinAccountNames(linkedinAccountNames.getOrNull())

            /**
             * Adds a single [String] to [linkedinAccountNames].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLinkedinAccountName(linkedinAccountName: String) = apply {
                linkedinAccountNames =
                    (linkedinAccountNames ?: mutableListOf()).apply { add(linkedinAccountName) }
            }

            fun linkedinAccountUuids(linkedinAccountUuids: List<String>?) = apply {
                this.linkedinAccountUuids = linkedinAccountUuids?.toMutableList()
            }

            /**
             * Alias for calling [Builder.linkedinAccountUuids] with
             * `linkedinAccountUuids.orElse(null)`.
             */
            fun linkedinAccountUuids(linkedinAccountUuids: Optional<List<String>>) =
                linkedinAccountUuids(linkedinAccountUuids.getOrNull())

            /**
             * Adds a single [String] to [linkedinAccountUuids].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addLinkedinAccountUuid(linkedinAccountUuid: String) = apply {
                linkedinAccountUuids =
                    (linkedinAccountUuids ?: mutableListOf()).apply { add(linkedinAccountUuid) }
            }

            fun maxRange(maxRange: Int?) = apply { this.maxRange = maxRange }

            /**
             * Alias for [Builder.maxRange].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun maxRange(maxRange: Int) = maxRange(maxRange as Int?)

            /** Alias for calling [Builder.maxRange] with `maxRange.orElse(null)`. */
            fun maxRange(maxRange: Optional<Int>) = maxRange(maxRange.getOrNull())

            fun minRange(minRange: Int?) = apply { this.minRange = minRange }

            /**
             * Alias for [Builder.minRange].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun minRange(minRange: Int) = minRange(minRange as Int?)

            /** Alias for calling [Builder.minRange] with `minRange.orElse(null)`. */
            fun minRange(minRange: Optional<Int>) = minRange(minRange.getOrNull())

            fun noLinkedinAccount(noLinkedinAccount: Boolean?) = apply {
                this.noLinkedinAccount = noLinkedinAccount
            }

            /**
             * Alias for [Builder.noLinkedinAccount].
             *
             * This unboxed primitive overload exists for backwards compatibility.
             */
            fun noLinkedinAccount(noLinkedinAccount: Boolean) =
                noLinkedinAccount(noLinkedinAccount as Boolean?)

            /**
             * Alias for calling [Builder.noLinkedinAccount] with `noLinkedinAccount.orElse(null)`.
             */
            fun noLinkedinAccount(noLinkedinAccount: Optional<Boolean>) =
                noLinkedinAccount(noLinkedinAccount.getOrNull())

            fun searchTerm(searchTerm: String?) = apply { this.searchTerm = searchTerm }

            /** Alias for calling [Builder.searchTerm] with `searchTerm.orElse(null)`. */
            fun searchTerm(searchTerm: Optional<String>) = searchTerm(searchTerm.getOrNull())

            fun smartleadAccountIds(smartleadAccountIds: List<Long>?) = apply {
                this.smartleadAccountIds = smartleadAccountIds?.toMutableList()
            }

            /**
             * Alias for calling [Builder.smartleadAccountIds] with
             * `smartleadAccountIds.orElse(null)`.
             */
            fun smartleadAccountIds(smartleadAccountIds: Optional<List<Long>>) =
                smartleadAccountIds(smartleadAccountIds.getOrNull())

            /**
             * Adds a single [Long] to [smartleadAccountIds].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addSmartleadAccountId(smartleadAccountId: Long) = apply {
                smartleadAccountIds =
                    (smartleadAccountIds ?: mutableListOf()).apply { add(smartleadAccountId) }
            }

            fun tagList(tagList: List<String>?) = apply { this.tagList = tagList?.toMutableList() }

            /** Alias for calling [Builder.tagList] with `tagList.orElse(null)`. */
            fun tagList(tagList: Optional<List<String>>) = tagList(tagList.getOrNull())

            /**
             * Adds a single [String] to [Builder.tagList].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addTagList(tagList: String) = apply {
                this.tagList = (this.tagList ?: mutableListOf()).apply { add(tagList) }
            }

            fun additionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun additionalProperties(additionalProperties: Map<String, Iterable<String>>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: String) = apply {
                additionalProperties.put(key, value)
            }

            fun putAdditionalProperties(key: String, values: Iterable<String>) = apply {
                additionalProperties.put(key, values)
            }

            fun putAllAdditionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, Iterable<String>>) =
                apply {
                    this.additionalProperties.putAll(additionalProperties)
                }

            fun replaceAdditionalProperties(key: String, value: String) = apply {
                additionalProperties.replace(key, value)
            }

            fun replaceAdditionalProperties(key: String, values: Iterable<String>) = apply {
                additionalProperties.replace(key, values)
            }

            fun replaceAllAdditionalProperties(additionalProperties: QueryParams) = apply {
                this.additionalProperties.replaceAll(additionalProperties)
            }

            fun replaceAllAdditionalProperties(
                additionalProperties: Map<String, Iterable<String>>
            ) = apply { this.additionalProperties.replaceAll(additionalProperties) }

            fun removeAdditionalProperties(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                additionalProperties.removeAll(keys)
            }

            /**
             * Returns an immutable instance of [Params].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             */
            fun build(): Params =
                Params(
                    cookieExpired,
                    emailAccountUuids?.toImmutable(),
                    emailDisconnected,
                    excludeTagList?.toImmutable(),
                    healthStatusList?.toImmutable(),
                    licenceStatusList?.toImmutable(),
                    linkedinAccountNames?.toImmutable(),
                    linkedinAccountUuids?.toImmutable(),
                    maxRange,
                    minRange,
                    noLinkedinAccount,
                    searchTerm,
                    smartleadAccountIds?.toImmutable(),
                    tagList?.toImmutable(),
                    additionalProperties.build(),
                )
        }

        class HealthStatusList
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val HEALTHY = of("HEALTHY")

                @JvmField val TEMPORARY_RESTRICTION = of("TEMPORARY_RESTRICTION")

                @JvmField val PERMANENT_RESTRICTION = of("PERMANENT_RESTRICTION")

                @JvmField val PROXY_EXPIRED = of("PROXY_EXPIRED")

                @JvmField val DISCONNECTED = of("DISCONNECTED")

                @JvmStatic fun of(value: String) = HealthStatusList(JsonField.of(value))
            }

            /** An enum containing [HealthStatusList]'s known values. */
            enum class Known {
                HEALTHY,
                TEMPORARY_RESTRICTION,
                PERMANENT_RESTRICTION,
                PROXY_EXPIRED,
                DISCONNECTED,
            }

            /**
             * An enum containing [HealthStatusList]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [HealthStatusList] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                HEALTHY,
                TEMPORARY_RESTRICTION,
                PERMANENT_RESTRICTION,
                PROXY_EXPIRED,
                DISCONNECTED,
                /**
                 * An enum member indicating that [HealthStatusList] was instantiated with an
                 * unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    HEALTHY -> Value.HEALTHY
                    TEMPORARY_RESTRICTION -> Value.TEMPORARY_RESTRICTION
                    PERMANENT_RESTRICTION -> Value.PERMANENT_RESTRICTION
                    PROXY_EXPIRED -> Value.PROXY_EXPIRED
                    DISCONNECTED -> Value.DISCONNECTED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    HEALTHY -> Known.HEALTHY
                    TEMPORARY_RESTRICTION -> Known.TEMPORARY_RESTRICTION
                    PERMANENT_RESTRICTION -> Known.PERMANENT_RESTRICTION
                    PROXY_EXPIRED -> Known.PROXY_EXPIRED
                    DISCONNECTED -> Known.DISCONNECTED
                    else ->
                        throw SalesrobotDocsInvalidDataException("Unknown HealthStatusList: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value does not
             *   have the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): HealthStatusList = apply {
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

                return other is HealthStatusList && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        class LicenceStatusList
        @JsonCreator
        private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val TRIAL_ACTIVE = of("TRIAL_ACTIVE")

                @JvmField val TRIAL_EXPIRED = of("TRIAL_EXPIRED")

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val CANCELLED = of("CANCELLED")

                @JvmField val PAUSED = of("PAUSED")

                @JvmStatic fun of(value: String) = LicenceStatusList(JsonField.of(value))
            }

            /** An enum containing [LicenceStatusList]'s known values. */
            enum class Known {
                TRIAL_ACTIVE,
                TRIAL_EXPIRED,
                ACTIVE,
                CANCELLED,
                PAUSED,
            }

            /**
             * An enum containing [LicenceStatusList]'s known values, as well as an [_UNKNOWN]
             * member.
             *
             * An instance of [LicenceStatusList] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                TRIAL_ACTIVE,
                TRIAL_EXPIRED,
                ACTIVE,
                CANCELLED,
                PAUSED,
                /**
                 * An enum member indicating that [LicenceStatusList] was instantiated with an
                 * unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    TRIAL_ACTIVE -> Value.TRIAL_ACTIVE
                    TRIAL_EXPIRED -> Value.TRIAL_EXPIRED
                    ACTIVE -> Value.ACTIVE
                    CANCELLED -> Value.CANCELLED
                    PAUSED -> Value.PAUSED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value is a not a
             *   known member.
             */
            fun known(): Known =
                when (this) {
                    TRIAL_ACTIVE -> Known.TRIAL_ACTIVE
                    TRIAL_EXPIRED -> Known.TRIAL_EXPIRED
                    ACTIVE -> Known.ACTIVE
                    CANCELLED -> Known.CANCELLED
                    PAUSED -> Known.PAUSED
                    else ->
                        throw SalesrobotDocsInvalidDataException(
                            "Unknown LicenceStatusList: $value"
                        )
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws SalesrobotDocsInvalidDataException if this class instance's value does not
             *   have the expected primitive type.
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
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws SalesrobotDocsInvalidDataException if any value type in this object doesn't
             *   match its expected type.
             */
            fun validate(): LicenceStatusList = apply {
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

                return other is LicenceStatusList && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Params &&
                cookieExpired == other.cookieExpired &&
                emailAccountUuids == other.emailAccountUuids &&
                emailDisconnected == other.emailDisconnected &&
                excludeTagList == other.excludeTagList &&
                healthStatusList == other.healthStatusList &&
                licenceStatusList == other.licenceStatusList &&
                linkedinAccountNames == other.linkedinAccountNames &&
                linkedinAccountUuids == other.linkedinAccountUuids &&
                maxRange == other.maxRange &&
                minRange == other.minRange &&
                noLinkedinAccount == other.noLinkedinAccount &&
                searchTerm == other.searchTerm &&
                smartleadAccountIds == other.smartleadAccountIds &&
                tagList == other.tagList &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                cookieExpired,
                emailAccountUuids,
                emailDisconnected,
                excludeTagList,
                healthStatusList,
                licenceStatusList,
                linkedinAccountNames,
                linkedinAccountUuids,
                maxRange,
                minRange,
                noLinkedinAccount,
                searchTerm,
                smartleadAccountIds,
                tagList,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Params{cookieExpired=$cookieExpired, emailAccountUuids=$emailAccountUuids, emailDisconnected=$emailDisconnected, excludeTagList=$excludeTagList, healthStatusList=$healthStatusList, licenceStatusList=$licenceStatusList, linkedinAccountNames=$linkedinAccountNames, linkedinAccountUuids=$linkedinAccountUuids, maxRange=$maxRange, minRange=$minRange, noLinkedinAccount=$noLinkedinAccount, searchTerm=$searchTerm, smartleadAccountIds=$smartleadAccountIds, tagList=$tagList, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is LinkedinAccountListParams &&
            p == other.p &&
            params == other.params &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int = Objects.hash(p, params, additionalHeaders, additionalQueryParams)

    override fun toString() =
        "LinkedinAccountListParams{p=$p, params=$params, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
