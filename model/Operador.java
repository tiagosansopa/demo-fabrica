package model;

public class Operador extends Empleado {

    private String experiencia;
    private Maquina[] maquinas;

    public void operar(Maquina maquina) {
        System.out.println("Operando máquina");
    }

    public void revisarMotor(Maquina maquina) {
        System.out.println("Revisando motor");
    }
}
