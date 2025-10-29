package com.example.farmer.service;

import com.example.farmer.entity.Event;
import com.example.farmer.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    
    @Autowired
    private EventRepository eventRepository;
    
    public Event save(Event event) {
        return eventRepository.save(event);
    }
    
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
    
    public List<Event> getUpcomingEvents() {
        return eventRepository.findByEventDateAfterOrderByEventDateAsc(LocalDateTime.now());
    }
    
    public Optional<Event> findById(Long id) {
        return eventRepository.findById(id);
    }
    
    public void deleteById(Long id) {
        eventRepository.deleteById(id);
    }
    
    public List<Event> getEventsByType(Event.EventType type) {
        return eventRepository.findByType(type);
    }
}