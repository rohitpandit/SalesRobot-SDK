// File generated from our OpenAPI spec by Stainless.

package com.salesrobot_docs.api.services.async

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
import com.salesrobot_docs.api.core.prepareAsync
import com.salesrobot_docs.api.models.linkedinaccounts.BaseApiResponseDtoPagenation
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountCheckEmailResponse
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountGetAuthUrlParams
import com.salesrobot_docs.api.models.linkedinaccounts.LinkedinAccountListParams
import com.salesrobot_docs.api.models.updatesingleprospect.BaseApiResponseDtoString
import com.salesrobot_docs.api.services.async.linkedinaccounts.TagServiceAsync
import com.salesrobot_docs.api.services.async.linkedinaccounts.TagServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
class LinkedinAccountServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : LinkedinAccountServiceAsync {

    private val withRawResponse: LinkedinAccountServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val tags: TagServiceAsync by lazy { TagServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): LinkedinAccountServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): LinkedinAccountServiceAsync =
        LinkedinAccountServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    /** LinkedIn account management — list accounts, check emails, authenticate, and tag accounts */
    override fun tags(): TagServiceAsync = tags

    override fun list(
        params: LinkedinAccountListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoPagenation> =
        // get /api/linkedinAccounts
        withRawResponse().list(params, requestOptions).thenApply { it.parse() }

    override fun checkEmail(
        params: LinkedinAccountCheckEmailParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<LinkedinAccountCheckEmailResponse> =
        // post /api/linkedin_account/check_email
        withRawResponse().checkEmail(params, requestOptions).thenApply { it.parse() }

    override fun getAuthUrl(
        params: LinkedinAccountGetAuthUrlParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BaseApiResponseDtoString> =
        // post /api/linkedin/account/auth
        withRawResponse().getAuthUrl(params, requestOptions).thenApply { it.parse() }

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        LinkedinAccountServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val tags: TagServiceAsync.WithRawResponse by lazy {
            TagServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): LinkedinAccountServiceAsync.WithRawResponse =
            LinkedinAccountServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        /**
         * LinkedIn account management — list accounts, check emails, authenticate, and tag accounts
         */
        override fun tags(): TagServiceAsync.WithRawResponse = tags

        private val listHandler: Handler<BaseApiResponseDtoPagenation> =
            jsonHandler<BaseApiResponseDtoPagenation>(clientOptions.jsonMapper)

        override fun list(
            params: LinkedinAccountListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoPagenation>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedinAccounts")
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { listHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val checkEmailHandler: Handler<LinkedinAccountCheckEmailResponse> =
            jsonHandler<LinkedinAccountCheckEmailResponse>(clientOptions.jsonMapper)

        override fun checkEmail(
            params: LinkedinAccountCheckEmailParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<LinkedinAccountCheckEmailResponse>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin_account", "check_email")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
                        response
                            .use { checkEmailHandler.handle(it) }
                            .also {
                                if (requestOptions.responseValidation!!) {
                                    it.validate()
                                }
                            }
                    }
                }
        }

        private val getAuthUrlHandler: Handler<BaseApiResponseDtoString> =
            jsonHandler<BaseApiResponseDtoString>(clientOptions.jsonMapper)

        override fun getAuthUrl(
            params: LinkedinAccountGetAuthUrlParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BaseApiResponseDtoString>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("api", "linkedin", "account", "auth")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
            return request
                .thenComposeAsync { clientOptions.httpClient.executeAsync(it, requestOptions) }
                .thenApply { response ->
                    errorHandler.handle(response).parseable {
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
}
