package com.it211_ss10_01.model;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemRequest {
    @NotBlank(message = "UserId không được để trống")
    private String userId;

    @NotBlank(message = "ProductId không được để trống")
    private String productId;

    @NotNull(message = "Quantity không được để trống")
    @Min(value = 1, message = "Số lượng sản phẩm thêm vào giỏ phải lớn hơn 0")
    private Integer quantity;
}
