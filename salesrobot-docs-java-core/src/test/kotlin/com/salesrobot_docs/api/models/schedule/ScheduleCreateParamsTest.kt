// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.schedule

import com.salesrobot_docs.api.core.http.QueryParams
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScheduleCreateParamsTest {

    @Test
    fun create() {
        ScheduleCreateParams.builder()
            .linkedinAccountUuid("linkedinAccountUuid")
            .addDayOfWeek(ScheduleCreateParams.DayOfWeek.MONDAY)
            .endTime("endTime")
            .maxProspectsToReach(0)
            .name("name")
            .safeModeEnabled(true)
            .shouldSkipOneDayInWeek(true)
            .addSkipDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
            .startTime("startTime")
            .timeDelayInBetween("timeDelayInBetween")
            .timeZoneString("timeZoneString")
            .build()
    }

    @Test
    fun queryParams() {
        val params =
            ScheduleCreateParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .addDayOfWeek(ScheduleCreateParams.DayOfWeek.MONDAY)
                .endTime("endTime")
                .maxProspectsToReach(0)
                .name("name")
                .safeModeEnabled(true)
                .shouldSkipOneDayInWeek(true)
                .addSkipDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .startTime("startTime")
                .timeDelayInBetween("timeDelayInBetween")
                .timeZoneString("timeZoneString")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            ScheduleCreateParams.builder().linkedinAccountUuid("linkedinAccountUuid").build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder().put("linkedinAccountUuid", "linkedinAccountUuid").build()
            )
    }

    @Test
    fun body() {
        val params =
            ScheduleCreateParams.builder()
                .linkedinAccountUuid("linkedinAccountUuid")
                .addDayOfWeek(ScheduleCreateParams.DayOfWeek.MONDAY)
                .endTime("endTime")
                .maxProspectsToReach(0)
                .name("name")
                .safeModeEnabled(true)
                .shouldSkipOneDayInWeek(true)
                .addSkipDate(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .startTime("startTime")
                .timeDelayInBetween("timeDelayInBetween")
                .timeZoneString("timeZoneString")
                .build()

        val body = params._body()

        assertThat(body.dayOfWeeks().getOrNull())
            .containsExactly(ScheduleCreateParams.DayOfWeek.MONDAY)
        assertThat(body.endTime()).contains("endTime")
        assertThat(body.maxProspectsToReach()).contains(0)
        assertThat(body.name()).contains("name")
        assertThat(body.safeModeEnabled()).contains(true)
        assertThat(body.shouldSkipOneDayInWeek()).contains(true)
        assertThat(body.skipDates().getOrNull())
            .containsExactly(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(body.startTime()).contains("startTime")
        assertThat(body.timeDelayInBetween()).contains("timeDelayInBetween")
        assertThat(body.timeZoneString()).contains("timeZoneString")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ScheduleCreateParams.builder().linkedinAccountUuid("linkedinAccountUuid").build()

        val body = params._body()
    }
}
