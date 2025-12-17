package com.example.aviation.controller;

import com.example.aviation.dto.AirportDto;
import com.example.aviation.service.AirportService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airports")
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService) {
        this.airportService = airportService;
    }

    @GetMapping
    public List<AirportDto.Response> getAll() {
        return airportService.getAll();
    }

    @GetMapping("/{id}")
    public AirportDto.Response getOne(@PathVariable Long id) {
        return airportService.getOne(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AirportDto.Response create(@Valid @RequestBody AirportDto.Create req) {
        return airportService.create(req);
    }

    @PutMapping("/{id}")
    public AirportDto.Response update(@PathVariable Long id, @Valid @RequestBody AirportDto.Update req) {
        return airportService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        airportService.delete(id);
    }
}
