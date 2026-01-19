package view;

import controller.IngenieroController;

public class VistaIngeniero {
    private Object ventana;
    private Object boton;
    private Object icon;
    private IngenieroController controlador;

    public VistaIngeniero(IngenieroController controlador) {
        this.controlador = controlador;
    }

    public void hacerClick() {
        System.out.println("Click en vista ingeniero");
    }
}