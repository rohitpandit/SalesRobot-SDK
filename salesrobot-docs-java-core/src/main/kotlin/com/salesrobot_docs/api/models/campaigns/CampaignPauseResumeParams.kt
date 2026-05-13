// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.campaigns

import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.Params
import com.salesrobot_docs.api.core.checkRequired
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.core.toImmutable
import java.util.Objects
import java.util.Optional

/** Pause/Resume Campaign */
class CampaignPauseResumeParams
private constructor(
    private val campaignUuid: String,
    private val continueStartedCampaign: Boolean,
    private val linkedinAccountUuid: String,
    private val pause: Boolean,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
    private val additionalBodyProperties: Map<String, JsonValue>,
) : Params {

    fun campaignUuid(): String = campaignUuid

    fun continueStartedCampaign(): Boolean = continueStartedCampaign

    fun linkedinAccountUuid(): String = linkedinAccountUuid

    fun pause(): Boolean = pause

    /** Additional body properties to send with the request. */
    fun _additionalBodyProperties(): Map<String, JsonValue> = additionalBodyProperties

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [CampaignPauseResumeParams].
         *
         * The following fields are required:
         * ```java
         * .campaignUuid()
         * .continueStartedCampaign()
         * .linkedinAccountUuid()
         * .pause()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [CampaignPauseResumeParams]. */
    class Builder internal constructor() {

        private var campaignUuid: String? = null
        private var continueStartedCampaign: Boolean? = null
        private var linkedinAccountUuid: String? = null
        private var pause: Boolean? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()
        private var additionalBodyProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(campaignPauseResumeParams: CampaignPauseResumeParams) = apply {
            campaignUuid = campaignPauseResumeParams.campaignUuid
            continueStartedCampaign = campaignPauseResumeParams.continueStartedCampaign
            linkedinAccountUuid = campaignPauseResumeParams.linkedinAccountUuid
            pause = campaignPauseResumeParams.pause
            additionalHeaders = campaignPauseResumeParams.additionalHeaders.toBuilder()
            additionalQueryParams = campaignPauseResumeParams.additionalQueryParams.toBuilder()
            additionalBodyProperties =
                campaignPauseResumeParams.additionalBodyProperties.toMutableMap()
        }

        fun campaignUuid(campaignUuid: String) = apply { this.campaignUuid = campaignUuid }

        fun continueStartedCampaign(continueStartedCampaign: Boolean) = apply {
            this.continueStartedCampaign = continueStartedCampaign
        }

        fun linkedinAccountUuid(linkedinAccountUuid: String) = apply {
            this.linkedinAccountUuid = linkedinAccountUuid
        }

        fun pause(pause: Boolean) = apply { this.pause = pause }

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

        fun additionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) = apply {
            this.additionalBodyProperties.clear()
            putAllAdditionalBodyProperties(additionalBodyProperties)
        }

        fun putAdditionalBodyProperty(key: String, value: JsonValue) = apply {
            additionalBodyProperties.put(key, value)
        }

        fun putAllAdditionalBodyProperties(additionalBodyProperties: Map<String, JsonValue>) =
            apply {
                this.additionalBodyProperties.putAll(additionalBodyProperties)
            }

        fun removeAdditionalBodyProperty(key: String) = apply {
            additionalBodyProperties.remove(key)
        }

        fun removeAllAdditionalBodyProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalBodyProperty)
        }

        /**
         * Returns an immutable instance of [CampaignPauseResumeParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .campaignUuid()
         * .continueStartedCampaign()
         * .linkedinAccountUuid()
         * .pause()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): CampaignPauseResumeParams =
            CampaignPauseResumeParams(
                checkRequired("campaignUuid", campaignUuid),
                checkRequired("continueStartedCampaign", continueStartedCampaign),
                checkRequired("linkedinAccountUuid", linkedinAccountUuid),
                checkRequired("pause", pause),
                additionalHeaders.build(),
                additionalQueryParams.build(),
                additionalBodyProperties.toImmutable(),
            )
    }

    fun _body(): Optional<Map<String, JsonValue>> =
        Optional.ofNullable(additionalBodyProperties.ifEmpty { null })

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                put("campaignUuid", campaignUuid)
                put("continueStartedCampaign", continueStartedCampaign.toString())
                put("linkedinAccountUuid", linkedinAccountUuid)
                put("pause", pause.toString())
                putAll(additionalQueryParams)
            }
            .build()

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is CampaignPauseResumeParams &&
            campaignUuid == other.campaignUuid &&
            continueStartedCampaign == other.continueStartedCampaign &&
            linkedinAccountUuid == other.linkedinAccountUuid &&
            pause == other.pause &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams &&
            additionalBodyProperties == other.additionalBodyProperties
    }

    override fun hashCode(): Int =
        Objects.hash(
            campaignUuid,
            continueStartedCampaign,
            linkedinAccountUuid,
            pause,
            additionalHeaders,
            additionalQueryParams,
            additionalBodyProperties,
        )

    override fun toString() =
        "CampaignPauseResumeParams{campaignUuid=$campaignUuid, continueStartedCampaign=$continueStartedCampaign, linkedinAccountUuid=$linkedinAccountUuid, pause=$pause, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams, additionalBodyProperties=$additionalBodyProperties}"
}
