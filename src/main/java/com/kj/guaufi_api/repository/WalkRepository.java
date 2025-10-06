package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.Walk;
import com.kj.guaufi_api.enums.WalkStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public interface WalkRepository extends JpaRepository<Walk, UUID> {
    List<Walk> findByBooking_Id(UUID bookingId);
    List<Walk> findByStatusOrderByActualStartDesc(WalkStatus status);
    List<Walk> findByActualStartBetweenOrderByActualStartDesc(OffsetDateTime from, OffsetDateTime to);
}