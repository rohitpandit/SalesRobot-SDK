// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.aivideopersonalization

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class AiVideoPersonalizationCreateVideoAvatarParamsTest {

    @Test
    fun create() {
        AiVideoPersonalizationCreateVideoAvatarParams.builder()
            .description("description")
            .gender("gender")
            .linkedinAccountUuid("linkedinAccountUuid")
            .name("name")
            .video("Example data")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            AiVideoPersonalizationCreateVideoAvatarParams.builder()
                .description("description")
                .gender("gender")
                .linkedinAccountUuid("linkedinAccountUuid")
                .name("name")
                .video("Example data")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("description", "description")
                    .put("gender", "gender")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .put("name", "name")
                    .build()
            )
    }

    @Test
    fun body() {
        val params =
            AiVideoPersonalizationCreateVideoAvatarParams.builder()
                .description("description")
                .gender("gender")
                .linkedinAccountUuid("linkedinAccountUuid")
                .name("name")
                .video("Example data")
                .build()

        val body = params._body()

        assertThat(body.video()).isEqualTo("Example data")
    }
}
