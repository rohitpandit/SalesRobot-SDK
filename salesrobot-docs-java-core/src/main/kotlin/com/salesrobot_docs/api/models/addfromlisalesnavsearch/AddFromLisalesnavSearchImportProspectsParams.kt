// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.addfromlisalesnavsearch

import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.models.campaigns.settings.SearchDto
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Import Prospects From LinkedIn URL */
class AddFromLisalesnavSearchImportProspectsParams
private constructor(
    private val linkedinAccountUuid: String,
    private val campaignUuid: String?,
    private val searchDto: SearchDto,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    fun campaignUuid(): Optional<String> = Optional.ofNullable(campaignUuid)

    fun searchDto(): SearchDto = searchDto

    fun _additionalBodyProperties(): Map<String, JsonValue> = searchDto._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [AddFromLisalesnavSearchImportProspectsParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * .searchDto()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AddFromLisalesnavSearchImportProspectsParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var campaignUuid: String? = null
        private var searchDto: SearchDto? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(
            addFromLisalesnavSearchImportProspectsParams:
                AddFromLisalesnavSearchImportProspectsParams
        ) = apply {
            linkedinAccountUuid = addFromLisalesnavSearchImportProspectsParams.linkedinAccountUuid
            campaignUuid = addFromLisalesnavSearchImportProspectsParams.campaignUuid
            searchDto = addFromLisalesnavSearchImportProspectsParams.searchDto
            additionalHeaders =
                addFromLisalesnavSearchImportProspectsParams.additionalHeaders.toBuilder()
            additionalQueryParams =
                addFromLisalesnavSearchImportProspectsParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        fun campaignUuid(campaignUuid: String?) = apply { this.campaignUuid = campaignUuid }

        /** Alias for calling [Builder.campaignUuid] with `campaignUuid.orElse(null)`. */
        fun campaignUuid(campaignUuid: Optional<String>) = campaignUuid(campaignUuid.getOrNull())

        fun searchDto(searchDto: SearchDto) = apply { this.searchDto = searchDto }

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
         * Returns an immutable instance of [AddFromLisalesnavSearchImportProspectsParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * .searchDto()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AddFromLisalesnavSearchImportProspectsParams =
            AddFromLisalesnavSearchImportProspectsParams(
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
                campaignUuid,
                checkRequired("searchDto", searchDto),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): SearchDto = searchDto

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("linkedinAccountUuid", linkedinAccountUuid)
                campaignUuid?.let { put("campaignUuid", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AddFromLisalesnavSearchImportProspectsParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            campaignUuid == other.campaignUuid &&
            searchDto == other.searchDto &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            linkedinAccountUuid,
            campaignUuid,
            searchDto,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "AddFromLisalesnavSearchImportProspectsParams{linkedinAccountUuid=$linkedinAccountUuid, campaignUuid=$campaignUuid, searchDto=$searchDto, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
