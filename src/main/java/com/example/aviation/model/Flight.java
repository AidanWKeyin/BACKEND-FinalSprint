package com.example.aviation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "flights",
    uniqueConstraints = {
        // Prevent obvious duplicates at the same airport/time/type
        @UniqueConstraint(
            name = "uk_flights_airport_flightnumber_type_schedtime",
            columnNames = {"airport_id", "flight_number", "type", "scheduled_time"}
        )
    },
    indexes = {
        @Index(name = "idx_flights_airport_type_sched", columnList = "airport_id,type,scheduled_time"),
        @Index(name = "idx_flights_status", columnList = "status")
    }
)
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 12)
    @Column(name = "flight_number", nullable = false, length = 12)
    private String flightNumber; // e.g., AC123

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 12)
    private FlightType type;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private FlightStatus status;

    @NotNull
    @Column(name = "scheduled_time", nullable = false)
    private LocalDateTime scheduledTime;

    @Column(name = "estimated_time")
    private LocalDateTime estimatedTime;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "airport_id", nullable = false, foreignKey = @ForeignKey(name = "fk_flights_airport"))
    private Airport airport;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "airline_id", nullable = false, foreignKey = @ForeignKey(name = "fk_flights_airline"))
    private Airline airline;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "aircraft_id", foreignKey = @ForeignKey(name = "fk_flights_aircraft"))
    private Aircraft aircraft;

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "gate_id", foreignKey = @ForeignKey(name = "fk_flights_gate"))
    private Gate gate;

    public Flight() {}

    public Long getId() { return id; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public FlightType getType() { return type; }
    public void setType(FlightType type) { this.type = type; }

    public FlightStatus getStatus() { return status; }
    public void setStatus(FlightStatus status) { this.status = status; }

    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public void setScheduledTime(LocalDateTime scheduledTime) { this.scheduledTime = scheduledTime; }

    public LocalDateTime getEstimatedTime() { return estimatedTime; }
    public void setEstimatedTime(LocalDateTime estimatedTime) { this.estimatedTime = estimatedTime; }

    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }

    public Airline getAirline() { return airline; }
    public void setAirline(Airline airline) { this.airline = airline; }

    public Aircraft getAircraft() { return aircraft; }
    public void setAircraft(Aircraft aircraft) { this.aircraft = aircraft; }

    public Gate getGate() { return gate; }
    public void setGate(Gate gate) { this.gate = gate; }
}
