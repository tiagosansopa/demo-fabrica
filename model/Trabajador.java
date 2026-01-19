package model;
import java.time.LocalDateTime;

public interface Trabajador {

    boolean entrar(LocalDateTime hora);

    boolean salir(LocalDateTime hora);

    boolean aumentarSalario(double cantidad);

    void despedir();
}