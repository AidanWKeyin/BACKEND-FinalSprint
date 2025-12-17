package com.example.aviation.controller;

import com.example.aviation.dto.FlightDto;
import com.example.aviation.model.FlightType;
import com.example.aviation.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    // Filters:
    // /api/flights?airportId=1&type=ARRIVAL
    @GetMapping
    public List<FlightDto.Response> getAll(
            @RequestParam(required = false) Long airportId,
            @RequestParam(required = false) FlightType type
    ) {
        return flightService.getAll(airportId, type);
    }

    @GetMapping("/{id}")
    public FlightDto.Response getOne(@PathVariable Long id) {
        return flightService.getOne(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FlightDto.Response create(@Valid @RequestBody FlightDto.Create req) {
        return flightService.create(req);
    }

    @PutMapping("/{id}")
    public FlightDto.Response update(@PathVariable Long id, @Valid @RequestBody FlightDto.Update req) {
        return flightService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        flightService.delete(id);
    }
}
