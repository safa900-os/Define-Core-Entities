package com.AutomatedTravelApp.travel.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * Represents an activity planned for a specific itinerary day.
 * Each activity belongs to an ItineraryDay.
 */
@Entity
@Table(name = "activities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Activity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-One relationship with ItineraryDay
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "itinerary_day_id", nullable = false)
    private ItineraryDay itineraryDay;

    // Position/order of the activity within the day
    @Min(1)
    @Builder.Default
    @Column(nullable = false)
    private int position = 1;

    @NotBlank
    @Column(nullable = false, length = 160)
    private String name;

    // Optional location for the activity
    @Column(length = 160)
    private String location;

    // Cost amount and currency
    @PositiveOrZero
    @Column(name = "cost_amount", precision = 12, scale = 3)
    @Builder.Default
    private BigDecimal costAmount = BigDecimal.ZERO;

    @Column(name = "cost_currency", length = 3, nullable = false)
    @Builder.Default
    private String costCurrency = "OMR";

    // Start time of the activity
    private LocalTime startTime;

    // Duration in minutes
    @PositiveOrZero
    @Builder.Default
    @Column(name = "duration_minutes")
    private Integer durationMinutes = 0;

    // Category of the activity (e.g., Food, Culture, Adventure)
    @Column(length = 50)
    private String category;

    // Optional notes for the activity
    @Column(length = 1000)
    private String notes;
}
