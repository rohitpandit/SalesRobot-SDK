// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedinaccounts

import com.salesrobot_docs.api.core.http.QueryParams
import com.salesrobot_docs.api.models.syncedmessages.Pageable
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinAccountListParamsTest {

    @Test
    fun create() {
        LinkedinAccountListParams.builder()
            .p(Pageable.builder().page(0).size(1).addSort("string").build())
            .params(
                LinkedinAccountListParams.Params.builder()
                    .cookieExpired(true)
                    .addEmailAccountUuid("string")
                    .emailDisconnected(true)
                    .addExcludeTagList("string")
                    .addHealthStatusList(LinkedinAccountListParams.Params.HealthStatusList.HEALTHY)
                    .addLicenceStatusList(
                        LinkedinAccountListParams.Params.LicenceStatusList.TRIAL_ACTIVE
                    )
                    .addLinkedinAccountName("string")
                    .addLinkedinAccountUuid("string")
                    .maxRange(0)
                    .minRange(0)
                    .noLinkedinAccount(true)
                    .searchTerm("searchTerm")
                    .addSmartleadAccountId(0L)
                    .addTagList("string")
                    .build()
            )
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            LinkedinAccountListParams.builder()
                .p(Pageable.builder().page(0).size(1).addSort("string").build())
                .params(
                    LinkedinAccountListParams.Params.builder()
                        .cookieExpired(true)
                        .addEmailAccountUuid("string")
                        .emailDisconnected(true)
                        .addExcludeTagList("string")
                        .addHealthStatusList(
                            LinkedinAccountListParams.Params.HealthStatusList.HEALTHY
                        )
                        .addLicenceStatusList(
                            LinkedinAccountListParams.Params.LicenceStatusList.TRIAL_ACTIVE
                        )
                        .addLinkedinAccountName("string")
                        .addLinkedinAccountUuid("string")
                        .maxRange(0)
                        .minRange(0)
                        .noLinkedinAccount(true)
                        .searchTerm("searchTerm")
                        .addSmartleadAccountId(0L)
                        .addTagList("string")
                        .build()
                )
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("p[page]", "0")
                    .put("p[size]", "1")
                    .put("p[sort]", listOf("string").joinToString(","))
                    .put("params[cookieExpired]", "true")
                    .put("params[emailAccountUuids]", listOf("string").joinToString(","))
                    .put("params[emailDisconnected]", "true")
                    .put("params[excludeTagList]", listOf("string").joinToString(","))
                    .put("params[healthStatusList]", listOf("HEALTHY").joinToString(","))
                    .put("params[licenceStatusList]", listOf("TRIAL_ACTIVE").joinToString(","))
                    .put("params[linkedinAccountNames]", listOf("string").joinToString(","))
                    .put("params[linkedinAccountUuids]", listOf("string").joinToString(","))
                    .put("params[maxRange]", "0")
                    .put("params[minRange]", "0")
                    .put("params[noLinkedinAccount]", "true")
                    .put("params[searchTerm]", "searchTerm")
                    .put("params[smartleadAccountIds]", listOf("0").joinToString(","))
                    .put("params[tagList]", listOf("string").joinToString(","))
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            LinkedinAccountListParams.builder()
                .p(Pageable.builder().build())
                .params(LinkedinAccountListParams.Params.builder().build())
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }
}
