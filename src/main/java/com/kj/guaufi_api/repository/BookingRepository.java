package com.kj.guaufi_api.repository;

import com.kj.guaufi_api.entity.Booking;
import com.kj.guaufi_api.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {

    List<Booking> findByClient_IdOrderByScheduledStartDesc(UUID clientId);
    List<Booking> findByWalker_IdOrderByScheduledStartDesc(UUID walkerId);
    List<Booking> findByWalker_IdAndStatus(UUID walkerId, BookingStatus status);

    List<Booking> findByWalker_IdAndScheduledStartBetween(UUID walkerId, OffsetDateTime from, OffsetDateTime to);

    // Conflictos de horario (aceptadas/pendientes) para un paseador
    @Query("""
    select b from Booking b
    where b.walker.id = :walkerId
      and b.status in (com.yourapp.dogwalks.entity.enums.BookingStatus.REQUESTED,
                       com.yourapp.dogwalks.entity.enums.BookingStatus.ACCEPTED)
      and b.scheduledStart < :end
      and b.scheduledStart + make_interval(mins => b.durationMinutes) > :start
  """)
    List<Booking> findConflicts(UUID walkerId, OffsetDateTime start, OffsetDateTime end);

    // PostGIS: reservas con punto de inicio a <= X metros de un punto (lon,lat)
    @Query(value = """
    select * from bookings
    where location_start is not null
      and ST_DWithin(
            location_start,
            ST_SetSRID(ST_MakePoint(:lon, :lat), 4326)::geography,
            :meters
          )
    order by scheduled_start desc
  """, nativeQuery = true)
    List<Booking> findNearStartPoint(double lon, double lat, double meters);
}