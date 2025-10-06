package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.WalkerAvailability;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WalkerAvailabilityRepository extends JpaRepository<WalkerAvailability, UUID> {
    List<WalkerAvailability> findByWalker_Id(UUID walkerId);
    List<WalkerAvailability> findByWalker_IdAndDow(UUID walkerId, Integer dow);
}