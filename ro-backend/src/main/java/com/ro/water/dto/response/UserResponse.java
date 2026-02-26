package com.ro.water.dto.response;

import com.ro.water.model.User;
import com.ro.water.model.UserRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
    private Long id;
    private String phone;
    private String name;
    private UserRole role;
    private Double latitude;
    private Double longitude;
    private String address;
    private String profileImageUrl;
    private Double averageRating;
    private Integer totalRatings;

    public static UserResponse fromEntity(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .phone(user.getPhone())
                .name(user.getName())
                .role(user.getRole())
                .latitude(user.getLatitude())
                .longitude(user.getLongitude())
                .address(user.getAddress())
                .profileImageUrl(user.getProfileImageUrl())
                .averageRating(user.getAverageRating())
                .totalRatings(user.getTotalRatings())
                .build();
    }
}
