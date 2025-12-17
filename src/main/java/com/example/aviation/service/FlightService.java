package com.example.aviation.service;

import com.example.aviation.dto.FlightDto;
import com.example.aviation.exception.ResourceNotFoundException;
import com.example.aviation.model.*;
import com.example.aviation.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;
    private final AirportRepository airportRepository;
    private final AirlineRepository airlineRepository;
    private final AircraftRepository aircraftRepository;
    private final GateRepository gateRepository;

    public FlightService(
            FlightRepository flightRepository,
            AirportRepository airportRepository,
            AirlineRepository airlineRepository,
            AircraftRepository aircraftRepository,
            GateRepository gateRepository
    ) {
        this.flightRepository = flightRepository;
        this.airportRepository = airportRepository;
        this.airlineRepository = airlineRepository;
        this.aircraftRepository = aircraftRepository;
        this.gateRepository = gateRepository;
    }

    public List<FlightDto.Response> getAll(Long airportId, FlightType type) {
        List<Flight> flights;

        if (airportId != null && type != null) {
            flights = flightRepository.findByAirportIdAndTypeOrderByScheduledTimeAsc(airportId, type);
        } else if (airportId != null) {
            flights = flightRepository.findByAirportIdOrderByScheduledTimeAsc(airportId);
        } else {
            flights = flightRepository.findAll();
        }

        return flights.stream().map(this::toResponse).toList();
    }

    public FlightDto.Response getOne(Long id) {
        return toResponse(findFlight(id));
    }

    @Transactional
    public FlightDto.Response create(FlightDto.Create req) {
        Flight f = new Flight();
        apply(f, req.flightNumber(), req.type(), req.status(), req.scheduledTime(), req.estimatedTime(),
                req.airportId(), req.airlineId(), req.aircraftId(), req.gateId());
        return toResponse(flightRepository.save(f));
    }

    @Transactional
    public FlightDto.Response update(Long id, FlightDto.Update req) {
        Flight f = findFlight(id);
        apply(f, req.flightNumber(), req.type(), req.status(), req.scheduledTime(), req.estimatedTime(),
                req.airportId(), req.airlineId(), req.aircraftId(), req.gateId());
        return toResponse(f);
    }

    @Transactional
    public void delete(Long id) {
        Flight f = findFlight(id);
        flightRepository.delete(f);
    }

    private void apply(
            Flight f,
            String flightNumber,
            FlightType type,
            FlightStatus status,
            java.time.LocalDateTime scheduledTime,
            java.time.LocalDateTime estimatedTime,
            Long airportId,
            Long airlineId,
            Long aircraftId,
            Long gateId
    ) {
        f.setFlightNumber(flightNumber);
        f.setType(type);
        f.setStatus(status);
        f.setScheduledTime(scheduledTime);
        f.setEstimatedTime(estimatedTime);

        Airport airport = airportRepository.findById(airportId)
                .orElseThrow(() -> new ResourceNotFoundException("Airport not found: " + airportId));
        Airline airline = airlineRepository.findById(airlineId)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found: " + airlineId));

        f.setAirport(airport);
        f.setAirline(airline);

        if (aircraftId == null) {
            f.setAircraft(null);
        } else {
            Aircraft aircraft = aircraftRepository.findById(aircraftId)
                    .orElseThrow(() -> new ResourceNotFoundException("Aircraft not found: " + aircraftId));
            f.setAircraft(aircraft);
        }

        if (gateId == null) {
            f.setGate(null);
        } else {
            Gate gate = gateRepository.findById(gateId)
                    .orElseThrow(() -> new ResourceNotFoundException("Gate not found: " + gateId));
            f.setGate(gate);
        }
    }

    private Flight findFlight(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found: " + id));
    }

    private FlightDto.Response toResponse(Flight f) {
        return new FlightDto.Response(
                f.getId(),
                f.getFlightNumber(),
                f.getType(),
                f.getStatus(),
                f.getScheduledTime(),
                f.getEstimatedTime(),
                f.getAirport().getId(),
                f.getAirport().getCode(),
                f.getAirline().getId(),
                f.getAirline().getCode(),
                f.getAircraft() == null ? null : f.getAircraft().getId(),
                f.getAircraft() == null ? null : f.getAircraft().getTailNumber(),
                f.getGate() == null ? null : f.getGate().getId(),
                f.getGate() == null ? null : f.getGate().getGateCode()
        );
    }
}
