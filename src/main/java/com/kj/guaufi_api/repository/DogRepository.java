package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.Dog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DogRepository extends JpaRepository<Dog, UUID> {
    List<Dog> findByOwner_Id(UUID ownerClientId);
    boolean existsByIdAndOwner_Id(UUID dogId, UUID ownerClientId);
}