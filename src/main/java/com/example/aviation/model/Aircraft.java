package com.example.aviation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(
    name = "aircraft",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_aircraft_tail_number", columnNames = {"tail_number"})
    }
)
public class Aircraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 16)
    @Column(name = "tail_number", nullable = false, length = 16)
    private String tailNumber; // e.g., C-FABC

    @NotBlank
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String model; // e.g., A320, B737-800

    @Min(1)
    @Column(nullable = false)
    private Integer capacity;

    public Aircraft() {}

    public Aircraft(String tailNumber, String model, Integer capacity) {
        this.tailNumber = tailNumber;
        this.model = model;
        this.capacity = capacity;
    }

    public Long getId() { return id; }
    public String getTailNumber() { return tailNumber; }
    public void setTailNumber(String tailNumber) { this.tailNumber = tailNumber; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
}
