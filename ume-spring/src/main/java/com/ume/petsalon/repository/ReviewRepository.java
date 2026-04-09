package com.ume.petsalon.repository;

import com.ume.petsalon.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProductId(Long productId);

    List<Review> findByServiceId(Long serviceId);

    boolean existsByAppointmentIdAndUserId(Long appointmentId, Long userId);

    boolean existsByOrderIdAndProductIdAndUserId(Long orderId, Long productId, Long userId);

    Page<Review> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
