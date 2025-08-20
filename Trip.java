package com.AutomatedTravelApp.travel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a travel trip.
 * Each trip belongs to a user and contains multiple itinerary days.
 */
@Entity
@Table(name = "trips", indexes = {
        @Index(name = "ix_trips_user", columnList = "user_id"),
        @Index(name = "ix_trips_destination", columnList = "destination")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Trip extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The user who owns this trip
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private User user;

    // Destination of the trip
    @NotBlank
    @Column(nullable = false, length = 120)
    private String destination;

    // Start and end dates of the trip
    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    // Budget amount and currency
    @PositiveOrZero
    @Column(precision = 12, scale = 3)
    @Builder.Default
    private BigDecimal budgetAmount = BigDecimal.ZERO;

    @Column(length = 3, nullable = false)
    @Builder.Default
    private String budgetCurrency = "OMR";

    // List of user interests for the trip (e.g., shopping, culture, food)
    @ElementCollection
    @CollectionTable(name = "trip_interests", joinColumns = @JoinColumn(name = "trip_id"))
    @Column(name = "interest", length = 50)
    @Builder.Default
    private List<String> interests = new ArrayList<>();

    // Travel style (e.g., luxury, budget, adventure)
    @Column(length = 50)
    private String travelStyle;

    // One-to-Many relationship with itinerary days
    @OneToMany(mappedBy = "trip", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("dayNumber ASC")
    @Builder.Default
    private List<ItineraryDay> days = new ArrayList<>();
}
