// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClientAsync
import com.salesrobot_docs.api.models.schedule.ScheduleCreateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ScheduleServiceAsyncTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClientAsync.builder().apiKey("My API Key").build()
        val scheduleServiceAsync = client.schedule()

        val baseApiResponseDtoStringFuture =
            scheduleServiceAsync.create(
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
            )

        val baseApiResponseDtoString = baseApiResponseDtoStringFuture.get()
        baseApiResponseDtoString.validate()
    }
}
