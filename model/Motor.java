package model;

import java.time.LocalDateTime;

public class Motor {
    private String serie;
    private int fuerza;
    private LocalDateTime reparacion;

    public void revisar() {
        System.out.println("Motor revisado");
    }
}
