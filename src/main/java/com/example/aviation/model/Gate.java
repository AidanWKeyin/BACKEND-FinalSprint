package com.example.aviation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(
    name = "gates",
    uniqueConstraints = {
        // Gate code should be unique per airport (e.g., A12 exists at YHZ but not duplicated within YHZ)
        @UniqueConstraint(name = "uk_gates_airport_gate_code", columnNames = {"airport_id", "gate_code"})
    },
    indexes = {
        @Index(name = "idx_gates_airport_id", columnList = "airport_id")
    }
)
public class Gate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 10)
    @Column(name = "gate_code", nullable = false, length = 10)
    private String gateCode; // e.g., A12

    @NotBlank
    @Size(max = 20)
    @Column(nullable = false, length = 20)
    private String terminal; // e.g., T1

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "airport_id", nullable = false, foreignKey = @ForeignKey(name = "fk_gates_airport"))
    private Airport airport;

    public Gate() {}

    public Gate(String gateCode, String terminal, Airport airport) {
        this.gateCode = gateCode;
        this.terminal = terminal;
        this.airport = airport;
    }

    public Long getId() { return id; }
    public String getGateCode() { return gateCode; }
    public void setGateCode(String gateCode) { this.gateCode = gateCode; }
    public String getTerminal() { return terminal; }
    public void setTerminal(String terminal) { this.terminal = terminal; }
    public Airport getAirport() { return airport; }
    public void setAirport(Airport airport) { this.airport = airport; }
}
