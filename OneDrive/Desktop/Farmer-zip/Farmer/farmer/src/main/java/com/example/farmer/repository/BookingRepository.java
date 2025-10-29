package com.example.farmer.repository;

import com.example.farmer.entity.Booking;
import com.example.farmer.entity.User;
import com.example.farmer.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserOrderByCreatedAtDesc(User user);
    List<Booking> findByAssetOrderByStartDateDesc(Asset asset);
    
    @Query("SELECT b FROM Booking b WHERE b.asset = :asset AND b.status = 'APPROVED' AND " +
           "((b.startDate <= :endDate AND b.endDate >= :startDate))")
    List<Booking> findConflictingBookings(Asset asset, LocalDateTime startDate, LocalDateTime endDate);
}