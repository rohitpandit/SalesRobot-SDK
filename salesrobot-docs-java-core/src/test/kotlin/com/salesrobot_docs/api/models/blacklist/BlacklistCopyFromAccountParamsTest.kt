// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.blacklist

import com.salesrobot_docs.api.core.http.QueryParams
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BlacklistCopyFromAccountParamsTest {

    @Test
    fun create() {
        BlacklistCopyFromAccountParams.builder()
            .copyFromAccount("copyFromAccount")
            .linkedinAccountUuid("linkedinAccountUuid")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            BlacklistCopyFromAccountParams.builder()
                .copyFromAccount("copyFromAccount")
                .linkedinAccountUuid("linkedinAccountUuid")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("copyFromAccount", "copyFromAccount")
                    .put("linkedinAccountUuid", "linkedinAccountUuid")
                    .build()
            )
    }
}
