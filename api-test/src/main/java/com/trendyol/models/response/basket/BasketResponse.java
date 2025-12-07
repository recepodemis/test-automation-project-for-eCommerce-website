package com.trendyol.models.response.basket;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class BasketResponse {
    private String status;
    private String message;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ProductResponse {
        private Integer productId;
        private String productName;
        private Integer basketQuantity;
        private Double price;
        private Double totalPrice;
        private Integer maxOrderQuantity;
        private Boolean isSellable;
        private Integer merchantId;
    }
}
