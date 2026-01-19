package model;

import java.time.LocalDateTime;

public class Empleado implements Trabajador{
    protected String nombre;
    protected int edad;
    protected LocalDateTime fechaIngreso;

    @Override
    public boolean aumentarSalario(double cantidad) {
        int salario = 0;
        if (cantidad <= 0) {
            return false;
        }
        salario += cantidad;
        return true;
    }

    @Override
    public void despedir() {
        System.out.println("Empleado despedido");
    }
    
    @Override
    public boolean entrar(LocalDateTime fecha) {
        System.out.println("Empleado entrando");
        this.fechaIngreso = fecha;
        return true;
    }
    
    @Override
    public boolean salir(LocalDateTime fecha) {
        System.out.println("Empleado saliendo");
        return true;
    }
}
