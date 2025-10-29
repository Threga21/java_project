package com.example.farmer.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String title;

    private String description;

    @NotNull
    @Column(name = "event_date")
    private LocalDateTime eventDate;

    private String location;

    @NotNull
    @Enumerated(EnumType.STRING)
    private EventType type;

    private Integer maxParticipants;

    @ManyToMany(mappedBy = "events", fetch = FetchType.LAZY)
    private Set<User> participants = new HashSet<>();

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum EventType {
        WORKSHOP, MEETING, TRAINING, CONFERENCE
    }

    // Constructors
    public Event() {}

    public Event(String title, String description, LocalDateTime eventDate, String location, EventType type) {
        this.title = title;
        this.description = description;
        this.eventDate = eventDate;
        this.location = location;
        this.type = type;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getEventDate() { return eventDate; }
    public void setEventDate(LocalDateTime eventDate) { this.eventDate = eventDate; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public EventType getType() { return type; }
    public void setType(EventType type) { this.type = type; }

    public Integer getMaxParticipants() { return maxParticipants; }
    public void setMaxParticipants(Integer maxParticipants) { this.maxParticipants = maxParticipants; }

    public Set<User> getParticipants() { return participants; }
    public void setParticipants(Set<User> participants) { this.participants = participants; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}