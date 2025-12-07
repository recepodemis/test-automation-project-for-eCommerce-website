package com.trendyol.models.response.basket;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class BasketGetResponse {
    private Integer productId;
    private Integer basketQuantity;
    private Double price;
    private Integer maxOrderQuantity;
    private String productName;
    private Boolean isSellable;
    private Integer merchantId;
}
