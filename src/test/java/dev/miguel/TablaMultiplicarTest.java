package dev.miguel;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TablaMultiplicarTest {

    @Test
    void testGenerarTablaParaNumeroCinco() {
        TablaMultiplicar tablaMultiplicar = new TablaMultiplicar();
        int numero = 5;
        List<String> tablaGenerada = tablaMultiplicar.generarTabla(numero);
        assertEquals(10, tablaGenerada.size());
        assertEquals("5 x 1 = 5", tablaGenerada.get(0));
        assertEquals("5 x 2 = 10", tablaGenerada.get(1));
        assertEquals("5 x 5 = 25", tablaGenerada.get(4));
        assertEquals("5 x 10 = 50", tablaGenerada.get(9));
    }
}