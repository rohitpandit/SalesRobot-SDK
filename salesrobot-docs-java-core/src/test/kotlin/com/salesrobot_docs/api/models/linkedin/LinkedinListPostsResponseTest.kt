// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class LinkedinListPostsResponseTest {

    @Test
    fun create() {
        val linkedinListPostsResponse =
            LinkedinListPostsResponse.builder()
                .data(
                    LinkedinListPostsResponse.Data.builder()
                        .cursor("cursor")
                        .addItem(
                            LinkedinListPostsResponse.Data.Item.builder()
                                .id("id")
                                .addAttachment(
                                    LinkedinListPostsResponse.Data.Item.Attachment.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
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
                                .commentCounter(0)
                                .date("date")
                                .impressionsCounter(0)
                                .isRepost(true)
                                .object_("object")
                                .parsedDatetime("parsed_datetime")
                                .permissions(
                                    Permissions.builder()
                                        .canPostComments(true)
                                        .canReact(true)
                                        .canShare(true)
                                        .build()
                                )
                                .provider("provider")
                                .reactionCounter(0)
                                .repostContent(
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
                                )
                                .repostCounter(0)
                                .repostId("repost_id")
                                .shareUrl("share_url")
                                .socialId("social_id")
                                .text("text")
                                .build()
                        )
                        .object_("object")
                        .paging(
                            LinkedinListPostsResponse.Data.Paging.builder().pageCount(0).build()
                        )
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        assertThat(linkedinListPostsResponse.data())
            .contains(
                LinkedinListPostsResponse.Data.builder()
                    .cursor("cursor")
                    .addItem(
                        LinkedinListPostsResponse.Data.Item.builder()
                            .id("id")
                            .addAttachment(
                                LinkedinListPostsResponse.Data.Item.Attachment.builder()
                                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                                    .build()
                            )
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
                            .commentCounter(0)
                            .date("date")
                            .impressionsCounter(0)
                            .isRepost(true)
                            .object_("object")
                            .parsedDatetime("parsed_datetime")
                            .permissions(
                                Permissions.builder()
                                    .canPostComments(true)
                                    .canReact(true)
                                    .canShare(true)
                                    .build()
                            )
                            .provider("provider")
                            .reactionCounter(0)
                            .repostContent(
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
                            )
                            .repostCounter(0)
                            .repostId("repost_id")
                            .shareUrl("share_url")
                            .socialId("social_id")
                            .text("text")
                            .build()
                    )
                    .object_("object")
                    .paging(LinkedinListPostsResponse.Data.Paging.builder().pageCount(0).build())
                    .build()
            )
        assertThat(linkedinListPostsResponse.message()).contains("message")
        assertThat(linkedinListPostsResponse.success()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val linkedinListPostsResponse =
            LinkedinListPostsResponse.builder()
                .data(
                    LinkedinListPostsResponse.Data.builder()
                        .cursor("cursor")
                        .addItem(
                            LinkedinListPostsResponse.Data.Item.builder()
                                .id("id")
                                .addAttachment(
                                    LinkedinListPostsResponse.Data.Item.Attachment.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                                        .build()
                                )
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
                                .commentCounter(0)
                                .date("date")
                                .impressionsCounter(0)
                                .isRepost(true)
                                .object_("object")
                                .parsedDatetime("parsed_datetime")
                                .permissions(
                                    Permissions.builder()
                                        .canPostComments(true)
                                        .canReact(true)
                                        .canShare(true)
                                        .build()
                                )
                                .provider("provider")
                                .reactionCounter(0)
                                .repostContent(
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
                                )
                                .repostCounter(0)
                                .repostId("repost_id")
                                .shareUrl("share_url")
                                .socialId("social_id")
                                .text("text")
                                .build()
                        )
                        .object_("object")
                        .paging(
                            LinkedinListPostsResponse.Data.Paging.builder().pageCount(0).build()
                        )
                        .build()
                )
                .message("message")
                .success(true)
                .build()

        val roundtrippedLinkedinListPostsResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(linkedinListPostsResponse),
                jacksonTypeRef<LinkedinListPostsResponse>(),
            )

        assertThat(roundtrippedLinkedinListPostsResponse).isEqualTo(linkedinListPostsResponse)
    }
}
