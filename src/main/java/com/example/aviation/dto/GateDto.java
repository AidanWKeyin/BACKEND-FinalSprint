package com.example.aviation.dto;

import jakarta.validation.constraints.*;

public class GateDto {
    public record Create(
            @NotBlank @Size(max = 10) String gateCode,
            @NotBlank @Size(max = 20) String terminal,
            @NotNull Long airportId
    ) {}

    public record Update(
            @NotBlank @Size(max = 10) String gateCode,
            @NotBlank @Size(max = 20) String terminal,
            @NotNull Long airportId
    ) {}

    public record Response(
            Long id,
            String gateCode,
            String terminal,
            Long airportId,
            String airportCode
    ) {}
}
