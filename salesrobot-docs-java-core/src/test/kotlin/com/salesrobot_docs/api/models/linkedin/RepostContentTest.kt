// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepostContentTest {

    @Test
    fun create() {
        val repostContent =
            RepostContent.builder()
                .id("id")
                .author(
                    Author.builder()
                        .id("id")
                        .headline("headline")
                        .isCompany(true)
                        .name("name")
                        .profilePictureUrl("profile_picture_url")
                        .publicIdentifier("public_identifier")
                        .build()
                )
                .date("date")
                .parsedDatetime("parsed_datetime")
                .text("text")
                .build()

        assertThat(repostContent.id()).contains("id")
        assertThat(repostContent.author())
            .contains(
                Author.builder()
                    .id("id")
                    .headline("headline")
                    .isCompany(true)
                    .name("name")
                    .profilePictureUrl("profile_picture_url")
                    .publicIdentifier("public_identifier")
                    .build()
            )
        assertThat(repostContent.date()).contains("date")
        assertThat(repostContent.parsedDatetime()).contains("parsed_datetime")
        assertThat(repostContent.text()).contains("text")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val repostContent =
            RepostContent.builder()
                .id("id")
                .author(
                    Author.builder()
                        .id("id")
                        .headline("headline")
                        .isCompany(true)
                        .name("name")
                        .profilePictureUrl("profile_picture_url")
                        .publicIdentifier("public_identifier")
                        .build()
                )
                .date("date")
                .parsedDatetime("parsed_datetime")
                .text("text")
                .build()

        val roundtrippedRepostContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(repostContent),
                jacksonTypeRef<RepostContent>(),
            )

        assertThat(roundtrippedRepostContent).isEqualTo(repostContent)
    }
}
