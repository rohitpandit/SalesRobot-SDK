// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.addfromcsv

import com.salesrobot_docs.api.core.http.QueryParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AddFromCsvImportParamsTest {

    @Test
    fun create() {
        AddFromCsvImportParams.builder()
            .campaignUuid("campaignUuid")
            .linkedinAccountUuid("linkedinAccountUuid")
            .campaignFamily(AddFromCsvImportParams.CampaignFamily.HYBRID)
            .collectContactInfo(true)
            .dontAddIfInAnotherLinkedinAccountForMyUser(true)
            .enrichData(true)
            .groupMessageUrl("groupMessageUrl")
            .name("name")
            .newTags("newTags")
            .addProspectData(
                AddFromCsvImportParams.ProspectData.builder()
                    .name("name")
                    .originalName("originalName")
                    .addValue("string")
                    .build()
            )
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AddFromCsvImportParams.builder()
                .campaignUuid("campaignUuid")
                .linkedinAccountUuid("linkedinAccountUuid")
                .campaignFamily(AddFromCsvImportParams.CampaignFamily.HYBRID)
                .collectContactInfo(true)
                .dontAddIfInAnotherLinkedinAccountForMyUser(true)
                .enrichData(true)
                .groupMessageUrl("groupMessageUrl")
                .name("name")
                .newTags("newTags")
                .addProspectData(
                    AddFromCsvImportParams.ProspectData.builder()
                        .name("name")
                        .originalName("originalName")
                        .addValue("string")
                        .build()
                )
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("campaignUuid", "campaignUuid")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            AddFromCsvImportParams.builder()
                .campaignUuid("campaignUuid")
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("campaignUuid", "campaignUuid")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .build()
            )
    }

    @Test
    fun body() {
        val params =
            AddFromCsvImportParams.builder()
                .campaignUuid("campaignUuid")
                .linkedinAccountUuid("linkedinAccountUuid")
                .campaignFamily(AddFromCsvImportParams.CampaignFamily.HYBRID)
                .collectContactInfo(true)
                .dontAddIfInAnotherLinkedinAccountForMyUser(true)
                .enrichData(true)
                .groupMessageUrl("groupMessageUrl")
                .name("name")
                .newTags("newTags")
                .addProspectData(
                    AddFromCsvImportParams.ProspectData.builder()
                        .name("name")
                        .originalName("originalName")
                        .addValue("string")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.campaignFamily()).contains(AddFromCsvImportParams.CampaignFamily.HYBRID)
        assertThat(body.collectContactInfo()).contains(true)
        assertThat(body.dontAddIfInAnotherLinkedinAccountForMyUser()).contains(true)
        assertThat(body.enrichData()).contains(true)
        assertThat(body.groupMessageUrl()).contains("groupMessageUrl")
        assertThat(body.name()).contains("name")
        assertThat(body.newTags()).contains("newTags")
        assertThat(body.prospectData().getOrNull())
            .containsExactly(
                AddFromCsvImportParams.ProspectData.builder()
                    .name("name")
                    .originalName("originalName")
                    .addValue("string")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            AddFromCsvImportParams.builder()
                .campaignUuid("campaignUuid")
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val body = params._body()
    }
}
