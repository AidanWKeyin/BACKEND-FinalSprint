package com.example.aviation.service;

import com.example.aviation.dto.AircraftDto;
import com.example.aviation.exception.ResourceNotFoundException;
import com.example.aviation.model.Aircraft;
import com.example.aviation.repository.AircraftRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AircraftService {

    private final AircraftRepository aircraftRepository;

    public AircraftService(AircraftRepository aircraftRepository) {
        this.aircraftRepository = aircraftRepository;
    }

    public List<AircraftDto.Response> getAll() {
        return aircraftRepository.findAll().stream().map(this::toResponse).toList();
    }

    public AircraftDto.Response getOne(Long id) {
        return toResponse(findAircraft(id));
    }

    @Transactional
    public AircraftDto.Response create(AircraftDto.Create req) {
        Aircraft a = new Aircraft(req.tailNumber(), req.model(), req.capacity());
        return toResponse(aircraftRepository.save(a));
    }

    @Transactional
    public AircraftDto.Response update(Long id, AircraftDto.Update req) {
        Aircraft a = findAircraft(id);
        a.setTailNumber(req.tailNumber());
        a.setModel(req.model());
        a.setCapacity(req.capacity());
        return toResponse(a);
    }

    @Transactional
    public void delete(Long id) {
        Aircraft a = findAircraft(id);
        aircraftRepository.delete(a);
    }

    private Aircraft findAircraft(Long id) {
        return aircraftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft not found: " + id));
    }

    private AircraftDto.Response toResponse(Aircraft a) {
        return new AircraftDto.Response(a.getId(), a.getTailNumber(), a.getModel(), a.getCapacity());
    }
}
