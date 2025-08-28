package com.example.cursordemo1.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

@Data
public class ShopOrderRequest {
    
    private Long carId;
    private Long goodsId;
    
    @NotNull(message = "购买数量不能为空")
    @Min(value = 1, message = "购买数量必须大于0")
    private Integer quantity;
    
    @NotBlank(message = "客户姓名不能为空")
    private String customerName;
    
    @NotBlank(message = "联系电话不能为空")
    private String customerPhone;
}





