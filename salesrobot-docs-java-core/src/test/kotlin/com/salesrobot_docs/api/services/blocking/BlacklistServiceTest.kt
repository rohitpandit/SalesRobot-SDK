// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.blacklist.BlacklistCopyFromAccountParams
import com.salesrobot_docs.api.models.blacklist.BlacklistUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class BlacklistServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val blacklistService = client.blacklist()

        val baseApiResponseDtoString =
            blacklistService.update(
                BlacklistUpdateParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .addCompanyName("string")
                    .addEmail("string")
                    .addProfileUrl("string")
                    .addRemovedEmail("string")
                    .tag("tag")
                    .build()
            )

        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun copyFromAccount() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val blacklistService = client.blacklist()

        val baseApiResponseDtoString =
            blacklistService.copyFromAccount(
                BlacklistCopyFromAccountParams.builder()
                    .copyFromAccount("copyFromAccount")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        baseApiResponseDtoString.validate()
    }
}
