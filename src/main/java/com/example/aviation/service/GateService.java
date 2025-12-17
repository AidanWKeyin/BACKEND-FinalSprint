package com.example.aviation.service;

import com.example.aviation.dto.GateDto;
import com.example.aviation.exception.ResourceNotFoundException;
import com.example.aviation.model.Airport;
import com.example.aviation.model.Gate;
import com.example.aviation.repository.AirportRepository;
import com.example.aviation.repository.GateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GateService {

    private final GateRepository gateRepository;
    private final AirportRepository airportRepository;

    public GateService(GateRepository gateRepository, AirportRepository airportRepository) {
        this.gateRepository = gateRepository;
        this.airportRepository = airportRepository;
    }

    public List<GateDto.Response> getAll(Long airportId) {
        List<Gate> gates = (airportId == null)
                ? gateRepository.findAll()
                : gateRepository.findByAirportId(airportId);

        return gates.stream().map(this::toResponse).toList();
    }

    public GateDto.Response getOne(Long id) {
        return toResponse(findGate(id));
    }

    @Transactional
    public GateDto.Response create(GateDto.Create req) {
        Airport airport = findAirport(req.airportId());
        Gate g = new Gate(req.gateCode(), req.terminal(), airport);
        return toResponse(gateRepository.save(g));
    }

    @Transactional
    public GateDto.Response update(Long id, GateDto.Update req) {
        Gate g = findGate(id);
        Airport airport = findAirport(req.airportId());
        g.setGateCode(req.gateCode());
        g.setTerminal(req.terminal());
        g.setAirport(airport);
        return toResponse(g);
    }

    @Transactional
    public void delete(Long id) {
        Gate g = findGate(id);
        gateRepository.delete(g);
    }

    private Gate findGate(Long id) {
        return gateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Gate not found: " + id));
    }

    private Airport findAirport(Long id) {
        return airportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Airport not found: " + id));
    }

    private GateDto.Response toResponse(Gate g) {
        return new GateDto.Response(
                g.getId(),
                g.getGateCode(),
                g.getTerminal(),
                g.getAirport().getId(),
                g.getAirport().getCode()
        );
    }
}
