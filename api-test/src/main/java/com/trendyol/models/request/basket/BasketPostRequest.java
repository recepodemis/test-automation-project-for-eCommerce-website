package com.trendyol.models.request.basket;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class BasketPostRequest {
    private Integer productId;
    private Integer basketQuantity;
    private Double price;
    private Integer maxOrderQuantity;
    private String productName;
    private Boolean isSellable;
    private Integer merchantId;
}
