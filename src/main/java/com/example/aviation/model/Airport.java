package com.example.aviation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(
    name = "airports",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_airports_code", columnNames = {"code"})
    }
)
public class Airport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 3, max = 5)
    @Column(nullable = false, length = 5)
    private String code; // e.g., YHZ, JFK, LHR

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String name;

    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String city;

    @NotBlank
    @Size(max = 60)
    @Column(nullable = false, length = 60)
    private String timezone; // e.g., America/Halifax

    public Airport() {}

    public Airport(String code, String name, String city, String timezone) {
        this.code = code;
        this.name = name;
        this.city = city;
        this.timezone = timezone;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getTimezone() { return timezone; }
    public void setTimezone(String timezone) { this.timezone = timezone; }
}
