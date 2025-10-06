package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ReviewRepository extends JpaRepository<Review, UUID> {
    List<Review> findByReviewee_Id(UUID revieweeUserId);
    List<Review> findByReviewer_Id(UUID reviewerUserId);
    Optional<Review> findByReviewer_IdAndBooking_Id(UUID reviewerUserId, UUID bookingId);

    // Promedio de rating recibido por un usuario
    @Query("select avg(r.rating) from Review r where r.reviewee.id = :userId")
    Optional<Double> averageRatingForUser(UUID userId);
}