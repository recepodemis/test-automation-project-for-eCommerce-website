package com.trendyol.utils;

import com.trendyol.models.request.login.LoginRequest;
import com.trendyol.models.request.basket.BasketPostRequest;

public class TestData {
    public static BasketPostRequest validProduct1() {
        return BasketPostRequest.builder()
                .productId(1234)
                .basketQuantity(2)
                .price(10.99)
                .maxOrderQuantity(10)
                .productName("test product")
                .isSellable(true)
                .merchantId(1234567)
                .build();
    }

    public static BasketPostRequest validProduct2() {
        return BasketPostRequest.builder()
                .productId(5678)
                .basketQuantity(1)
                .price(100.99)
                .maxOrderQuantity(5)
                .productName("case")
                .isSellable(true)
                .merchantId(1234567)
                .build();
    }

    public static BasketPostRequest invalidProduct() {
        return BasketPostRequest.builder()
                .productId(9999)
                .basketQuantity(1)
                .price(10.99)
                .maxOrderQuantity(10)
                .isSellable(true)
                .merchantId(1234567)
                .build();
    }

    public static BasketPostRequest maxSizedExceedProduct() {
        return BasketPostRequest.builder()
                .productId(1234)
                .basketQuantity(11)
                .price(10.99)
                .maxOrderQuantity(10)
                .productName("test product")
                .isSellable(true)
                .merchantId(1234567)
                .build();
    }

    public static LoginRequest validLoginUser() {
        return LoginRequest.builder()
                .username(ConfigReader.get("username"))
                .password(ConfigReader.get("password"))
                .build();
    }

    public static LoginRequest invalidLoginUser() {
        return LoginRequest.builder()
                .username(ConfigReader.get("invalidUsername"))
                .password(ConfigReader.get("password"))
                .build();
    }

}
