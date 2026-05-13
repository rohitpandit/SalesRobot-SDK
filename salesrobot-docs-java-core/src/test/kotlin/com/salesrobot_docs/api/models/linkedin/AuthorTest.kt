// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AuthorTest {

    @Test
    fun create() {
        val author =
            Author.builder()
                .id("id")
                .headline("headline")
                .isCompany(true)
                .name("name")
                .profilePictureUrl("profile_picture_url")
                .publicIdentifier("public_identifier")
                .build()

        assertThat(author.id()).contains("id")
        assertThat(author.headline()).contains("headline")
        assertThat(author.isCompany()).contains(true)
        assertThat(author.name()).contains("name")
        assertThat(author.profilePictureUrl()).contains("profile_picture_url")
        assertThat(author.publicIdentifier()).contains("public_identifier")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val author =
            Author.builder()
                .id("id")
                .headline("headline")
                .isCompany(true)
                .name("name")
                .profilePictureUrl("profile_picture_url")
                .publicIdentifier("public_identifier")
                .build()

        val roundtrippedAuthor =
            jsonMapper.readValue(jsonMapper.writeValueAsString(author), jacksonTypeRef<Author>())

        assertThat(roundtrippedAuthor).isEqualTo(author)
    }
}
