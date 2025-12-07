package com.trendyol.models.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@JsonIgnoreProperties(ignoreUnknown = true)public class ErrorResponse {
    private List<ErrorItem> errors;

    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ErrorItem {
        private String message;
    }
}