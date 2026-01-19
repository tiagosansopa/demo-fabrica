package model;

public class IngenieroPlanta extends Empleado {

    private Planta plantaAsignada;
    private Empleado[] empleadosSupervisados;

    public boolean suspenderPlanta(int id) {
        return true;
    }
}
