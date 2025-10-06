package com.kj.guaufi_api.repository;


import com.kj.guaufi_api.entity.BookingDog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BookingDogRepository extends JpaRepository<BookingDog, BookingDog.PK> {
    List<BookingDog> findByBookingId(UUID bookingId);
    List<BookingDog> findByDogId(UUID dogId);
    boolean existsByBookingIdAndDogId(UUID bookingId, UUID dogId);
}
