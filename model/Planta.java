package model;

public class Planta {
    private String nombre;
    private String ubicacion;
    private Maquina[] maquinas;

    public void abrir() {
        System.out.println("Planta abierta");
    }

    public void cerrar() {
        System.out.println("Planta cerrada");
    }

    public String getNombre() {
        return nombre;
    }
}
