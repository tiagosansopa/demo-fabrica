package view;
import controller.NominaController;

public class VistaNomina {
    private Object ventana;
    private Object boton;
    private Object icon;
    private NominaController controlador;

    public VistaNomina(NominaController controlador) {
        this.controlador = controlador;
    }

    public void hacerClick() {
        System.out.println("Click en vista nómina");
    }
}
