// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.blacklist.BlacklistCopyFromAccountParams
import com.salesrobot_docs.api.models.blacklist.BlacklistUpdateParams
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class BlacklistServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun update() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val blacklistServiceAsync = client.blacklist()

        val baseApiResponseDtoStringFuture =
            blacklistServiceAsync.update(
                BlacklistUpdateParams.builder()
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .addCompanyName("string")
                    .addEmail("string")
                    .addProfileUrl("string")
                    .addRemovedEmail("string")
                    .tag("tag")
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }

    @Disabled("Mock server tests are disabled")
    @Test
    fun copyFromAccount() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val blacklistServiceAsync = client.blacklist()

        val baseApiResponseDtoStringFuture =
            blacklistServiceAsync.copyFromAccount(
                BlacklistCopyFromAccountParams.builder()
                    .copyFromAccount("copyFromAccount")
                    .linkedinAccountUuid("linkedinAccountUuid")
                    .build()
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
