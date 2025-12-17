package com.example.aviation.dto;

import jakarta.validation.constraints.*;

public class AirlineDto {
    public record Create(
            @NotBlank @Size(min = 2, max = 8) String code,
            @NotBlank @Size(max = 120) String name
    ) {}

    public record Update(
            @NotBlank @Size(min = 2, max = 8) String code,
            @NotBlank @Size(max = 120) String name
    ) {}

    public record Response(
            Long id,
            String code,
            String name
    ) {}
}
