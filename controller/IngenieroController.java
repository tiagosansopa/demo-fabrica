package controller;

import model.*;

public class IngenieroController {

    private IngenieroPlanta ingenieroActual;

    public void evacuar(Planta planta) {
        System.out.println("Evacuando planta " + planta.getNombre());
    }

    public double contarMetricas(Planta planta) {
        return 0.0;
    }

    public boolean moverDePlanta(Planta plantaNueva, Empleado operador) {
        return true;
    }

    public boolean agregarPersonal(Planta planta, Empleado empleadoNuevo) {
        return true;
    }

    public boolean quitarPersonal(Planta planta, Empleado empleadoViejo) {
        return true;
    }
}
