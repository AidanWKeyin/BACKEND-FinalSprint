package com.example.aviation.dto;

import com.example.aviation.model.*;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class FlightDto {

    public record Create(
            @NotBlank @Size(max = 12) String flightNumber,
            @NotNull FlightType type,
            @NotNull FlightStatus status,
            @NotNull LocalDateTime scheduledTime,
            LocalDateTime estimatedTime,
            @NotNull Long airportId,
            @NotNull Long airlineId,
            Long aircraftId,
            Long gateId
    ) {}

    public record Update(
            @NotBlank @Size(max = 12) String flightNumber,
            @NotNull FlightType type,
            @NotNull FlightStatus status,
            @NotNull LocalDateTime scheduledTime,
            LocalDateTime estimatedTime,
            @NotNull Long airportId,
            @NotNull Long airlineId,
            Long aircraftId,
            Long gateId
    ) {}

    public record Response(
            Long id,
            String flightNumber,
            FlightType type,
            FlightStatus status,
            LocalDateTime scheduledTime,
            LocalDateTime estimatedTime,

            Long airportId,
            String airportCode,

            Long airlineId,
            String airlineCode,

            Long aircraftId,
            String aircraftTailNumber,

            Long gateId,
            String gateCode
    ) {}
}
