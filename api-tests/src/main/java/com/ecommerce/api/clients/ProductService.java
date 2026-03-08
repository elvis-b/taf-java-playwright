package com.ecommerce.api.clients;

import com.ecommerce.framework.models.Product;
import retrofit2.Call;
import retrofit2.http.*;

import java.util.List;

public interface ProductService {

    @GET("products")
    Call<List<Product>> getAllProducts();

    @GET("products/{id}")
    Call<Product> getProduct(@Path("id") long id);

    @POST("products")
    Call<Product> createProduct(@Body Product product);

    @PUT("products/{id}")
    Call<Product> updateProduct(@Path("id") long id, @Body Product product);

    @DELETE("products/{id}")
    Call<Void> deleteProduct(@Path("id") long id);
}
