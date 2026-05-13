// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.errors

import com.salesrobot_docs.api.core.JsonValue
import com.salesrobot_docs.api.core.http.Headers

abstract class SalesrobotDocsServiceException
protected constructor(message: String, cause: Throwable? = null) :
    SalesrobotDocsException(message, cause) {

    abstract fun statusCode(): Int

    abstract fun headers(): Headers

    abstract fun body(): JsonValue
}
