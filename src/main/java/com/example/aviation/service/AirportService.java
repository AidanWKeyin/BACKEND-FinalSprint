package com.example.aviation.service;

import com.example.aviation.dto.AirportDto;
import com.example.aviation.exception.ResourceNotFoundException;
import com.example.aviation.model.Airport;
import com.example.aviation.repository.AirportRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AirportService {

    private final AirportRepository airportRepository;

    public AirportService(AirportRepository airportRepository) {
        this.airportRepository = airportRepository;
    }

    public List<AirportDto.Response> getAll() {
        return airportRepository.findAll().stream().map(this::toResponse).toList();
    }

    public AirportDto.Response getOne(Long id) {
        return toResponse(findAirport(id));
    }

    @Transactional
    public AirportDto.Response create(AirportDto.Create req) {
        Airport a = new Airport(req.code(), req.name(), req.city(), req.timezone());
        return toResponse(airportRepository.save(a));
    }

    @Transactional
    public AirportDto.Response update(Long id, AirportDto.Update req) {
        Airport a = findAirport(id);
        a.setCode(req.code());
        a.setName(req.name());
        a.setCity(req.city());
        a.setTimezone(req.timezone());
        return toResponse(a);
    }

    @Transactional
    public void delete(Long id) {
        Airport a = findAirport(id);
        airportRepository.delete(a);
    }

    private Airport findAirport(Long id) {
        return airportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Airport not found: " + id));
    }

    private AirportDto.Response toResponse(Airport a) {
        return new AirportDto.Response(a.getId(), a.getCode(), a.getName(), a.getCity(), a.getTimezone());
    }
}
