// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.proguard

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.core.jsonMapper
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import kotlin.reflect.full.memberFunctions
import kotlin.reflect.jvm.javaMethod
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProGuardCompatibilityTest {

    companion object {

        @JvmStatic
        fun main(args: Array<String>) {
            // To debug that we're using the right JAR.
            val jarPath = this::class.java.getProtectionDomain().codeSource.location
            println("JAR being used: $jarPath")

            // We have to manually run the test methods instead of using the JUnit runner because it
            // seems impossible to get working with R8.
            val test = ProGuardCompatibilityTest()
            test::class
                .memberFunctions
                .asSequence()
                .filter { function ->
                    function.javaMethod?.isAnnotationPresent(Test::class.java) == true
                }
                .forEach { it.call(test) }
        }
    }

    @Test
    fun proguardRules() {
        val rulesFile =
            javaClass.classLoader.getResourceAsStream(
                "META-INF/proguard/salesrobot-docs-java-core.pro"
            )

        assertThat(rulesFile).isNotNull()
    }

    @Test
    fun client() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()

        assertThat(client).isNotNull()
        assertThat(client.updateSingleProspect()).isNotNull()
        assertThat(client.syncedMessages()).isNotNull()
        assertThat(client.start()).isNotNull()
        assertThat(client.settings()).isNotNull()
        assertThat(client.sequence()).isNotNull()
        assertThat(client.sendAMessage()).isNotNull()
        assertThat(client.schedule()).isNotNull()
        assertThat(client.messageTags()).isNotNull()
        assertThat(client.linkedin()).isNotNull()
        assertThat(client.blacklist()).isNotNull()
        assertThat(client.aiVoicePersonalization()).isNotNull()
        assertThat(client.aiVideoPersonalization()).isNotNull()
        assertThat(client.addSingleProspect()).isNotNull()
        assertThat(client.addFromLisalesnavSearch()).isNotNull()
        assertThat(client.addFromCsv()).isNotNull()
        assertThat(client.campaignTimeWiseStats()).isNotNull()
        assertThat(client.deleteSingleProspect()).isNotNull()
        assertThat(client.linkedinAccounts()).isNotNull()
        assertThat(client.campaigns()).isNotNull()
    }

    @Test
    fun baseApiResponseDtoStringRoundtrip() {
        val jsonMapper = jsonMapper()
        val baseApiResponseDtoString =
            BaseApiResponseDtoString.builder().data("data").message("message").success(true).build()

        val roundtrippedBaseApiResponseDtoString =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(baseApiResponseDtoString),
                jacksonTypeRef<BaseApiResponseDtoString>(),
            )

        assertThat(roundtrippedBaseApiResponseDtoString).isEqualTo(baseApiResponseDtoString)
    }
}
