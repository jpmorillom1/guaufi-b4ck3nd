package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.WalkRoutePoint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WalkRoutePointRepository extends JpaRepository<WalkRoutePoint, UUID> {
    List<WalkRoutePoint> findByWalk_IdOrderBySeqAsc(UUID walkId);
}