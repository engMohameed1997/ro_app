package com.ro.water.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RatingRequest {

    @NotNull(message = "معرف الطلب مطلوب")
    private Long orderId;

    @NotNull(message = "التقييم مطلوب")
    @Min(value = 1, message = "التقييم يجب أن يكون بين 1 و 5")
    @Max(value = 5, message = "التقييم يجب أن يكون بين 1 و 5")
    private Integer stars;

    private String comment;
}
