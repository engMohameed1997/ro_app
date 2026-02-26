package com.ro.water.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LocationUpdateRequest {

    @NotNull(message = "خط العرض مطلوب")
    private Double latitude;

    @NotNull(message = "خط الطول مطلوب")
    private Double longitude;
}
