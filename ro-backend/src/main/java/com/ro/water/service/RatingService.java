package com.ro.water.service;

import com.ro.water.dto.request.RatingRequest;
import com.ro.water.dto.response.ApiResponse;
import com.ro.water.exception.BadRequestException;
import com.ro.water.exception.ResourceNotFoundException;
import com.ro.water.model.Order;
import com.ro.water.model.OrderStatus;
import com.ro.water.model.Rating;
import com.ro.water.model.User;
import com.ro.water.repository.OrderRepository;
import com.ro.water.repository.RatingRepository;
import com.ro.water.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RatingService {

    private final RatingRepository ratingRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    @Transactional
    public Rating createRating(String firebaseUid, RatingRequest request) {
        User fromUser = userService.getUserEntityByFirebaseUid(firebaseUid);

        Order order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("الطلب غير موجود"));

        if (order.getStatus() != OrderStatus.DELIVERED) {
            throw new BadRequestException("لا يمكن التقييم إلا بعد إكمال الطلب");
        }

        if (ratingRepository.existsByOrderIdAndFromUserId(request.getOrderId(), fromUser.getId())) {
            throw new BadRequestException("لقد قمت بتقييم هذا الطلب مسبقاً");
        }

        User toUser;
        if (fromUser.getId().equals(order.getCustomer().getId())) {
            toUser = order.getVendor().getUser();
        } else if (fromUser.getId().equals(order.getVendor().getUser().getId())) {
            toUser = order.getCustomer();
        } else {
            throw new BadRequestException("ليس لديك صلاحية تقييم هذا الطلب");
        }

        Rating rating = Rating.builder()
                .order(order)
                .fromUser(fromUser)
                .toUser(toUser)
                .stars(request.getStars())
                .comment(request.getComment())
                .build();

        rating = ratingRepository.save(rating);

        updateUserRating(toUser);

        return rating;
    }

    public List<Rating> getUserRatings(Long userId) {
        return ratingRepository.findByToUserIdOrderByCreatedAtDesc(userId);
    }

    private void updateUserRating(User user) {
        List<Rating> ratings = ratingRepository.findByToUserIdOrderByCreatedAtDesc(user.getId());
        if (!ratings.isEmpty()) {
            double avg = ratings.stream().mapToInt(Rating::getStars).average().orElse(0.0);
            user.setAverageRating(Math.round(avg * 10.0) / 10.0);
            user.setTotalRatings(ratings.size());
            userRepository.save(user);
        }
    }
}
