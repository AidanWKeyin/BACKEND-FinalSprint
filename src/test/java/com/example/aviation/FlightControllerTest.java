package com.example.aviation;

import com.example.aviation.dto.FlightDto;
import com.example.aviation.model.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class FlightControllerTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper om;

    @Test
    void can_filter_by_airport_and_type() throws Exception {
        // Seed data migration already inserts airportId=1, airlineId=1, gateId=1, aircraftId=1
        var req = new FlightDto.Create(
                "AC999",
                FlightType.ARRIVAL,
                FlightStatus.SCHEDULED,
                LocalDateTime.of(2025, 12, 17, 18, 0),
                null,
                1L,
                1L,
                1L,
                1L
        );

        mvc.perform(post("/api/flights")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(om.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.flightNumber").value("AC999"));

        mvc.perform(get("/api/flights?airportId=1&type=ARRIVAL"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
}
