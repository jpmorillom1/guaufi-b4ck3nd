package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserRoleRepository extends JpaRepository<UserRole, UserRole.PK> {
    List<UserRole> findByUserId(UUID userId);
    boolean existsByUserIdAndRole(UUID userId, String role);
}