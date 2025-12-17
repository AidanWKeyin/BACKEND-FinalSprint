package com.example.aviation.repository;

import com.example.aviation.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FlightRepository extends JpaRepository<Flight, Long> {
    List<Flight> findByAirportIdAndTypeOrderByScheduledTimeAsc(Long airportId, FlightType type);
    List<Flight> findByAirportIdOrderByScheduledTimeAsc(Long airportId);
}
