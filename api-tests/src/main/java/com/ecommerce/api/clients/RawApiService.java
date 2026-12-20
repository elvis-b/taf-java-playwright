package com.ecommerce.api.clients;

import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.QueryMap;
import retrofit2.http.Url;

import java.util.Map;

/** Untyped client for contract and negative tests: any path, header, query parameter or body. */
public interface RawApiService {

    @GET
    Call<ResponseBody> get(@Url String path, @HeaderMap Map<String, String> headers,
                           @QueryMap Map<String, String> query);

    @POST
    Call<ResponseBody> post(@Url String path, @HeaderMap Map<String, String> headers,
                            @QueryMap Map<String, String> query, @Body RequestBody body);

    @PUT
    Call<ResponseBody> put(@Url String path, @HeaderMap Map<String, String> headers,
                           @QueryMap Map<String, String> query, @Body RequestBody body);

    @DELETE
    Call<ResponseBody> delete(@Url String path, @HeaderMap Map<String, String> headers,
                              @QueryMap Map<String, String> query);
}
