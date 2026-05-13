// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.blocking

import com.salesrobot_docs.api.core.ClientOptions
import com.salesrobot_docs.api.core.RequestOptions
import com.salesrobot_docs.api.core.handlers.errorBodyHandler
import com.salesrobot_docs.api.core.handlers.errorHandler
import com.salesrobot_docs.api.core.handlers.jsonHandler
import com.salesrobot_docs.api.core.http.HttpMethod
import com.salesrobot_docs.api.core.http.HttpRequest
import com.salesrobot_docs.api.core.http.HttpResponse
import com.salesrobot_docs.api.core.http.HttpResponse.Handler
import com.salesrobot_docs.api.core.http.HttpResponseFor
import com.salesrobot_docs.api.core.http.json
import com.salesrobot_docs.api.core.http.parseable
import com.salesrobot_docs.api.core.prepare
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailResponse
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountGetAuthUrlParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountListParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.blocking.linkedinaccounts.TagService
import com.salesrobot_docs.api.services.blocking.linkedinaccounts.TagServiceImpl
import java.util.function.Consumer

/** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
class LinkedinAccountServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    LinkedinAccountService {

    private val withRawResponse: LinkedinAccountService.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val tags: TagService by lazy { TagServiceImpl(clientOptions) }

    override fun withRawResponse(): LinkedinAccountService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): LinkedinAccountService =
        LinkedinAccountServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
    override fun tags(): TagService = tags

    override fun list(
        params: LinkedinAccountListParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoPagenation =
        // get /api/linkedinAccounts
        withRawResponse().list(params, requestOptions).parse()

    override fun checkEmail(
        params: LinkedinAccountCheckEmailParams,
        requestOptions: RequestOptions,
    ): LinkedinAccountCheckEmailResponse =
        // post /api/linkedin_account/check_email
        withRawResponse().checkEmail(params, requestOptions).parse()

    override fun getAuthUrl(
        params: LinkedinAccountGetAuthUrlParams,
        requestOptions: RequestOptions,
    ): BaseApiResponseDtoString =
        // post /api/linkedin/account/auth
        withRawResponse().getAuthUrl(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LinkedinAccountService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val tags: TagService.WithRawResponse by lazy {
            TagServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LinkedinAccountService.WithRawResponse =
            LinkedinAccountServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /**
         * LinkedIn account management — list accounts, check emails, authenticate, and tag accounts
         */
        override fun tags(): TagService.WithRawResponse = tags

        private val listHandler: Handler<BaseApiResponseDtoPagenation> =
            jsonHandler<BaseApiResponseDtoPagenation>(clientOptions.jsonMapper)

        override fun list(
            params: LinkedinAccountListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoPagenation> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedinAccounts")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { listHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val checkEmailHandler: Handler<LinkedinAccountCheckEmailResponse> =
            jsonHandler<LinkedinAccountCheckEmailResponse>(clientOptions.jsonMapper)

        override fun checkEmail(
            params: LinkedinAccountCheckEmailParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<LinkedinAccountCheckEmailResponse> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin_account", "check_email")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { checkEmailHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }

        private val getAuthUrlHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun getAuthUrl(
            params: LinkedinAccountGetAuthUrlParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BaseApiResponseDtoString> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "account", "auth")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            val response = clientOptions.httpClient.execute(request, requestOptions)
            return errorHandler.handle(response).parseable {
                response
                    .use { getAuthUrlHandler.handle(it) }
                    .also {
                        if (requestOptions.responseValidation!!) {
                            it.validate()
                        }
                    }
            }
        }
    }
}
