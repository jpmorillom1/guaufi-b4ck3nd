package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.WalkEvent;
import com.kj.guaufi_api.enums.WalkEventType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WalkEventRepository extends JpaRepository<WalkEvent, UUID> {
    List<WalkEvent> findByWalk_IdOrderByTsAsc(UUID walkId);
    List<WalkEvent> findByWalk_IdAndTypeOrderByTsAsc(UUID walkId, WalkEventType type);
}