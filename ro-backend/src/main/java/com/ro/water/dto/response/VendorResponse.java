package com.ro.water.dto.response;

import com.ro.water.model.Vendor;
import com.ro.water.model.VendorType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VendorResponse {
    private Long id;
    private Long userId;
    private String name;
    private String phone;
    private VendorType type;
    private String companyName;
    private String description;
    private Double pricePerUnit;
    private Boolean isOnline;
    private Double currentLatitude;
    private Double currentLongitude;
    private Integer completedOrders;
    private Double averageRating;
    private Integer totalRatings;

    public static VendorResponse fromEntity(Vendor vendor) {
        return VendorResponse.builder()
                .id(vendor.getId())
                .userId(vendor.getUser().getId())
                .name(vendor.getUser().getName())
                .phone(vendor.getUser().getPhone())
                .type(vendor.getType())
                .companyName(vendor.getCompanyName())
                .description(vendor.getDescription())
                .pricePerUnit(vendor.getPricePerUnit())
                .isOnline(vendor.getIsOnline())
                .currentLatitude(vendor.getCurrentLatitude())
                .currentLongitude(vendor.getCurrentLongitude())
                .completedOrders(vendor.getCompletedOrders())
                .averageRating(vendor.getUser().getAverageRating())
                .totalRatings(vendor.getUser().getTotalRatings())
                .build();
    }
}
