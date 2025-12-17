package com.example.aviation.dto;

import jakarta.validation.constraints.*;

public class AirportDto {
    public record Create(
            @NotBlank @Size(min = 3, max = 5) String code,
            @NotBlank @Size(max = 120) String name,
            @NotBlank @Size(max = 80) String city,
            @NotBlank @Size(max = 60) String timezone
    ) {}

    public record Update(
            @NotBlank @Size(min = 3, max = 5) String code,
            @NotBlank @Size(max = 120) String name,
            @NotBlank @Size(max = 80) String city,
            @NotBlank @Size(max = 60) String timezone
    ) {}

    public record Response(
            Long id,
            String code,
            String name,
            String city,
            String timezone
    ) {}
}
