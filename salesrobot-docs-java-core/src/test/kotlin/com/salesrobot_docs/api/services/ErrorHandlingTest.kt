// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services

import com.github.tomakehurst.wiremock.client.WireMock.anyUrl
import com.github.tomakehurst.wiremock.client.WireMock.put
import com.github.tomakehurst.wiremock.client.WireMock.status
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.salesrobot_docs.api.client.SalesrobotDocsClient
import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.http.Headers
import com.salesrobot_docs.api.core.jsonMapper
import com.salesrobot_docs.api.errors.BadRequestException
import com.salesrobot_docs.api.errors.InternalServerException
import com.salesrobot_docs.api.errors.NotFoundException
import com.salesrobot_docs.api.errors.PermissionDeniedException
import com.salesrobot_docs.api.errors.RateLimitException
import com.salesrobot_docs.api.errors.SalesrobotDocsException
import com.salesrobot_docs.api.errors.UnauthorizedException
import com.salesrobot_docs.api.errors.UnexpectedStatusCodeException
import com.salesrobot_docs.api.errors.UnprocessableEntityException
import com.salesrobot_docs.api.models.updatesingleprospect.SingleProspectSearchParams
import com.salesrobot_docs.api.models.updatesingleprospect.UpdateSingleProspectUpdateParams
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.entry
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class ErrorHandlingTest {

    companion object {

        private val ERROR_JSON: JsonValue = JsonValue.from(mapOf("errorProperty" to "42"))

        private val ERROR_JSON_BYTES: ByteArray = jsonMapper().writeValueAsBytes(ERROR_JSON)

        private const val HEADER_NAME: String = "Error-Header"

        private const val HEADER_VALUE: String = "42"

        private const val NOT_JSON: String = "Not JSON"
    }

    private lateinit var client: SalesrobotDocsClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        client =
            SalesrobotDocsOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .apiKey("My API Key")
                .build()
    }

    @Test
    fun updateSingleProspectUpdate400() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(400).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<BadRequestException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(400)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate400WithRawResponse() {
        val updateSingleProspectService = client.updateSingleProspect().withRawResponse()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(400).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<BadRequestException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(400)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate401() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(401).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnauthorizedException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(401)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate401WithRawResponse() {
        val updateSingleProspectService = client.updateSingleProspect().withRawResponse()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(401).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnauthorizedException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(401)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate403() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(403).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PermissionDeniedException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(403)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate403WithRawResponse() {
        val updateSingleProspectService = client.updateSingleProspect().withRawResponse()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(403).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<PermissionDeniedException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(403)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate404() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(404).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<NotFoundException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(404)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate404WithRawResponse() {
        val updateSingleProspectService = client.updateSingleProspect().withRawResponse()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(404).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<NotFoundException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(404)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate422() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(422).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnprocessableEntityException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(422)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate422WithRawResponse() {
        val updateSingleProspectService = client.updateSingleProspect().withRawResponse()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(422).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnprocessableEntityException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(422)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate429() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(429).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RateLimitException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(429)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate429WithRawResponse() {
        val updateSingleProspectService = client.updateSingleProspect().withRawResponse()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(429).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<RateLimitException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(429)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate500() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(500).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<InternalServerException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(500)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate500WithRawResponse() {
        val updateSingleProspectService = client.updateSingleProspect().withRawResponse()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(500).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<InternalServerException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(500)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate999() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(999).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnexpectedStatusCodeException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(999)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdate999WithRawResponse() {
        val updateSingleProspectService = client.updateSingleProspect().withRawResponse()
        stubFor(
            put(anyUrl())
                .willReturn(
                    status(999).withHeader(HEADER_NAME, HEADER_VALUE).withBody(ERROR_JSON_BYTES)
                )
        )

        val e =
            assertThrows<UnexpectedStatusCodeException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e.statusCode()).isEqualTo(999)
        assertThat(e.headers().toMap()).contains(entry(HEADER_NAME, listOf(HEADER_VALUE)))
        assertThat(e.body()).isEqualTo(ERROR_JSON)
    }

    @Test
    fun updateSingleProspectUpdateInvalidJsonBody() {
        val updateSingleProspectService = client.updateSingleProspect()
        stubFor(
            put(anyUrl())
                .willReturn(status(200).withHeader(HEADER_NAME, HEADER_VALUE).withBody(NOT_JSON))
        )

        val e =
            assertThrows<SalesrobotDocsException> {
                updateSingleProspectService.update(
                    UpdateSingleProspectUpdateParams.builder()
                        .linkedinAccountUuid("linkedinAccountUuid")
                        .prospectUuid("prospectUuid")
                        .singleProspectSearchParams(
                            SingleProspectSearchParams.builder()
                                .companyName("companyName")
                                .customMap(
                                    SingleProspectSearchParams.CustomMap.builder()
                                        .putAdditionalProperty("foo", JsonValue.from("string"))
                                        .build()
                                )
                                .emailId("emailId")
                                .firstName("firstName")
                                .fullName("fullName")
                                .jobTitle("jobTitle")
                                .lastName("lastName")
                                .phoneNo("phoneNo")
                                .profilePhoto("profilePhoto")
                                .profileUrl("profileUrl")
                                .salesNavUrl("salesNavUrl")
                                .uniqueLinkedinId("uniqueLinkedinId")
                                .build()
                        )
                        .build()
                )
            }

        assertThat(e).hasMessage("Error reading response")
    }

    private fun Headers.toMap(): Map<String, List<String>> =
        mutableMapOf<String, List<String>>().also { map ->
            names().forEach { map[it] = values(it) }
        }
}
