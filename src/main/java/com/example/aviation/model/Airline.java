package com.example.aviation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(
    name = "airlines",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_airlines_code", columnNames = {"code"})
    }
)
public class Airline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(min = 2, max = 8)
    @Column(nullable = false, length = 8)
    private String code; // e.g., AC, DL, WS

    @NotBlank
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String name;

    public Airline() {}

    public Airline(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
