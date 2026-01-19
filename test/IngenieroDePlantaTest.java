import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

public class IngenieroDePlantaTest {

    @Test
    public void testCalcularPagoHorasExtras() {
        IngenieroDePlanta ing = new IngenieroDePlanta();
        double pago = ing.calcularPagoHorasExtras(10, 15.5);
        assertEquals(155.0, pago, 1e-9);
    }

    @Test
    public void testCalcularEficiencia() {
        IngenieroDePlanta ing = new IngenieroDePlanta();
        double eficiencia = ing.calcularEficiencia(200.0, 180.0);
        assertEquals(90.0, eficiencia, 1e-9);
    }



    @Test
    public void testFrutaAJugo() {
        IngenieroDePlanta ing = new IngenieroDePlanta();
        String jugo = ing.procesarFruta("uva");
        assertEquals("jugo de uva", jugo);
    }
}


`