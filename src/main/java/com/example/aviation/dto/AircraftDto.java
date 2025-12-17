package com.example.aviation.dto;

import jakarta.validation.constraints.*;

public class AircraftDto {
    public record Create(
            @NotBlank @Size(max = 16) String tailNumber,
            @NotBlank @Size(max = 80) String model,
            @NotNull @Min(1) Integer capacity
    ) {}

    public record Update(
            @NotBlank @Size(max = 16) String tailNumber,
            @NotBlank @Size(max = 80) String model,
            @NotNull @Min(1) Integer capacity
    ) {}

    public record Response(
            Long id,
            String tailNumber,
            String model,
            Integer capacity
    ) {}
}
