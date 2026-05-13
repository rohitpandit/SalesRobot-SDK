// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.models.linkedin

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.salesrobot_docs.api.core.jsonMapper
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PermissionsTest {

    @Test
    fun create() {
        val permissions =
            Permissions.builder().canPostComments(true).canReact(true).canShare(true).build()

        assertThat(permissions.canPostComments()).contains(true)
        assertThat(permissions.canReact()).contains(true)
        assertThat(permissions.canShare()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val permissions =
            Permissions.builder().canPostComments(true).canReact(true).canShare(true).build()

        val roundtrippedPermissions =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(permissions),
                jacksonTypeRef<Permissions>(),
            )

        assertThat(roundtrippedPermissions).isEqualTo(permissions)
    }
}
