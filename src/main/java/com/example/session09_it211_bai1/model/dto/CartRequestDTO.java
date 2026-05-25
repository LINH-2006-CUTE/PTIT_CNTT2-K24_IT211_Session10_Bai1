package com.example.session09_it211_bai1.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CartRequestDTO {
    @NotBlank(message = "userId không được để trống")
    private String userId;
    @NotBlank(message = "productId không được để trống")
    private String productId;
    @Min(value = 1, message = "Số lượng phải lớn hơn 0")
    private Integer quantity;
}