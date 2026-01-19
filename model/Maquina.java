package model;

import java.time.LocalDateTime;

public class Maquina {
    private String modelo;
    private int anio;
    private LocalDateTime fechaIngreso;
    private LocalDateTime fechaUltimoServicio;
    private Motor motor;

    public LocalDateTime iniciar() {
        return LocalDateTime.now();
    }

    public LocalDateTime parar() {
        return LocalDateTime.now();
    }

    public LocalDateTime hacerServicio() {
        return LocalDateTime.now();
    }
}
