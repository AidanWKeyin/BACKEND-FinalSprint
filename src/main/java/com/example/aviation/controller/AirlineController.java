package com.example.aviation.controller;

import com.example.aviation.dto.AirlineDto;
import com.example.aviation.service.AirlineService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/airlines")
public class AirlineController {

    private final AirlineService airlineService;

    public AirlineController(AirlineService airlineService) {
        this.airlineService = airlineService;
    }

    @GetMapping
    public List<AirlineDto.Response> getAll() {
        return airlineService.getAll();
    }

    @GetMapping("/{id}")
    public AirlineDto.Response getOne(@PathVariable Long id) {
        return airlineService.getOne(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AirlineDto.Response create(@Valid @RequestBody AirlineDto.Create req) {
        return airlineService.create(req);
    }

    @PutMapping("/{id}")
    public AirlineDto.Response update(@PathVariable Long id, @Valid @RequestBody AirlineDto.Update req) {
        return airlineService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        airlineService.delete(id);
    }
}
