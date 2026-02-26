package com.ro.water.dto.request;

import com.ro.water.model.VendorType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class VendorRegisterRequest {

    @NotNull(message = "نوع البائع مطلوب")
    private VendorType type;

    private String companyName;

    private String description;

    @Positive(message = "السعر يجب أن يكون أكبر من صفر")
    private Double pricePerUnit;
}
