package com.ro.water.dto.request;

import com.ro.water.model.OrderType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateOrderRequest {

    @NotNull(message = "نوع الطلب مطلوب")
    private OrderType orderType;

    private Long vendorId;

    @NotNull(message = "خط العرض مطلوب")
    private Double customerLatitude;

    @NotNull(message = "خط الطول مطلوب")
    private Double customerLongitude;

    private String customerAddress;

    @Positive(message = "الكمية يجب أن تكون أكبر من صفر")
    private Integer quantity;

    private String notes;
}
