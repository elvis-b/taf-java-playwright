package com.ecommerce.api.clients;

import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;
import java.util.Map;

public interface CartService {

    @GET("carts")
    Call<List<Map<String, Object>>> getCarts();

    @GET("carts/{id}")
    Call<Map<String, Object>> getCart(@Path("id") long id);

    @POST("carts")
    Call<Map<String, Object>> createCart(@Body Map<String, Object> payload);
}
