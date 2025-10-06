package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.ServiceArea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface ServiceAreaRepository extends JpaRepository<ServiceArea, UUID> {
    List<ServiceArea> findByWalker_Id(UUID walkerId);

    // PostGIS: ¿Qué áreas contienen un punto?
    @Query(value = """
    select * from service_areas
    where ST_Contains(
            area::geometry,
            ST_SetSRID(ST_MakePoint(:lon, :lat), 4326)
          )
  """, nativeQuery = true)
    List<ServiceArea> findAreasContainingPoint(double lon, double lat);
}