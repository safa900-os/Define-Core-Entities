package com.AutomatedTravelApp.travel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single day in a trip itinerary.
 * Each day belongs to a Trip and contains multiple Activities.
 */
@Entity
@Table(name = "itinerary_days", uniqueConstraints = {
        @UniqueConstraint(name = "uk_trip_day", columnNames = {"trip_id", "dayNumber"})
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ItineraryDay extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-One relationship with Trip
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    // Day number within the trip (1, 2, 3...)
    @Min(1)
    @Column(nullable = false)
    private int dayNumber;

    // One-to-Many relationship with Activity
    @OneToMany(mappedBy = "itineraryDay", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("position ASC")
    @Builder.Default
    private List<Activity> activities = new ArrayList<>();
}
