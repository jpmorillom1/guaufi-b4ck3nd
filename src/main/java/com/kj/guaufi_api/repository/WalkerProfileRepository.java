package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.WalkerProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WalkerProfileRepository extends JpaRepository<WalkerProfile, UUID> {
    Optional<WalkerProfile> findByUser_Id(UUID userId);
    List<WalkerProfile> findByBackgroundCheckPassedTrue();
}