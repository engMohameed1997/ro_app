package com.ro.water.repository;

import com.ro.water.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    List<Rating> findByToUserIdOrderByCreatedAtDesc(Long toUserId);

    Optional<Rating> findByOrderIdAndFromUserId(Long orderId, Long fromUserId);

    boolean existsByOrderIdAndFromUserId(Long orderId, Long fromUserId);
}
