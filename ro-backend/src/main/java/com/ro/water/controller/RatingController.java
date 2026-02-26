package com.ro.water.controller;

import com.ro.water.dto.request.RatingRequest;
import com.ro.water.dto.response.ApiResponse;
import com.ro.water.model.Rating;
import com.ro.water.service.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ratings")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<ApiResponse<Rating>> createRating(
            Authentication authentication,
            @Valid @RequestBody RatingRequest request) {
        String firebaseUid = authentication.getPrincipal().toString();
        Rating rating = ratingService.createRating(firebaseUid, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("تم التقييم بنجاح", rating));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<Rating>>> getUserRatings(@PathVariable Long userId) {
        List<Rating> ratings = ratingService.getUserRatings(userId);
        return ResponseEntity.ok(ApiResponse.success(ratings));
    }
}
