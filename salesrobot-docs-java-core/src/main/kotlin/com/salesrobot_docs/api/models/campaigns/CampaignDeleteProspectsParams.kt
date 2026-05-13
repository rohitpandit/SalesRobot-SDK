// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import java.util.Objects

/** Delete Prospects */
class CampaignDeleteProspectsParams
private constructor(
    private val linkedinAccountUuid: String,
    private val campaignUpdateProspectParams: CampaignUpdateProspectParams,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    fun campaignUpdateProspectParams(): CampaignUpdateProspectParams = campaignUpdateProspectParams

    fun _additionalBodyProperties(): Map<String, JsonValue> =
        campaignUpdateProspectParams._additionalProperties()

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [CampaignDeleteProspectsParams].
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * .campaignUpdateProspectParams()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignDeleteProspectsParams]. */
    class Builder internal constructor() {

        private var linkedinAccountUuid: String? = null
        private var campaignUpdateProspectParams: CampaignUpdateProspectParams? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(campaignDeleteProspectsParams: CampaignDeleteProspectsParams) = apply {
            linkedinAccountUuid = campaignDeleteProspectsParams.linkedinAccountUuid
            campaignUpdateProspectParams =
                campaignDeleteProspectsParams.campaignUpdateProspectParams
            additionalHeaders = campaignDeleteProspectsParams.additionalHeaders.toBuilder()
            additionalQueryParams = campaignDeleteProspectsParams.additionalQueryParams.toBuilder()
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        fun campaignUpdateProspectParams(
            campaignUpdateProspectParams: CampaignUpdateProspectParams
        ) = apply { this.campaignUpdateProspectParams = campaignUpdateProspectParams }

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
         * Returns an immutable instance of [CampaignDeleteProspectsParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .linkedinAccountUuid()
         * .campaignUpdateProspectParams()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CampaignDeleteProspectsParams =
            CampaignDeleteProspectsParams(
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
                checkRequired("campaignUpdateProspectParams", campaignUpdateProspectParams),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _body(): CampaignUpdateProspectParams = campaignUpdateProspectParams

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("linkedinAccountUuid", linkedinAccountUuid)
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignDeleteProspectsParams &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            campaignUpdateProspectParams == other.campaignUpdateProspectParams &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            linkedinAccountUuid,
            campaignUpdateProspectParams,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "CampaignDeleteProspectsParams{linkedinAccountUuid=$linkedinAccountUuid, campaignUpdateProspectParams=$campaignUpdateProspectParams, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
