package com.example.aviation.controller;

import com.example.aviation.dto.GateDto;
import com.example.aviation.service.GateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gates")
public class GateController {

    private final GateService gateService;

    public GateController(GateService gateService) {
        this.gateService = gateService;
    }

    // optional filter: /api/gates?airportId=1
    @GetMapping
    public List<GateDto.Response> getAll(@RequestParam(required = false) Long airportId) {
        return gateService.getAll(airportId);
    }

    @GetMapping("/{id}")
    public GateDto.Response getOne(@PathVariable Long id) {
        return gateService.getOne(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GateDto.Response create(@Valid @RequestBody GateDto.Create req) {
        return gateService.create(req);
    }

    @PutMapping("/{id}")
    public GateDto.Response update(@PathVariable Long id, @Valid @RequestBody GateDto.Update req) {
        return gateService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        gateService.delete(id);
    }
}
