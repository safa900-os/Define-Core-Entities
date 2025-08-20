package com.AutomatedTravelApp.travel.model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

/**
 * Base entity to automatically track creation and update timestamps.
 * All other entities (Trip, ItineraryDay, Activity) extend this class.
 */
@MappedSuperclass
@Getter
public abstract class BaseEntity {

    // Timestamp when the entity is created
    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant createdAt;

    // Timestamp automatically updated whenever the entity changes
    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;
}
