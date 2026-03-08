package com.ecommerce.api.clients;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

import java.util.Map;

public interface AuthService {

    @POST("auth/login")
    Call<Map<String, Object>> login(@Body Map<String, Object> credentials);

}
