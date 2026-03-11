package com.ecommerce.api.clients;

import com.ecommerce.framework.models.User;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;

public interface UserService {

    @GET("users")
    Call<List<User>> getUsers();

    @GET("users/{id}")
    Call<User> getUser(@Path("id") Long id);

    @POST("users")
    Call<User> createUser(@Body User user);

    @PUT("users/{id}")
    Call<User> updateUser(@Path("id") Long id, @Body User user);

    @DELETE("users/{id}")
    Call<Void> deleteUser(@Path("id") Long id);
}
