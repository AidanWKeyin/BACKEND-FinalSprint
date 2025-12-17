package com.example.aviation.service;

import com.example.aviation.dto.AirlineDto;
import com.example.aviation.exception.ResourceNotFoundException;
import com.example.aviation.model.Airline;
import com.example.aviation.repository.AirlineRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AirlineService {

    private final AirlineRepository airlineRepository;

    public AirlineService(AirlineRepository airlineRepository) {
        this.airlineRepository = airlineRepository;
    }

    public List<AirlineDto.Response> getAll() {
        return airlineRepository.findAll().stream().map(this::toResponse).toList();
    }

    public AirlineDto.Response getOne(Long id) {
        return toResponse(findAirline(id));
    }

    @Transactional
    public AirlineDto.Response create(AirlineDto.Create req) {
        Airline a = new Airline(req.code(), req.name());
        return toResponse(airlineRepository.save(a));
    }

    @Transactional
    public AirlineDto.Response update(Long id, AirlineDto.Update req) {
        Airline a = findAirline(id);
        a.setCode(req.code());
        a.setName(req.name());
        return toResponse(a);
    }

    @Transactional
    public void delete(Long id) {
        Airline a = findAirline(id);
        airlineRepository.delete(a);
    }

    private Airline findAirline(Long id) {
        return airlineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Airline not found: " + id));
    }

    private AirlineDto.Response toResponse(Airline a) {
        return new AirlineDto.Response(a.getId(), a.getCode(), a.getName());
    }
}
