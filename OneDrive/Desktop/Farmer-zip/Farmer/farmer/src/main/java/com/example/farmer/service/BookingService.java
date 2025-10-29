package com.example.farmer.service;

import com.example.farmer.entity.Booking;
import com.example.farmer.entity.User;
import com.example.farmer.entity.Asset;
import com.example.farmer.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    public Booking save(Booking booking) {
        return bookingRepository.save(booking);
    }
    
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public List<Booking> getBookingsByUser(User user) {
        return bookingRepository.findByUserOrderByCreatedAtDesc(user);
    }
    
    public Optional<Booking> findById(Long id) {
        return bookingRepository.findById(id);
    }
    
    public boolean hasConflictingBookings(Asset asset, LocalDateTime startDate, LocalDateTime endDate) {
        List<Booking> conflicts = bookingRepository.findConflictingBookings(asset, startDate, endDate);
        return !conflicts.isEmpty();
    }
    
    public void deleteById(Long id) {
        bookingRepository.deleteById(id);
    }
}