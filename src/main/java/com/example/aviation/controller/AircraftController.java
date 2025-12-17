package com.example.aviation.controller;

import com.example.aviation.dto.AircraftDto;
import com.example.aviation.service.AircraftService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aircraft")
public class AircraftController {

    private final AircraftService aircraftService;

    public AircraftController(AircraftService aircraftService) {
        this.aircraftService = aircraftService;
    }

    @GetMapping
    public List<AircraftDto.Response> getAll() {
        return aircraftService.getAll();
    }

    @GetMapping("/{id}")
    public AircraftDto.Response getOne(@PathVariable Long id) {
        return aircraftService.getOne(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AircraftDto.Response create(@Valid @RequestBody AircraftDto.Create req) {
        return aircraftService.create(req);
    }

    @PutMapping("/{id}")
    public AircraftDto.Response update(@PathVariable Long id, @Valid @RequestBody AircraftDto.Update req) {
        return aircraftService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        aircraftService.delete(id);
    }
}
