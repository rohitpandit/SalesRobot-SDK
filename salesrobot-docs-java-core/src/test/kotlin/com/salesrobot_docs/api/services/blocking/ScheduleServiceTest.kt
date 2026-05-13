// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.client.okhttp.SalesrobotDocsOkHttpClient
import com.salesrobot_docs.api.models.schedule.ScheduleCreateParams
import java.time.OffsetDateTime
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.Test

internal class ScheduleServiceTest {

    @Disabled("Mock server tests are disabled")
    @Test
    fun create() {
        val client = SalesrobotDocsOkHttpClient.builder().apiKey("My API Key").build()
        val scheduleService = client.schedule()

        val baseApiResponseDtoString =
            scheduleService.create(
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

        baseApiResponseDtoString.validate()
    }
}
