package com.example.veterinaria.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter


public class Mascota {
    private Long id;
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String propietario;

    public Mascota() {
    }

    public Mascota(Long id, String nombre, String especie, LocalDate fechaNacimiento, String propietario) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.propietario = propietario;
    }


}
